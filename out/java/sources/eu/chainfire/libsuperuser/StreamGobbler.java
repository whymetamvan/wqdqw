package eu.chainfire.libsuperuser;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class StreamGobbler extends Thread {
    private static int threadCounter = 0;
    private volatile boolean active;

    @NonNull
    private final InputStream inputStream;

    @Nullable
    private final OnLineListener lineListener;

    @NonNull
    private final BufferedReader reader;

    @NonNull
    private final String shell;

    @Nullable
    private final OnStreamClosedListener streamClosedListener;

    @Nullable
    private final List<String> writer;

    /* loaded from: classes.dex */
    public interface OnLineListener {
        void onLine(String str);
    }

    /* loaded from: classes.dex */
    public interface OnStreamClosedListener {
        void onStreamClosed();
    }

    private static int incThreadCounter() {
        int i;
        synchronized (StreamGobbler.class) {
            i = threadCounter;
            threadCounter++;
        }
        return i;
    }

    @AnyThread
    public StreamGobbler(@NonNull String str, @NonNull InputStream inputStream, @Nullable List<String> list) {
        super("Gobbler#" + incThreadCounter());
        this.active = true;
        this.shell = str;
        this.inputStream = inputStream;
        this.reader = new BufferedReader(new InputStreamReader(inputStream));
        this.writer = list;
        this.lineListener = null;
        this.streamClosedListener = null;
    }

    @AnyThread
    public StreamGobbler(@NonNull String str, @NonNull InputStream inputStream, @Nullable OnLineListener onLineListener, @Nullable OnStreamClosedListener onStreamClosedListener) {
        super("Gobbler#" + incThreadCounter());
        this.active = true;
        this.shell = str;
        this.inputStream = inputStream;
        this.reader = new BufferedReader(new InputStreamReader(inputStream));
        this.lineListener = onLineListener;
        this.streamClosedListener = onStreamClosedListener;
        this.writer = null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean z = false;
        while (true) {
            try {
                String readLine = this.reader.readLine();
                if (readLine == null) {
                    break;
                }
                Debug.logOutput(String.format(Locale.ENGLISH, "[%s] %s", this.shell, readLine));
                if (this.writer != null) {
                    this.writer.add(readLine);
                }
                if (this.lineListener != null) {
                    this.lineListener.onLine(readLine);
                }
                while (!this.active) {
                    synchronized (this) {
                        try {
                            wait(128L);
                        } catch (InterruptedException e) {
                        }
                    }
                }
            } catch (IOException e2) {
                if (this.streamClosedListener != null) {
                    z = true;
                    this.streamClosedListener.onStreamClosed();
                }
            }
        }
        try {
            this.reader.close();
        } catch (IOException e3) {
        }
        if (!z && this.streamClosedListener != null) {
            this.streamClosedListener.onStreamClosed();
        }
    }

    @AnyThread
    public void resumeGobbling() {
        if (!this.active) {
            synchronized (this) {
                this.active = true;
                notifyAll();
            }
        }
    }

    @AnyThread
    public void suspendGobbling() {
        synchronized (this) {
            this.active = false;
            notifyAll();
        }
    }

    @WorkerThread
    public void waitForSuspend() {
        synchronized (this) {
            while (this.active) {
                try {
                    wait(32L);
                } catch (InterruptedException e) {
                }
            }
        }
    }

    @AnyThread
    public boolean isSuspended() {
        boolean z;
        synchronized (this) {
            z = !this.active;
        }
        return z;
    }

    @NonNull
    @AnyThread
    public InputStream getInputStream() {
        return this.inputStream;
    }

    @Nullable
    @AnyThread
    public OnLineListener getOnLineListener() {
        return this.lineListener;
    }
}
