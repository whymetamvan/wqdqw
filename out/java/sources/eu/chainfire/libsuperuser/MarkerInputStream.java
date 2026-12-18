package eu.chainfire.libsuperuser;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

@AnyThread
/* loaded from: classes.dex */
public class MarkerInputStream extends InputStream {
    private static final String EXCEPTION_EOF = "EOF encountered, shell probably died";

    @NonNull
    private final StreamGobbler gobbler;
    private final InputStream inputStream;
    private final byte[] marker;
    private final int markerLength;
    private final int markerMaxLength;
    private final byte[] read1 = new byte[1];
    private final byte[] buffer = new byte[65536];
    private int bufferUsed = 0;
    private volatile boolean eof = false;
    private volatile boolean done = false;

    public MarkerInputStream(@NonNull StreamGobbler streamGobbler, @NonNull String str) throws UnsupportedEncodingException {
        this.gobbler = streamGobbler;
        this.gobbler.suspendGobbling();
        this.inputStream = streamGobbler.getInputStream();
        this.marker = str.getBytes("UTF-8");
        this.markerLength = str.length();
        this.markerMaxLength = str.length() + 5;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (true) {
            int read = read(this.read1, 0, 1);
            if (read < 0) {
                return -1;
            }
            if (read == 0) {
                try {
                    Thread.sleep(16L);
                } catch (InterruptedException e) {
                }
            } else {
                return this.read1[0] & 255;
            }
        }
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    private void fill(int i) {
        int length;
        int i2 = i;
        if (isEOF()) {
            return;
        }
        while (true) {
            try {
                int available = this.inputStream.available();
                if ((available > 0 || i2 > 0) && (length = this.buffer.length - this.bufferUsed) != 0) {
                    int read = this.inputStream.read(this.buffer, this.bufferUsed, Math.max(i2, Math.min(available, length)));
                    if (read >= 0) {
                        this.bufferUsed += read;
                        i2 -= read;
                    } else {
                        setEOF();
                        return;
                    }
                }
                return;
            } catch (IOException e) {
                setEOF();
                return;
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int min;
        int i3;
        if (this.done) {
            i3 = -1;
        } else {
            fill(this.markerLength - this.bufferUsed);
            if (this.bufferUsed < this.markerLength) {
                i3 = 0;
            } else {
                int i4 = -1;
                int max = Math.max(0, this.bufferUsed - this.markerMaxLength);
                while (true) {
                    if (max >= this.bufferUsed - this.markerLength) {
                        break;
                    }
                    boolean z = true;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= this.markerLength) {
                            break;
                        }
                        if (this.buffer[max + i5] == this.marker[i5]) {
                            i5++;
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        max++;
                    } else {
                        i4 = max;
                        break;
                    }
                }
                if (i4 == 0) {
                    while (this.buffer[this.bufferUsed - 1] != 10) {
                        if (isEOF()) {
                            throw new IOException(EXCEPTION_EOF);
                        }
                        fill(1);
                    }
                    if (this.gobbler.getOnLineListener() != null) {
                        this.gobbler.getOnLineListener().onLine(new String(this.buffer, 0, this.bufferUsed - 1, "UTF-8"));
                    }
                    this.done = true;
                    i3 = -1;
                } else {
                    if (i4 == -1) {
                        if (isEOF()) {
                            throw new IOException(EXCEPTION_EOF);
                        }
                        min = Math.min(i2, this.bufferUsed - this.markerMaxLength);
                    } else {
                        min = Math.min(i2, i4);
                    }
                    if (min > 0) {
                        System.arraycopy(this.buffer, 0, bArr, i, min);
                        this.bufferUsed -= min;
                        System.arraycopy(this.buffer, min, this.buffer, 0, this.bufferUsed);
                    } else {
                        try {
                            Thread.sleep(4L);
                        } catch (Exception e) {
                        }
                    }
                    i3 = min;
                }
            }
        }
        return i3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!isEOF() && !this.done) {
            do {
            } while (read(new byte[1024]) >= 0);
        }
    }

    public synchronized boolean isEOF() {
        return this.eof;
    }

    public synchronized void setEOF() {
        this.eof = true;
    }
}
