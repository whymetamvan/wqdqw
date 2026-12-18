package eu.chainfire.libsuperuser;

import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@AnyThread
/* loaded from: classes.dex */
public class Debug {
    public static final int LOG_COMMAND = 2;
    public static final int LOG_GENERAL = 1;
    public static final int LOG_NONE = 0;
    public static final int LOG_OUTPUT = 4;
    public static final int LOG_POOL = 8;
    public static final String TAG = "libsuperuser";
    private static boolean debug = false;
    public static final int LOG_ALL = 65535;
    private static int logTypes = LOG_ALL;

    @Nullable
    private static OnLogListener logListener = null;
    private static boolean sanityChecks = true;

    /* loaded from: classes.dex */
    public interface OnLogListener {
        void onLog(int i, String str, String str2);
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    public static boolean getDebug() {
        return debug;
    }

    private static void logCommon(int i, @NonNull String str, @NonNull String str2) {
        if (debug && (logTypes & i) == i) {
            if (logListener != null) {
                logListener.onLog(i, str, str2);
            } else {
                Log.d(TAG, "[libsuperuser][" + str + "]" + ((str2.startsWith("[") || str2.startsWith(" ")) ? BuildConfig.FLAVOR : " ") + str2);
            }
        }
    }

    public static void log(@NonNull String str) {
        logCommon(1, "G", str);
    }

    public static void logCommand(@NonNull String str) {
        logCommon(2, "C", str);
    }

    public static void logOutput(@NonNull String str) {
        logCommon(4, "O", str);
    }

    public static void logPool(@NonNull String str) {
        logCommon(8, "P", str);
    }

    public static void setLogTypeEnabled(int i, boolean z) {
        if (z) {
            logTypes |= i;
        } else {
            logTypes &= i ^ (-1);
        }
    }

    public static boolean getLogTypeEnabled(int i) {
        return (logTypes & i) == i;
    }

    public static boolean getLogTypeEnabledEffective(int i) {
        return getDebug() && getLogTypeEnabled(i);
    }

    public static void setOnLogListener(@Nullable OnLogListener onLogListener) {
        logListener = onLogListener;
    }

    @Nullable
    public static OnLogListener getOnLogListener() {
        return logListener;
    }

    public static void setSanityChecksEnabled(boolean z) {
        sanityChecks = z;
    }

    public static boolean getSanityChecksEnabled() {
        return sanityChecks;
    }

    public static boolean getSanityChecksEnabledEffective() {
        return getDebug() && getSanityChecksEnabled();
    }

    public static boolean onMainThread() {
        return (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper() || Process.myUid() == 0) ? false : true;
    }
}
