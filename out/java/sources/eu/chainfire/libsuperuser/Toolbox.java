package eu.chainfire.libsuperuser;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import eu.chainfire.libsuperuser.Shell;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class Toolbox {
    private static final int TOYBOX_SDK = 23;
    private static final Object synchronizer = new Object();

    @Nullable
    private static volatile String toybox = null;

    @WorkerThread
    public static void init() {
        if (toybox == null) {
            if (Build.VERSION.SDK_INT < TOYBOX_SDK) {
                toybox = BuildConfig.FLAVOR;
                return;
            }
            if (Debug.getSanityChecksEnabledEffective() && Debug.onMainThread()) {
                Debug.log(Shell.ShellOnMainThreadException.EXCEPTION_TOOLBOX);
                throw new Shell.ShellOnMainThreadException(Shell.ShellOnMainThreadException.EXCEPTION_TOOLBOX);
            }
            synchronized (synchronizer) {
                toybox = BuildConfig.FLAVOR;
                List<String> run = Shell.SH.run("toybox");
                if (run != null) {
                    toybox = " ";
                    Iterator<String> it = run.iterator();
                    while (it.hasNext()) {
                        toybox += it.next().trim() + " ";
                    }
                }
            }
        }
    }

    @WorkerThread
    public static String command(@NonNull String str, Object... objArr) {
        String str2;
        if (Build.VERSION.SDK_INT < TOYBOX_SDK) {
            return String.format(Locale.ENGLISH, "toolbox " + str, objArr);
        }
        if (toybox == null) {
            init();
        }
        String trim = str.trim();
        int indexOf = trim.indexOf(32);
        if (indexOf >= 0) {
            str2 = trim.substring(0, indexOf);
        } else {
            str2 = trim;
        }
        if (toybox.contains(" " + str2 + " ")) {
            return String.format(Locale.ENGLISH, "toybox " + trim, objArr);
        }
        return String.format(Locale.ENGLISH, "toolbox " + trim, objArr);
    }
}
