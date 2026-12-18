package eu.chainfire.libsuperuser;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import eu.chainfire.libsuperuser.StreamGobbler;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class Shell {
    private static volatile boolean redirectDeprecated = true;
    protected static final String[] availableTestCommands = {"echo -BOC-", "id"};

    @WorkerThread
    @Deprecated
    /* loaded from: classes.dex */
    public interface DeprecatedSyncCommands {
        @Nullable
        @Deprecated
        List<String> run(@NonNull Object obj, boolean z);

        @Nullable
        @Deprecated
        List<String> run(@NonNull Object obj, @Nullable String[] strArr, boolean z);
    }

    /* loaded from: classes.dex */
    public interface OnCommandInputStream extends OnCommandLineSTDERR {
        void onInputStream(@NonNull InputStream inputStream);
    }

    /* loaded from: classes.dex */
    public interface OnCommandInputStreamListener extends OnCommandResultListenerUnbuffered, OnCommandInputStream {
    }

    /* loaded from: classes.dex */
    public interface OnCommandLineListener extends OnCommandResultListenerUnbuffered, OnCommandLineSTDOUT, OnCommandLineSTDERR {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface OnCommandLineSTDERR {
        void onSTDERR(@NonNull String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface OnCommandLineSTDOUT {
        void onSTDOUT(@NonNull String str);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface OnCommandResultListener extends OnResult {
        void onCommandResult(int i, int i2, @NonNull List<String> list);
    }

    /* loaded from: classes.dex */
    public interface OnCommandResultListener2 extends OnResult {
        void onCommandResult(int i, int i2, @NonNull List<String> list, @NonNull List<String> list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface OnCommandResultListenerUnbuffered extends OnResult {
        void onCommandResult(int i, int i2);
    }

    /* loaded from: classes.dex */
    public interface OnResult {
        public static final int SHELL_DIED = -2;
        public static final int SHELL_EXEC_FAILED = -3;
        public static final int SHELL_RUNNING = 0;
        public static final int SHELL_WRONG_UID = -4;
        public static final int WATCHDOG_EXIT = -1;
    }

    /* loaded from: classes.dex */
    public interface OnShellOpenResultListener extends OnResult {
        void onOpenResult(boolean z, int i);
    }

    /* loaded from: classes.dex */
    public interface OnSyncCommandInputStreamListener extends OnCommandInputStream, OnCommandLineSTDERR {
    }

    /* loaded from: classes.dex */
    public interface OnSyncCommandLineListener extends OnCommandLineSTDOUT, OnCommandLineSTDERR {
    }

    @WorkerThread
    /* loaded from: classes.dex */
    public interface SyncCommands {
        int run(@NonNull Object obj) throws ShellDiedException;

        int run(@NonNull Object obj, @NonNull OnSyncCommandInputStreamListener onSyncCommandInputStreamListener) throws ShellDiedException;

        int run(@NonNull Object obj, @NonNull OnSyncCommandLineListener onSyncCommandLineListener) throws ShellDiedException;

        int run(@NonNull Object obj, @Nullable List<String> list, @Nullable List<String> list2, boolean z) throws ShellDiedException;
    }

    /* loaded from: classes.dex */
    public static class ShellOnMainThreadException extends RuntimeException {
        public static final String EXCEPTION_COMMAND = "Application attempted to run a shell command from the main thread";
        public static final String EXCEPTION_NOT_IDLE = "Application attempted to wait for a non-idle shell to close on the main thread";
        public static final String EXCEPTION_TOOLBOX = "Application attempted to init the Toolbox class from the main thread";
        public static final String EXCEPTION_WAIT_IDLE = "Application attempted to wait for a shell to become idle on the main thread";

        public ShellOnMainThreadException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static class ShellNotClosedException extends RuntimeException {
        public static final String EXCEPTION_NOT_CLOSED = "Application did not close() interactive shell";

        public ShellNotClosedException() {
            super(EXCEPTION_NOT_CLOSED);
        }
    }

    /* loaded from: classes.dex */
    public static class ShellDiedException extends Exception {
        public static final String EXCEPTION_SHELL_DIED = "Shell died (or access was not granted)";

        public ShellDiedException() {
            super(EXCEPTION_SHELL_DIED);
        }
    }

    public static boolean isRedirectDeprecated() {
        return redirectDeprecated;
    }

    public static void setRedirectDeprecated(boolean z) {
        redirectDeprecated = z;
    }

    @Nullable
    @WorkerThread
    @Deprecated
    public static List<String> run(@NonNull String str, @NonNull String[] strArr, boolean z) {
        return run(str, strArr, null, z);
    }

    @Nullable
    @WorkerThread
    @Deprecated
    public static List<String> run(@NonNull String str, @NonNull String[] strArr, @Nullable String[] strArr2, boolean z) {
        String[] strArr3 = strArr2;
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        if (Debug.getSanityChecksEnabledEffective() && Debug.onMainThread()) {
            Debug.log(ShellOnMainThreadException.EXCEPTION_COMMAND);
            throw new ShellOnMainThreadException(ShellOnMainThreadException.EXCEPTION_COMMAND);
        }
        if (redirectDeprecated) {
            return Pool.getWrapper(str).run(strArr, strArr3, z);
        }
        Debug.logCommand(String.format(Locale.ENGLISH, "[%s%%] START", upperCase));
        List<String> synchronizedList = Collections.synchronizedList(new ArrayList());
        if (strArr3 != null) {
            try {
                try {
                    HashMap hashMap = new HashMap(System.getenv());
                    for (String str2 : strArr3) {
                        int indexOf = str2.indexOf("=");
                        if (indexOf >= 0) {
                            hashMap.put(str2.substring(0, indexOf), str2.substring(indexOf + 1));
                        }
                    }
                    int i = 0;
                    strArr3 = new String[hashMap.size()];
                    for (Map.Entry entry : hashMap.entrySet()) {
                        strArr3[i] = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
                        i++;
                    }
                } catch (IOException e) {
                    synchronizedList = null;
                }
            } catch (InterruptedException e2) {
                synchronizedList = null;
            }
        }
        Process exec = Runtime.getRuntime().exec(str, strArr3);
        DataOutputStream dataOutputStream = new DataOutputStream(exec.getOutputStream());
        StreamGobbler streamGobbler = new StreamGobbler(upperCase + "-", exec.getInputStream(), synchronizedList);
        StreamGobbler streamGobbler2 = new StreamGobbler(upperCase + "*", exec.getErrorStream(), z ? synchronizedList : null);
        streamGobbler.start();
        streamGobbler2.start();
        try {
            for (String str3 : strArr) {
                Debug.logCommand(String.format(Locale.ENGLISH, "[%s+] %s", upperCase, str3));
                dataOutputStream.write((str3 + "\n").getBytes("UTF-8"));
                dataOutputStream.flush();
            }
            dataOutputStream.write("exit\n".getBytes("UTF-8"));
            dataOutputStream.flush();
        } catch (IOException e3) {
            if (!e3.getMessage().contains("EPIPE") && !e3.getMessage().contains("Stream closed")) {
                throw e3;
            }
        }
        exec.waitFor();
        try {
            dataOutputStream.close();
        } catch (IOException e4) {
        }
        streamGobbler.join();
        streamGobbler2.join();
        exec.destroy();
        if (SU.isSU(str) && exec.exitValue() == 255) {
            synchronizedList = null;
        }
        Debug.logCommand(String.format(Locale.ENGLISH, "[%s%%] END", str.toUpperCase(Locale.ENGLISH)));
        return synchronizedList;
    }

    protected static boolean parseAvailableResult(@Nullable List<String> list, boolean z) {
        if (list == null) {
            return false;
        }
        boolean z2 = false;
        for (String str : list) {
            if (str.contains("uid=")) {
                return !z || str.contains("uid=0");
            }
            if (str.contains("-BOC-")) {
                z2 = true;
            }
        }
        return z2;
    }

    /* loaded from: classes.dex */
    public static class SH {
        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull String str) {
            return Shell.run("sh", new String[]{str}, null, false);
        }

        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull List<String> list) {
            return Shell.run("sh", (String[]) list.toArray(new String[0]), null, false);
        }

        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull String[] strArr) {
            return Shell.run("sh", strArr, null, false);
        }
    }

    /* loaded from: classes.dex */
    public static class SU {

        @Nullable
        private static Boolean isSELinuxEnforcing = null;

        @NonNull
        private static String[] suVersion = {null, null};

        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull String str) {
            return Shell.run("su", new String[]{str}, null, false);
        }

        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull List<String> list) {
            return Shell.run("su", (String[]) list.toArray(new String[0]), null, false);
        }

        @Nullable
        @WorkerThread
        @Deprecated
        public static List<String> run(@NonNull String[] strArr) {
            return Shell.run("su", strArr, null, false);
        }

        @WorkerThread
        public static boolean available() {
            return Shell.parseAvailableResult(run(Shell.availableTestCommands), true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r7v14, types: [eu.chainfire.libsuperuser.Shell$PoolWrapper] */
        @Nullable
        @WorkerThread
        public static synchronized String version(boolean z) {
            String str;
            List arrayList;
            synchronized (SU.class) {
                boolean z2 = !z;
                if (suVersion[z2 ? 1 : 0] == null) {
                    String str2 = null;
                    if (!Shell.redirectDeprecated) {
                        arrayList = Shell.run(z ? "su -V" : "su -v", new String[]{"exit"}, null, false);
                    } else {
                        arrayList = new ArrayList();
                        try {
                            arrayList = new ArrayList();
                            ?? r7 = Pool.SH;
                            String[] strArr = new String[2];
                            strArr[0] = z ? "su -V" : "su -v";
                            strArr[1] = "exit";
                            r7.run(strArr, arrayList, null, false);
                        } catch (ShellDiedException e) {
                        }
                    }
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str3 = (String) it.next();
                            if (!z) {
                                if (!str3.trim().equals(BuildConfig.FLAVOR)) {
                                    str2 = str3;
                                    break;
                                }
                            } else if (Integer.parseInt(str3) > 0) {
                                str2 = str3;
                                break;
                            }
                        }
                    }
                    suVersion[z2 ? 1 : 0] = str2;
                }
                str = suVersion[z2 ? 1 : 0];
            }
            return str;
        }

        @AnyThread
        public static boolean isSU(String str) {
            String str2 = str;
            int indexOf = str2.indexOf(32);
            if (indexOf >= 0) {
                str2 = str2.substring(0, indexOf);
            }
            int lastIndexOf = str2.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                str2 = str2.substring(lastIndexOf + 1);
            }
            return str2.toLowerCase(Locale.ENGLISH).equals("su");
        }

        @NonNull
        @WorkerThread
        public static String shell(int i, @Nullable String str) {
            String str2 = "su";
            if (str != null && isSELinuxEnforcing()) {
                String version = version(false);
                String version2 = version(true);
                if (version != null && version2 != null && version.endsWith("SUPERSU") && Integer.valueOf(version2).intValue() >= 190) {
                    str2 = String.format(Locale.ENGLISH, "%s --context %s", str2, str);
                }
            }
            if (i > 0) {
                str2 = String.format(Locale.ENGLISH, "%s %d", str2, Integer.valueOf(i));
            }
            return str2;
        }

        @NonNull
        @AnyThread
        public static String shellMountMaster() {
            return Build.VERSION.SDK_INT >= 17 ? "su --mount-master" : "su";
        }

        @SuppressLint({"PrivateApi"})
        @WorkerThread
        public static synchronized boolean isSELinuxEnforcing() {
            boolean booleanValue;
            synchronized (SU.class) {
                if (isSELinuxEnforcing == null) {
                    Boolean bool = null;
                    if (Build.VERSION.SDK_INT >= 17) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            bool = true;
                        }
                        if (bool == null && new File("/sys/fs/selinux/enforce").exists()) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream("/sys/fs/selinux/enforce");
                                try {
                                    bool = Boolean.valueOf(fileInputStream.read() == 49);
                                } finally {
                                    fileInputStream.close();
                                }
                            } catch (Exception e) {
                            }
                        }
                        if (bool == null) {
                            try {
                                Class<?> cls = Class.forName("android.os.SELinux");
                                bool = (Boolean) cls.getMethod("isSELinuxEnforced", new Class[0]).invoke(cls.newInstance(), new Object[0]);
                            } catch (Exception e2) {
                                bool = Boolean.valueOf(Build.VERSION.SDK_INT >= 19);
                            }
                        }
                    }
                    if (bool == null) {
                        bool = false;
                    }
                    isSELinuxEnforcing = bool;
                }
                booleanValue = isSELinuxEnforcing.booleanValue();
            }
            return booleanValue;
        }

        @AnyThread
        public static synchronized void clearCachedResults() {
            synchronized (SU.class) {
                isSELinuxEnforcing = null;
                suVersion[0] = null;
                suVersion[1] = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Command {
        private static int commandCounter = 0;
        private final int code;
        private final String[] commands;

        @NonNull
        private final String marker;

        @Nullable
        private volatile MarkerInputStream markerInputStream = null;

        @Nullable
        private final OnCommandInputStreamListener onCommandInputStreamListener;

        @Nullable
        private final OnCommandLineListener onCommandLineListener;

        @Nullable
        private final OnCommandResultListener onCommandResultListener;

        @Nullable
        private final OnCommandResultListener2 onCommandResultListener2;

        public Command(@NonNull Object obj, int i, @Nullable OnResult onResult) {
            if (obj instanceof String) {
                this.commands = new String[]{(String) obj};
            } else if (obj instanceof List) {
                this.commands = (String[]) ((List) obj).toArray(new String[0]);
            } else if (obj instanceof String[]) {
                this.commands = (String[]) obj;
            } else {
                throw new IllegalArgumentException("commands parameter must be of type String, List<String> or String[]");
            }
            this.code = i;
            StringBuilder append = new StringBuilder().append(UUID.randomUUID().toString());
            Locale locale = Locale.ENGLISH;
            int i2 = commandCounter + 1;
            commandCounter = i2;
            this.marker = append.append(String.format(locale, "-%08x", Integer.valueOf(i2))).toString();
            OnCommandResultListener onCommandResultListener = null;
            OnCommandResultListener2 onCommandResultListener2 = null;
            OnCommandLineListener onCommandLineListener = null;
            OnCommandInputStreamListener onCommandInputStreamListener = null;
            if (onResult != null) {
                if (onResult instanceof OnCommandInputStreamListener) {
                    onCommandInputStreamListener = (OnCommandInputStreamListener) onResult;
                } else if (onResult instanceof OnCommandLineListener) {
                    onCommandLineListener = (OnCommandLineListener) onResult;
                } else if (onResult instanceof OnCommandResultListener2) {
                    onCommandResultListener2 = (OnCommandResultListener2) onResult;
                } else if (onResult instanceof OnCommandResultListener) {
                    onCommandResultListener = (OnCommandResultListener) onResult;
                } else {
                    throw new IllegalArgumentException("OnResult is not a supported callback interface");
                }
            }
            this.onCommandResultListener = onCommandResultListener;
            this.onCommandResultListener2 = onCommandResultListener2;
            this.onCommandLineListener = onCommandLineListener;
            this.onCommandInputStreamListener = onCommandInputStreamListener;
        }
    }

    @AnyThread
    /* loaded from: classes.dex */
    public static class Builder {

        @Nullable
        private Handler handler = null;
        private boolean autoHandler = true;
        private String shell = "sh";
        private boolean wantSTDERR = false;
        private boolean shellDiesOnSTDOUTERRClose = true;
        private boolean detectOpen = true;

        @NonNull
        private List<Command> commands = new LinkedList();

        @NonNull
        private Map<String, String> environment = new HashMap();

        @Nullable
        private StreamGobbler.OnLineListener onSTDOUTLineListener = null;

        @Nullable
        private StreamGobbler.OnLineListener onSTDERRLineListener = null;
        private int watchdogTimeout = 0;

        @NonNull
        public Builder setHandler(@Nullable Handler handler) {
            this.handler = handler;
            return this;
        }

        @NonNull
        public Builder setAutoHandler(boolean z) {
            this.autoHandler = z;
            return this;
        }

        @NonNull
        public Builder setShell(@NonNull String str) {
            this.shell = str;
            return this;
        }

        @NonNull
        public Builder useSH() {
            return setShell("sh");
        }

        @NonNull
        public Builder useSU() {
            return setShell("su");
        }

        @NonNull
        @Deprecated
        public Builder setDetectOpen(boolean z) {
            this.detectOpen = z;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setShellDiesOnSTDOUTERRClose(boolean z) {
            this.shellDiesOnSTDOUTERRClose = z;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setWantSTDERR(boolean z) {
            this.wantSTDERR = z;
            return this;
        }

        @NonNull
        public Builder addEnvironment(@NonNull String str, @NonNull String str2) {
            this.environment.put(str, str2);
            return this;
        }

        @NonNull
        public Builder addEnvironment(@NonNull Map<String, String> map) {
            this.environment.putAll(map);
            return this;
        }

        @NonNull
        public Builder addCommand(@NonNull Object obj) {
            return addCommand(obj, 0, null);
        }

        @NonNull
        public Builder addCommand(@NonNull Object obj, int i, @Nullable OnResult onResult) {
            this.commands.add(new Command(obj, i, onResult));
            return this;
        }

        @NonNull
        public Builder setOnSTDOUTLineListener(@Nullable StreamGobbler.OnLineListener onLineListener) {
            this.onSTDOUTLineListener = onLineListener;
            return this;
        }

        @NonNull
        public Builder setOnSTDERRLineListener(@Nullable StreamGobbler.OnLineListener onLineListener) {
            this.onSTDERRLineListener = onLineListener;
            return this;
        }

        @NonNull
        public Builder setWatchdogTimeout(int i) {
            this.watchdogTimeout = i;
            return this;
        }

        @NonNull
        public Builder setMinimalLogging(boolean z) {
            Debug.setLogTypeEnabled(6, !z);
            return this;
        }

        @NonNull
        public Interactive open() {
            return new Interactive(this, null);
        }

        @NonNull
        public Interactive open(@Nullable OnShellOpenResultListener onShellOpenResultListener) {
            return new Interactive(this, onShellOpenResultListener);
        }

        @NonNull
        public Threaded openThreaded() {
            return openThreadedEx(null, false);
        }

        @NonNull
        public Threaded openThreaded(@Nullable OnShellOpenResultListener onShellOpenResultListener) {
            return openThreadedEx(onShellOpenResultListener, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Threaded openThreadedEx(OnShellOpenResultListener onShellOpenResultListener, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new ThreadedAutoCloseable(this, onShellOpenResultListener, z) : new Threaded(this, onShellOpenResultListener, z);
        }
    }

    /* loaded from: classes.dex */
    public static class Interactive implements SyncCommands {
        private final boolean autoHandler;

        @NonNull
        private final List<Command> commands;

        @NonNull
        private final Map<String, String> environment;

        @Nullable
        protected final Handler handler;
        private volatile boolean lastOpening;

        @Nullable
        private final StreamGobbler.OnLineListener onSTDERRLineListener;

        @Nullable
        private final StreamGobbler.OnLineListener onSTDOUTLineListener;
        private volatile boolean opening;
        private final String shell;
        private boolean shellDiesOnSTDOUTERRClose;
        private final boolean wantSTDERR;
        private volatile int watchdogCount;
        private int watchdogTimeout;

        @Nullable
        private Process process = null;

        @Nullable
        private DataOutputStream STDIN = null;

        @Nullable
        private StreamGobbler STDOUT = null;

        @Nullable
        private StreamGobbler STDERR = null;
        private final Object STDclosedSync = new Object();
        private boolean STDOUTclosed = false;
        private boolean STDERRclosed = false;

        @Nullable
        private ScheduledThreadPoolExecutor watchdog = null;
        private volatile boolean running = false;
        private volatile boolean idle = true;
        protected volatile boolean closed = true;
        protected volatile int callbacks = 0;
        private volatile boolean doCloseWhenIdle = false;
        private final Object idleSync = new Object();
        protected final Object callbackSync = new Object();
        private final Object openingSync = new Object();
        private final List<String> emptyStringList = new ArrayList();
        private volatile int lastExitCode = 0;

        @Nullable
        private volatile String lastMarkerSTDOUT = null;

        @Nullable
        private volatile String lastMarkerSTDERR = null;

        @Nullable
        private volatile Command command = null;

        @Nullable
        private volatile List<String> bufferSTDOUT = null;

        @Nullable
        private volatile List<String> bufferSTDERR = null;

        @AnyThread
        protected Interactive(@NonNull final Builder builder, @Nullable final OnShellOpenResultListener onShellOpenResultListener) {
            this.lastOpening = false;
            this.opening = false;
            this.autoHandler = builder.autoHandler;
            this.shell = builder.shell;
            this.shellDiesOnSTDOUTERRClose = builder.shellDiesOnSTDOUTERRClose;
            this.wantSTDERR = builder.wantSTDERR;
            this.commands = builder.commands;
            this.environment = builder.environment;
            this.onSTDOUTLineListener = builder.onSTDOUTLineListener;
            this.onSTDERRLineListener = builder.onSTDERRLineListener;
            this.watchdogTimeout = builder.watchdogTimeout;
            if (Looper.myLooper() != null && builder.handler == null && this.autoHandler) {
                this.handler = new Handler();
            } else {
                this.handler = builder.handler;
            }
            if (onShellOpenResultListener != null || builder.detectOpen) {
                this.lastOpening = true;
                this.opening = true;
                this.watchdogTimeout = 60;
                this.commands.add(0, new Command(Shell.availableTestCommands, 0, new OnCommandResultListener2() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.1
                    @Override // eu.chainfire.libsuperuser.Shell.OnCommandResultListener2
                    public void onCommandResult(int i, int i2, @NonNull List<String> list, @NonNull List<String> list2) {
                        int i3 = i2;
                        if (i3 == 0 && !Shell.parseAvailableResult(list, SU.isSU(Interactive.this.shell))) {
                            i3 = -4;
                            Interactive.this.idle = true;
                            Interactive.this.closeImmediately();
                        }
                        Interactive.this.watchdogTimeout = builder.watchdogTimeout;
                        if (onShellOpenResultListener != null) {
                            if (Interactive.this.handler != null) {
                                final int i4 = i3;
                                Interactive.this.startCallback();
                                Interactive.this.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            onShellOpenResultListener.onOpenResult(i4 == 0, i4);
                                        } finally {
                                            Interactive.this.endCallback();
                                        }
                                    }
                                });
                                return;
                            }
                            onShellOpenResultListener.onOpenResult(i3 == 0, i3);
                        }
                    }
                }));
            }
            if (!open() && onShellOpenResultListener != null) {
                if (this.handler != null) {
                    startCallback();
                    this.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                onShellOpenResultListener.onOpenResult(false, -3);
                            } finally {
                                Interactive.this.endCallback();
                            }
                        }
                    });
                } else {
                    onShellOpenResultListener.onOpenResult(false, -3);
                }
            }
        }

        protected void finalize() throws Throwable {
            if (!this.closed && Debug.getSanityChecksEnabledEffective()) {
                Debug.log(ShellNotClosedException.EXCEPTION_NOT_CLOSED);
                throw new ShellNotClosedException();
            }
            super.finalize();
        }

        @AnyThread
        public synchronized void addCommand(@NonNull Object obj) {
            addCommand(obj, 0, null);
        }

        @AnyThread
        public synchronized void addCommand(@NonNull Object obj, int i, @Nullable OnResult onResult) {
            this.commands.add(new Command(obj, i, onResult));
            runNextCommand();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void runNextCommand() {
            runNextCommand(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void handleWatchdog() {
            int i;
            if (this.watchdog != null && this.watchdogTimeout != 0) {
                if (!isRunning()) {
                    i = -2;
                    Debug.log(String.format(Locale.ENGLISH, "[%s%%] SHELL_DIED", this.shell.toUpperCase(Locale.ENGLISH)));
                } else {
                    int i2 = this.watchdogCount;
                    this.watchdogCount = i2 + 1;
                    if (i2 >= this.watchdogTimeout) {
                        i = -1;
                        Debug.log(String.format(Locale.ENGLISH, "[%s%%] WATCHDOG_EXIT", this.shell.toUpperCase(Locale.ENGLISH)));
                    }
                }
                if (this.command != null) {
                    postCallback(this.command, i, this.bufferSTDOUT, this.bufferSTDERR, null);
                }
                this.command = null;
                this.bufferSTDOUT = null;
                this.bufferSTDERR = null;
                this.idle = true;
                this.opening = false;
                this.watchdog.shutdown();
                this.watchdog = null;
                kill();
            }
        }

        private void startWatchdog() {
            if (this.watchdogTimeout != 0) {
                this.watchdogCount = 0;
                this.watchdog = new ScheduledThreadPoolExecutor(1);
                this.watchdog.scheduleAtFixedRate(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Interactive.this.handleWatchdog();
                    }
                }, 1L, 1L, TimeUnit.SECONDS);
            }
        }

        private void stopWatchdog() {
            if (this.watchdog != null) {
                this.watchdog.shutdownNow();
                this.watchdog = null;
            }
        }

        private void runNextCommand(boolean z) {
            boolean isRunning = isRunning();
            if (!isRunning || this.closed) {
                this.idle = true;
                this.opening = false;
            }
            if (isRunning && !this.closed && this.idle && this.commands.size() > 0) {
                Command command = this.commands.get(0);
                this.commands.remove(0);
                this.bufferSTDOUT = null;
                this.bufferSTDERR = null;
                this.lastExitCode = 0;
                this.lastMarkerSTDOUT = null;
                this.lastMarkerSTDERR = null;
                if (command.commands.length > 0) {
                    if (this.STDIN != null && this.STDOUT != null) {
                        try {
                            if (command.onCommandResultListener == null) {
                                if (command.onCommandResultListener2 != null) {
                                    this.bufferSTDOUT = Collections.synchronizedList(new ArrayList());
                                    this.bufferSTDERR = Collections.synchronizedList(new ArrayList());
                                }
                            } else {
                                this.bufferSTDOUT = Collections.synchronizedList(new ArrayList());
                            }
                            this.idle = false;
                            this.command = command;
                            if (command.onCommandInputStreamListener != null) {
                                if (!this.STDOUT.isSuspended()) {
                                    if (Thread.currentThread().getId() == this.STDOUT.getId()) {
                                        this.STDOUT.suspendGobbling();
                                    } else {
                                        this.STDIN.write("echo inputstream\n".getBytes("UTF-8"));
                                        this.STDIN.flush();
                                        this.STDOUT.waitForSuspend();
                                    }
                                }
                            } else {
                                this.STDOUT.resumeGobbling();
                                startWatchdog();
                            }
                            for (String str : command.commands) {
                                Debug.logCommand(String.format(Locale.ENGLISH, "[%s+] %s", this.shell.toUpperCase(Locale.ENGLISH), str));
                                this.STDIN.write((str + "\n").getBytes("UTF-8"));
                            }
                            this.STDIN.write(("echo " + command.marker + " $?\n").getBytes("UTF-8"));
                            this.STDIN.write(("echo " + command.marker + " >&2\n").getBytes("UTF-8"));
                            this.STDIN.flush();
                            if (command.onCommandInputStreamListener != null) {
                                command.markerInputStream = new MarkerInputStream(this.STDOUT, command.marker);
                                postCallback(command, 0, null, null, command.markerInputStream);
                            }
                        } catch (IOException e) {
                        }
                    }
                } else {
                    runNextCommand(false);
                }
            } else if (!isRunning || this.closed) {
                Debug.log(String.format(Locale.ENGLISH, "[%s%%] SHELL_DIED", this.shell.toUpperCase(Locale.ENGLISH)));
                while (this.commands.size() > 0) {
                    postCallback(this.commands.remove(0), -2, null, null, null);
                }
                onClosed();
            }
            if (this.idle) {
                if (isRunning && this.doCloseWhenIdle) {
                    this.doCloseWhenIdle = false;
                    closeImmediately(true);
                }
                if (z) {
                    synchronized (this.idleSync) {
                        this.idleSync.notifyAll();
                    }
                }
            }
            if (this.lastOpening && !this.opening) {
                this.lastOpening = this.opening;
                synchronized (this.openingSync) {
                    this.openingSync.notifyAll();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void processMarker() {
            if (this.command != null && this.command.marker.equals(this.lastMarkerSTDOUT) && this.command.marker.equals(this.lastMarkerSTDERR)) {
                postCallback(this.command, this.lastExitCode, this.bufferSTDOUT, this.bufferSTDERR, null);
                stopWatchdog();
                this.command = null;
                this.bufferSTDOUT = null;
                this.bufferSTDERR = null;
                this.idle = true;
                this.opening = false;
                runNextCommand();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void processLine(@NonNull final String str, @Nullable final Object obj, final boolean z) {
            if (obj != null) {
                if (this.handler != null) {
                    startCallback();
                    this.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (obj instanceof StreamGobbler.OnLineListener) {
                                    ((StreamGobbler.OnLineListener) obj).onLine(str);
                                } else if ((obj instanceof OnCommandLineSTDOUT) && !z) {
                                    ((OnCommandLineSTDOUT) obj).onSTDOUT(str);
                                } else if ((obj instanceof OnCommandLineSTDERR) && z) {
                                    ((OnCommandLineSTDERR) obj).onSTDERR(str);
                                }
                            } finally {
                                Interactive.this.endCallback();
                            }
                        }
                    });
                } else if (obj instanceof StreamGobbler.OnLineListener) {
                    ((StreamGobbler.OnLineListener) obj).onLine(str);
                } else if ((obj instanceof OnCommandLineSTDOUT) && !z) {
                    ((OnCommandLineSTDOUT) obj).onSTDOUT(str);
                } else if ((obj instanceof OnCommandLineSTDERR) && z) {
                    ((OnCommandLineSTDERR) obj).onSTDERR(str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void addBuffer(@NonNull String str, boolean z) {
            if (z) {
                if (this.bufferSTDERR != null) {
                    this.bufferSTDERR.add(str);
                } else if (this.wantSTDERR && this.bufferSTDOUT != null) {
                    this.bufferSTDOUT.add(str);
                }
            } else if (this.bufferSTDOUT != null) {
                this.bufferSTDOUT.add(str);
            }
        }

        void startCallback() {
            synchronized (this.callbackSync) {
                this.callbacks++;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean postCallback(@NonNull final Command command, final int i, @Nullable final List<String> list, @Nullable final List<String> list2, @Nullable final InputStream inputStream) {
            if (command.onCommandResultListener == null && command.onCommandResultListener2 == null && command.onCommandLineListener == null && command.onCommandInputStreamListener == null) {
                return true;
            }
            if (this.handler == null || command.commands == Shell.availableTestCommands) {
                if (inputStream == null) {
                    if (command.onCommandResultListener != null) {
                        command.onCommandResultListener.onCommandResult(command.code, i, list != null ? list : this.emptyStringList);
                    }
                    if (command.onCommandResultListener2 != null) {
                        command.onCommandResultListener2.onCommandResult(command.code, i, list != null ? list : this.emptyStringList, list2 != null ? list2 : this.emptyStringList);
                    }
                    if (command.onCommandLineListener != null) {
                        command.onCommandLineListener.onCommandResult(command.code, i);
                    }
                    if (command.onCommandInputStreamListener != null) {
                        command.onCommandInputStreamListener.onCommandResult(command.code, i);
                    }
                } else if (command.onCommandInputStreamListener != null) {
                    command.onCommandInputStreamListener.onInputStream(inputStream);
                }
                return true;
            }
            startCallback();
            this.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.5
                @Override // java.lang.Runnable
                public void run() {
                    List<String> list3;
                    List<String> list4;
                    List<String> list5;
                    try {
                        if (inputStream == null) {
                            if (command.onCommandResultListener != null) {
                                OnCommandResultListener onCommandResultListener = command.onCommandResultListener;
                                int i2 = command.code;
                                int i3 = i;
                                if (list == null) {
                                    list5 = Interactive.this.emptyStringList;
                                } else {
                                    list5 = list;
                                }
                                onCommandResultListener.onCommandResult(i2, i3, list5);
                            }
                            if (command.onCommandResultListener2 != null) {
                                OnCommandResultListener2 onCommandResultListener2 = command.onCommandResultListener2;
                                int i4 = command.code;
                                int i5 = i;
                                if (list == null) {
                                    list3 = Interactive.this.emptyStringList;
                                } else {
                                    list3 = list;
                                }
                                if (list2 == null) {
                                    list4 = Interactive.this.emptyStringList;
                                } else {
                                    list4 = list2;
                                }
                                onCommandResultListener2.onCommandResult(i4, i5, list3, list4);
                            }
                            if (command.onCommandLineListener != null) {
                                command.onCommandLineListener.onCommandResult(command.code, i);
                            }
                            if (command.onCommandInputStreamListener != null) {
                                command.onCommandInputStreamListener.onCommandResult(command.code, i);
                            }
                        } else if (command.onCommandInputStreamListener != null) {
                            command.onCommandInputStreamListener.onInputStream(inputStream);
                        }
                    } finally {
                        Interactive.this.endCallback();
                    }
                }
            });
            return false;
        }

        void endCallback() {
            synchronized (this.callbackSync) {
                this.callbacks--;
                if (this.callbacks == 0) {
                    this.callbackSync.notifyAll();
                }
            }
        }

        private synchronized boolean open() {
            boolean z;
            Debug.log(String.format(Locale.ENGLISH, "[%s%%] START", this.shell.toUpperCase(Locale.ENGLISH)));
            try {
                if (this.environment.size() == 0) {
                    this.process = Runtime.getRuntime().exec(this.shell);
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.putAll(System.getenv());
                    hashMap.putAll(this.environment);
                    int i = 0;
                    String[] strArr = new String[hashMap.size()];
                    for (Map.Entry entry : hashMap.entrySet()) {
                        strArr[i] = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
                        i++;
                    }
                    this.process = Runtime.getRuntime().exec(this.shell, strArr);
                }
            } catch (IOException e) {
                z = false;
            }
            if (this.process == null) {
                throw new NullPointerException();
            }
            StreamGobbler.OnStreamClosedListener onStreamClosedListener = new StreamGobbler.OnStreamClosedListener() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.6
                @Override // eu.chainfire.libsuperuser.StreamGobbler.OnStreamClosedListener
                public void onStreamClosed() {
                    boolean z2;
                    MarkerInputStream markerInputStream;
                    if (Interactive.this.shellDiesOnSTDOUTERRClose || !Interactive.this.isRunning()) {
                        if (Interactive.this.STDERR != null && Thread.currentThread() == Interactive.this.STDOUT) {
                            Interactive.this.STDERR.resumeGobbling();
                        }
                        if (Interactive.this.STDOUT != null && Thread.currentThread() == Interactive.this.STDERR) {
                            Interactive.this.STDOUT.resumeGobbling();
                        }
                        synchronized (Interactive.this.STDclosedSync) {
                            if (Thread.currentThread() == Interactive.this.STDOUT) {
                                Interactive.this.STDOUTclosed = true;
                            }
                            if (Thread.currentThread() == Interactive.this.STDERR) {
                                Interactive.this.STDERRclosed = true;
                            }
                            z2 = Interactive.this.STDOUTclosed && Interactive.this.STDERRclosed;
                            Command command = Interactive.this.command;
                            if (command != null && (markerInputStream = command.markerInputStream) != null) {
                                markerInputStream.setEOF();
                            }
                        }
                        if (z2) {
                            Interactive.this.waitForCallbacks();
                            synchronized (Interactive.this) {
                                if (Interactive.this.command != null) {
                                    Interactive.this.postCallback(Interactive.this.command, -2, Interactive.this.bufferSTDOUT, Interactive.this.bufferSTDERR, null);
                                    Interactive.this.command = null;
                                }
                                Interactive.this.closed = true;
                                Interactive.this.opening = false;
                                Interactive.this.runNextCommand();
                            }
                        }
                    }
                }
            };
            this.STDIN = new DataOutputStream(this.process.getOutputStream());
            this.STDOUT = new StreamGobbler(this.shell.toUpperCase(Locale.ENGLISH) + "-", this.process.getInputStream(), new StreamGobbler.OnLineListener() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.7
                @Override // eu.chainfire.libsuperuser.StreamGobbler.OnLineListener
                public void onLine(@NonNull String str) {
                    Command command = Interactive.this.command;
                    if (command != null && command.onCommandInputStreamListener != null && str.equals("inputstream")) {
                        if (Interactive.this.STDOUT != null) {
                            Interactive.this.STDOUT.suspendGobbling();
                            return;
                        }
                        return;
                    }
                    synchronized (Interactive.this) {
                        if (Interactive.this.command != null) {
                            String str2 = str;
                            String str3 = null;
                            int indexOf = str.indexOf(Interactive.this.command.marker);
                            if (indexOf == 0) {
                                str2 = null;
                                str3 = str;
                            } else if (indexOf > 0) {
                                str2 = str.substring(0, indexOf);
                                str3 = str.substring(indexOf);
                            }
                            if (str2 != null) {
                                Interactive.this.addBuffer(str2, false);
                                Interactive.this.processLine(str2, Interactive.this.onSTDOUTLineListener, false);
                                Interactive.this.processLine(str2, Interactive.this.command.onCommandLineListener, false);
                            }
                            if (str3 != null) {
                                try {
                                    Interactive.this.lastExitCode = Integer.valueOf(str3.substring(Interactive.this.command.marker.length() + 1), 10).intValue();
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                Interactive.this.lastMarkerSTDOUT = Interactive.this.command.marker;
                                Interactive.this.processMarker();
                            }
                        }
                    }
                }
            }, onStreamClosedListener);
            this.STDERR = new StreamGobbler(this.shell.toUpperCase(Locale.ENGLISH) + "*", this.process.getErrorStream(), new StreamGobbler.OnLineListener() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.8
                @Override // eu.chainfire.libsuperuser.StreamGobbler.OnLineListener
                public void onLine(@NonNull String str) {
                    synchronized (Interactive.this) {
                        if (Interactive.this.command != null) {
                            String str2 = str;
                            int indexOf = str.indexOf(Interactive.this.command.marker);
                            if (indexOf == 0) {
                                str2 = null;
                            } else if (indexOf > 0) {
                                str2 = str.substring(0, indexOf);
                            }
                            if (str2 != null) {
                                Interactive.this.addBuffer(str2, true);
                                Interactive.this.processLine(str2, Interactive.this.onSTDERRLineListener, true);
                                Interactive.this.processLine(str2, Interactive.this.command.onCommandLineListener, true);
                                Interactive.this.processLine(str2, Interactive.this.command.onCommandInputStreamListener, true);
                            }
                            if (indexOf >= 0) {
                                Interactive.this.lastMarkerSTDERR = Interactive.this.command.marker;
                                Interactive.this.processMarker();
                            }
                        }
                    }
                }
            }, onStreamClosedListener);
            this.STDOUT.start();
            this.STDERR.start();
            this.running = true;
            this.closed = false;
            runNextCommand();
            z = true;
            return z;
        }

        protected void onClosed() {
        }

        @WorkerThread
        public void close() {
            closeImmediately();
        }

        @WorkerThread
        public void closeImmediately() {
            closeImmediately(false);
        }

        protected void closeImmediately(boolean z) {
            if (this.STDIN == null || this.STDOUT == null || this.STDERR == null || this.process == null) {
                throw new NullPointerException();
            }
            boolean isIdle = isIdle();
            synchronized (this) {
                if (this.running) {
                    this.running = false;
                    this.closed = true;
                    if (!isRunning()) {
                        onClosed();
                        return;
                    }
                    if (!isIdle && Debug.getSanityChecksEnabledEffective() && Debug.onMainThread()) {
                        Debug.log(ShellOnMainThreadException.EXCEPTION_NOT_IDLE);
                        throw new ShellOnMainThreadException(ShellOnMainThreadException.EXCEPTION_NOT_IDLE);
                    }
                    if (!isIdle) {
                        waitForIdle();
                    }
                    try {
                        try {
                            this.STDIN.write("exit\n".getBytes("UTF-8"));
                            this.STDIN.flush();
                        } catch (IOException e) {
                            try {
                                if (!e.getMessage().contains("EPIPE") && !e.getMessage().contains("Stream closed")) {
                                    throw e;
                                }
                            } catch (IOException e2) {
                            }
                        }
                        this.process.waitFor();
                        try {
                            this.STDIN.close();
                        } catch (IOException e3) {
                        }
                        if (Thread.currentThread() != this.STDOUT) {
                            this.STDOUT.resumeGobbling();
                        }
                        if (Thread.currentThread() != this.STDERR) {
                            this.STDERR.resumeGobbling();
                        }
                        if (Thread.currentThread() != this.STDOUT && Thread.currentThread() != this.STDERR) {
                            this.STDOUT.join();
                            this.STDERR.join();
                        }
                        stopWatchdog();
                        this.process.destroy();
                    } catch (InterruptedException e4) {
                    }
                    Debug.log(String.format(Locale.ENGLISH, "[%s%%] END", this.shell.toUpperCase(Locale.ENGLISH)));
                    onClosed();
                }
            }
        }

        @AnyThread
        public void closeWhenIdle() {
            if (this.idle) {
                closeImmediately(true);
            } else {
                this.doCloseWhenIdle = true;
            }
        }

        @WorkerThread
        public synchronized void kill() {
            if (this.STDIN == null || this.process == null) {
                throw new NullPointerException();
            }
            this.running = false;
            this.closed = true;
            try {
                this.STDIN.close();
            } catch (IOException e) {
            }
            try {
                this.process.destroy();
            } catch (Exception e2) {
            }
            this.idle = true;
            this.opening = false;
            synchronized (this.idleSync) {
                this.idleSync.notifyAll();
            }
            if (this.lastOpening && !this.opening) {
                this.lastOpening = this.opening;
                synchronized (this.openingSync) {
                    this.openingSync.notifyAll();
                }
            }
            onClosed();
        }

        @AnyThread
        public boolean isOpening() {
            return isRunning() && this.opening;
        }

        @AnyThread
        public boolean isRunning() {
            if (this.process == null) {
                return false;
            }
            try {
                this.process.exitValue();
                return false;
            } catch (IllegalThreadStateException e) {
                return true;
            }
        }

        @AnyThread
        public synchronized boolean isIdle() {
            if (!isRunning()) {
                this.idle = true;
                this.opening = false;
                synchronized (this.idleSync) {
                    this.idleSync.notifyAll();
                }
                if (this.lastOpening && !this.opening) {
                    this.lastOpening = this.opening;
                    synchronized (this.openingSync) {
                        this.openingSync.notifyAll();
                    }
                }
            }
            return this.idle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean waitForCallbacks() {
            if (this.handler != null && this.handler.getLooper() != null && this.handler.getLooper() != Looper.myLooper()) {
                synchronized (this.callbackSync) {
                    while (this.callbacks > 0) {
                        try {
                            this.callbackSync.wait();
                        } catch (InterruptedException e) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        @WorkerThread
        public boolean waitForIdle() {
            if (Debug.getSanityChecksEnabledEffective() && Debug.onMainThread()) {
                Debug.log(ShellOnMainThreadException.EXCEPTION_WAIT_IDLE);
                throw new ShellOnMainThreadException(ShellOnMainThreadException.EXCEPTION_WAIT_IDLE);
            }
            if (isRunning()) {
                synchronized (this.idleSync) {
                    while (!this.idle) {
                        try {
                            this.idleSync.wait();
                        } catch (InterruptedException e) {
                            return false;
                        }
                    }
                }
                return waitForCallbacks();
            }
            return true;
        }

        @WorkerThread
        public boolean waitForOpened(@Nullable Boolean bool) {
            if (Debug.getSanityChecksEnabledEffective() && Debug.onMainThread()) {
                Debug.log(ShellOnMainThreadException.EXCEPTION_WAIT_IDLE);
                throw new ShellOnMainThreadException(ShellOnMainThreadException.EXCEPTION_WAIT_IDLE);
            }
            if (isRunning()) {
                synchronized (this.openingSync) {
                    while (this.opening) {
                        try {
                            this.openingSync.wait();
                        } catch (InterruptedException e) {
                            if (bool != null) {
                                return bool.booleanValue();
                            }
                        }
                    }
                }
            }
            return isRunning();
        }

        @AnyThread
        public boolean hasHandler() {
            return this.handler != null;
        }

        @AnyThread
        public boolean hasCommands() {
            return this.commands.size() > 0;
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj) throws ShellDiedException {
            return run(obj, null, null, false);
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @Nullable final List<String> list, @Nullable final List<String> list2, boolean z) throws ShellDiedException {
            if (z) {
                if (list != null) {
                    list.clear();
                }
                if (list2 != null) {
                    list2.clear();
                }
            }
            final int[] iArr = new int[1];
            addCommand(obj, 0, new OnCommandResultListener2() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.9
                @Override // eu.chainfire.libsuperuser.Shell.OnCommandResultListener2
                public void onCommandResult(int i, int i2, @NonNull List<String> list3, @NonNull List<String> list4) {
                    iArr[0] = i2;
                    if (list != null) {
                        list.addAll(list3);
                    }
                    if (list2 != null) {
                        list2.addAll(list4);
                    }
                }
            });
            waitForIdle();
            if (iArr[0] < 0) {
                throw new ShellDiedException();
            }
            return iArr[0];
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @NonNull final OnSyncCommandLineListener onSyncCommandLineListener) throws ShellDiedException {
            final int[] iArr = new int[1];
            addCommand(obj, 0, new OnCommandLineListener() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.10
                @Override // eu.chainfire.libsuperuser.Shell.OnCommandLineSTDERR
                public void onSTDERR(@NonNull String str) {
                    onSyncCommandLineListener.onSTDERR(str);
                }

                @Override // eu.chainfire.libsuperuser.Shell.OnCommandLineSTDOUT
                public void onSTDOUT(@NonNull String str) {
                    onSyncCommandLineListener.onSTDOUT(str);
                }

                @Override // eu.chainfire.libsuperuser.Shell.OnCommandResultListenerUnbuffered
                public void onCommandResult(int i, int i2) {
                    iArr[0] = i2;
                }
            });
            waitForIdle();
            if (iArr[0] < 0) {
                throw new ShellDiedException();
            }
            return iArr[0];
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @NonNull final OnSyncCommandInputStreamListener onSyncCommandInputStreamListener) throws ShellDiedException {
            final int[] iArr = new int[1];
            addCommand(obj, 0, new OnCommandInputStreamListener() { // from class: eu.chainfire.libsuperuser.Shell.Interactive.11
                @Override // eu.chainfire.libsuperuser.Shell.OnCommandLineSTDERR
                public void onSTDERR(@NonNull String str) {
                    onSyncCommandInputStreamListener.onSTDERR(str);
                }

                @Override // eu.chainfire.libsuperuser.Shell.OnCommandInputStream
                public void onInputStream(@NonNull InputStream inputStream) {
                    onSyncCommandInputStreamListener.onInputStream(inputStream);
                }

                @Override // eu.chainfire.libsuperuser.Shell.OnCommandResultListenerUnbuffered
                public void onCommandResult(int i, int i2) {
                    iArr[0] = i2;
                }
            });
            waitForIdle();
            if (iArr[0] < 0) {
                throw new ShellDiedException();
            }
            return iArr[0];
        }
    }

    /* loaded from: classes.dex */
    public static class Threaded extends Interactive {
        private static int threadCounter = 0;
        private volatile boolean closeEvenIfPooled;

        @NonNull
        private final HandlerThread handlerThread;
        private final Object onCloseCalledSync;
        private volatile boolean onClosedCalled;
        private volatile boolean onPoolRemoveCalled;
        private final Object onPoolRemoveCalledSync;
        private final boolean pooled;
        private volatile boolean reserved;

        private static int incThreadCounter() {
            int i;
            synchronized (Threaded.class) {
                i = threadCounter;
                threadCounter++;
            }
            return i;
        }

        private static Handler createHandlerThread() {
            HandlerThread handlerThread = new HandlerThread("Shell.Threaded#" + incThreadCounter());
            handlerThread.start();
            return new Handler(handlerThread.getLooper());
        }

        protected Threaded(Builder builder, OnShellOpenResultListener onShellOpenResultListener, boolean z) {
            super(builder.setHandler(createHandlerThread()).setDetectOpen(true).setShellDiesOnSTDOUTERRClose(true), onShellOpenResultListener);
            this.onCloseCalledSync = new Object();
            this.onClosedCalled = false;
            this.onPoolRemoveCalledSync = new Object();
            this.onPoolRemoveCalled = false;
            this.reserved = true;
            this.closeEvenIfPooled = false;
            this.handlerThread = (HandlerThread) this.handler.getLooper().getThread();
            this.pooled = z;
        }

        @Override // eu.chainfire.libsuperuser.Shell.Interactive
        protected void finalize() throws Throwable {
            if (this.pooled) {
                this.closed = true;
            }
            super.finalize();
        }

        @Override // eu.chainfire.libsuperuser.Shell.Interactive
        @AnyThread
        public void close() {
            if (this.pooled) {
                super.closeWhenIdle();
            } else {
                closeWhenIdle();
            }
        }

        @Override // eu.chainfire.libsuperuser.Shell.Interactive
        protected void closeImmediately(boolean z) {
            if (this.pooled) {
                if (z) {
                    synchronized (this.onPoolRemoveCalledSync) {
                        if (!this.onPoolRemoveCalled) {
                            Pool.releaseReservation(this);
                        }
                        if (this.closeEvenIfPooled) {
                            super.closeImmediately(true);
                        }
                    }
                    return;
                }
                synchronized (this.onPoolRemoveCalledSync) {
                    if (!this.onPoolRemoveCalled) {
                        this.onPoolRemoveCalled = true;
                        Pool.removeShell(this);
                    }
                }
                super.closeImmediately(false);
                return;
            }
            super.closeImmediately(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void closeWhenIdle(boolean z) {
            if (this.pooled) {
                synchronized (this.onPoolRemoveCalledSync) {
                    if (!this.onPoolRemoveCalled) {
                        this.onPoolRemoveCalled = true;
                        Pool.removeShell(this);
                    }
                }
                if (z) {
                    this.closeEvenIfPooled = true;
                }
            }
            super.closeWhenIdle();
        }

        @Override // eu.chainfire.libsuperuser.Shell.Interactive
        @AnyThread
        public void closeWhenIdle() {
            closeWhenIdle(false);
        }

        synchronized boolean wasPoolRemoveCalled() {
            return this.onPoolRemoveCalled;
        }

        @Override // eu.chainfire.libsuperuser.Shell.Interactive
        protected void onClosed() {
            if (this.pooled) {
                synchronized (this.onPoolRemoveCalledSync) {
                    if (!this.onPoolRemoveCalled) {
                        this.onPoolRemoveCalled = true;
                        Pool.removeShell(this);
                    }
                }
            }
            synchronized (this.onCloseCalledSync) {
                if (!this.onClosedCalled) {
                    this.onClosedCalled = true;
                    super.onClosed();
                    if (this.handlerThread.isAlive()) {
                        this.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Threaded.1
                            @Override // java.lang.Runnable
                            public void run() {
                                synchronized (Threaded.this.callbackSync) {
                                    if (Threaded.this.callbacks > 0) {
                                        Threaded.this.handler.postDelayed(this, 1000L);
                                    } else if (Build.VERSION.SDK_INT >= 18) {
                                        Threaded.this.handlerThread.quitSafely();
                                    } else {
                                        Threaded.this.handlerThread.quit();
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }

        @Nullable
        @AnyThread
        public ThreadedAutoCloseable ac() {
            if (this instanceof ThreadedAutoCloseable) {
                return (ThreadedAutoCloseable) this;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isReserved() {
            return this.reserved;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReserved(boolean z) {
            this.reserved = z;
        }
    }

    @TargetApi(19)
    /* loaded from: classes.dex */
    public static class ThreadedAutoCloseable extends Threaded implements AutoCloseable {
        protected ThreadedAutoCloseable(@NonNull Builder builder, OnShellOpenResultListener onShellOpenResultListener, boolean z) {
            super(builder, onShellOpenResultListener, z);
        }
    }

    /* loaded from: classes.dex */
    public static class PoolWrapper implements DeprecatedSyncCommands, SyncCommands {
        private final String shellCommand;

        @AnyThread
        public PoolWrapper(@NonNull String str) {
            this.shellCommand = str;
        }

        @NonNull
        @AnyThread
        public Threaded get() throws ShellDiedException {
            return Pool.get(this.shellCommand);
        }

        @NonNull
        @AnyThread
        public Threaded get(@Nullable OnShellOpenResultListener onShellOpenResultListener) throws ShellDiedException {
            return Pool.get(this.shellCommand, onShellOpenResultListener);
        }

        @NonNull
        @AnyThread
        public Threaded getUnpooled() {
            return Pool.getUnpooled(this.shellCommand);
        }

        @NonNull
        @AnyThread
        public Threaded getUnpooled(@Nullable OnShellOpenResultListener onShellOpenResultListener) {
            return Pool.getUnpooled(this.shellCommand, onShellOpenResultListener);
        }

        @Override // eu.chainfire.libsuperuser.Shell.DeprecatedSyncCommands
        @Nullable
        @WorkerThread
        @Deprecated
        public List<String> run(@NonNull Object obj, final boolean z) {
            try {
                Threaded threaded = get();
                try {
                    final int[] iArr = new int[1];
                    final ArrayList arrayList = new ArrayList();
                    threaded.addCommand(obj, 0, new OnCommandResultListener2() { // from class: eu.chainfire.libsuperuser.Shell.PoolWrapper.1
                        @Override // eu.chainfire.libsuperuser.Shell.OnCommandResultListener2
                        public void onCommandResult(int i, int i2, @NonNull List<String> list, @NonNull List<String> list2) {
                            iArr[0] = i2;
                            arrayList.addAll(list);
                            if (z) {
                                arrayList.addAll(list2);
                            }
                        }
                    });
                    threaded.waitForIdle();
                    if (iArr[0] < 0) {
                        return null;
                    }
                    threaded.close();
                    return arrayList;
                } finally {
                    threaded.close();
                }
            } catch (ShellDiedException e) {
                return null;
            }
        }

        @Override // eu.chainfire.libsuperuser.Shell.DeprecatedSyncCommands
        @Nullable
        @WorkerThread
        @Deprecated
        public List<String> run(@NonNull Object obj, @Nullable String[] strArr, boolean z) {
            String[] strArr2;
            if (strArr == null) {
                return run(obj, z);
            }
            if (obj instanceof String) {
                strArr2 = new String[]{(String) obj};
            } else if (obj instanceof List) {
                strArr2 = (String[]) ((List) obj).toArray(new String[0]);
            } else if (obj instanceof String[]) {
                strArr2 = (String[]) obj;
            } else {
                throw new IllegalArgumentException("commands parameter must be of type String, List<String> or String[]");
            }
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                int indexOf = str.indexOf("=");
                if (indexOf >= 0) {
                    boolean equals = str.substring(indexOf + 1, indexOf + 2).equals("\"");
                    sb.append((CharSequence) str, 0, indexOf);
                    sb.append(equals ? "=" : "=\"");
                    sb.append(str.substring(indexOf + 1));
                    sb.append(equals ? " " : "\" ");
                }
            }
            sb.append("sh -c \"\n");
            for (String str2 : strArr2) {
                sb.append(str2);
                sb.append("\n");
            }
            sb.append("\"");
            return run(new String[]{sb.toString().replace("\\", "\\\\").replace("$", "\\$")}, z);
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj) throws ShellDiedException {
            return run(obj, null, null, false);
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @Nullable List<String> list, @Nullable List<String> list2, boolean z) throws ShellDiedException {
            Threaded threaded = get();
            try {
                return threaded.run(obj, list, list2, z);
            } finally {
                threaded.close();
            }
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @NonNull OnSyncCommandLineListener onSyncCommandLineListener) throws ShellDiedException {
            Threaded threaded = get();
            try {
                return threaded.run(obj, onSyncCommandLineListener);
            } finally {
                threaded.close();
            }
        }

        @Override // eu.chainfire.libsuperuser.Shell.SyncCommands
        @WorkerThread
        public int run(@NonNull Object obj, @NonNull OnSyncCommandInputStreamListener onSyncCommandInputStreamListener) throws ShellDiedException {
            Threaded threaded = get();
            try {
                return threaded.run(obj, onSyncCommandInputStreamListener);
            } finally {
                threaded.close();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Pool {
        public static final OnNewBuilderListener defaultOnNewBuilderListener = new OnNewBuilderListener() { // from class: eu.chainfire.libsuperuser.Shell.Pool.1
            @Override // eu.chainfire.libsuperuser.Shell.Pool.OnNewBuilderListener
            @NonNull
            public Builder newBuilder() {
                return new Builder().setWantSTDERR(true).setWatchdogTimeout(0).setMinimalLogging(false);
            }
        };

        @Nullable
        private static OnNewBuilderListener onNewBuilderListener = null;

        @NonNull
        private static Map<String, ArrayList<Threaded>> pool = new HashMap();
        private static int poolSize = 4;
        public static final PoolWrapper SH = getWrapper("sh");
        public static final PoolWrapper SU = getWrapper("su");

        /* loaded from: classes.dex */
        public interface OnNewBuilderListener {
            @NonNull
            Builder newBuilder();
        }

        @Nullable
        @AnyThread
        public static synchronized OnNewBuilderListener getOnNewBuilderListener() {
            OnNewBuilderListener onNewBuilderListener2;
            synchronized (Pool.class) {
                onNewBuilderListener2 = onNewBuilderListener;
            }
            return onNewBuilderListener2;
        }

        @AnyThread
        public static synchronized void setOnNewBuilderListener(@Nullable OnNewBuilderListener onNewBuilderListener2) {
            synchronized (Pool.class) {
                onNewBuilderListener = onNewBuilderListener2;
            }
        }

        @AnyThread
        public static synchronized int getPoolSize() {
            int i;
            synchronized (Pool.class) {
                i = poolSize;
            }
            return i;
        }

        @AnyThread
        public static synchronized void setPoolSize(int i) {
            synchronized (Pool.class) {
                int max = Math.max(i, 1);
                if (max != poolSize) {
                    poolSize = max;
                    cleanup(null, false);
                }
            }
        }

        @NonNull
        @AnyThread
        private static Builder newBuilder() {
            synchronized (Pool.class) {
                if (onNewBuilderListener != null) {
                    return onNewBuilderListener.newBuilder();
                }
                return defaultOnNewBuilderListener.newBuilder();
            }
        }

        @NonNull
        @AnyThread
        public static Threaded getUnpooled(@NonNull String str) {
            return getUnpooled(str, null);
        }

        @NonNull
        @AnyThread
        public static Threaded getUnpooled(@NonNull String str, @Nullable OnShellOpenResultListener onShellOpenResultListener) {
            return newInstance(str, onShellOpenResultListener, false);
        }

        private static Threaded newInstance(@NonNull String str, @Nullable OnShellOpenResultListener onShellOpenResultListener, boolean z) {
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = Integer.valueOf(z ? 1 : 0);
            Debug.logPool(String.format(locale, "newInstance(shell:%s, pooled:%d)", objArr));
            return newBuilder().setShell(str).openThreadedEx(onShellOpenResultListener, z);
        }

        private static void cleanup(@Nullable Threaded threaded, boolean z) {
            for (String str : (String[]) pool.keySet().toArray(new String[0])) {
                ArrayList<Threaded> arrayList = pool.get(str);
                if (arrayList != null) {
                    int i = SU.isSU(str) ? poolSize : 1;
                    int i2 = 0;
                    int i3 = 0;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Threaded threaded2 = arrayList.get(size);
                        if (!threaded2.isRunning() || threaded2 == threaded || z) {
                            if (z) {
                                threaded2.closeWhenIdle();
                            }
                            Debug.logPool("shell removed");
                            arrayList.remove(size);
                        } else {
                            i2++;
                            if (!threaded2.isReserved()) {
                                i3++;
                            }
                        }
                    }
                    if (i2 > i && i3 > 1) {
                        int min = Math.min(i3 - 1, i2 - i);
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            Threaded threaded3 = arrayList.get(size2);
                            if (!threaded3.isReserved() && threaded3.isIdle()) {
                                arrayList.remove(size2);
                                Debug.logPool("shell killed");
                                threaded3.closeWhenIdle(true);
                                min--;
                                if (min == 0) {
                                    break;
                                }
                            }
                        }
                    }
                    if (arrayList.size() == 0) {
                        pool.remove(str);
                    }
                }
            }
            if (Debug.getDebug()) {
                for (String str2 : pool.keySet()) {
                    int i4 = 0;
                    ArrayList<Threaded> arrayList2 = pool.get(str2);
                    if (arrayList2 != null) {
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            if (arrayList2.get(i5).isReserved()) {
                                i4++;
                            }
                        }
                        Debug.logPool(String.format(Locale.ENGLISH, "cleanup: shell:%s count:%d reserved:%d", str2, Integer.valueOf(arrayList2.size()), Integer.valueOf(i4)));
                    }
                }
            }
        }

        @NonNull
        @AnyThread
        public static Threaded get(@NonNull String str) throws ShellDiedException {
            return get(str, null);
        }

        @NonNull
        @AnyThread
        @SuppressLint({"WrongThread"})
        public static Threaded get(@NonNull String str, @Nullable final OnShellOpenResultListener onShellOpenResultListener) throws ShellDiedException {
            Threaded threaded = null;
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            synchronized (Pool.class) {
                cleanup(null, false);
                ArrayList<Threaded> arrayList = pool.get(upperCase);
                if (arrayList != null) {
                    Iterator<Threaded> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Threaded next = it.next();
                        if (!next.isReserved()) {
                            threaded = next;
                            threaded.setReserved(true);
                            break;
                        }
                    }
                }
            }
            if (threaded == null) {
                threaded = newInstance(str, onShellOpenResultListener, true);
                if (!threaded.isRunning()) {
                    throw new ShellDiedException();
                }
                if ((!Debug.getSanityChecksEnabledEffective() || !Debug.onMainThread()) && !threaded.waitForOpened(null)) {
                    throw new ShellDiedException();
                }
                synchronized (Pool.class) {
                    if (!threaded.wasPoolRemoveCalled()) {
                        if (pool.get(upperCase) == null) {
                            pool.put(upperCase, new ArrayList<>());
                        }
                        pool.get(upperCase).add(threaded);
                    }
                }
            } else if (onShellOpenResultListener != null) {
                final Threaded threaded2 = threaded;
                threaded.startCallback();
                threaded.handler.post(new Runnable() { // from class: eu.chainfire.libsuperuser.Shell.Pool.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            OnShellOpenResultListener.this.onOpenResult(true, 0);
                        } finally {
                            threaded2.endCallback();
                        }
                    }
                });
            }
            return threaded;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void releaseReservation(@NonNull Threaded threaded) {
            Debug.logPool("releaseReservation");
            threaded.setReserved(false);
            cleanup(null, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void removeShell(@NonNull Threaded threaded) {
            synchronized (Pool.class) {
                Debug.logPool("removeShell");
                cleanup(threaded, false);
            }
        }

        @AnyThread
        public static synchronized void closeAll() {
            synchronized (Pool.class) {
                cleanup(null, true);
            }
        }

        @AnyThread
        public static PoolWrapper getWrapper(@NonNull String str) {
            if (str.toUpperCase(Locale.ENGLISH).equals("SH") && SH != null) {
                return SH;
            }
            if (!str.toUpperCase(Locale.ENGLISH).equals("SU") || SU == null) {
                return new PoolWrapper(str);
            }
            return SU;
        }
    }
}
