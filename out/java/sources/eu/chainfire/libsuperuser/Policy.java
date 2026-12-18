package eu.chainfire.libsuperuser;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import eu.chainfire.libsuperuser.Shell;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Policy {
    private static final int MAX_POLICY_LENGTH = 4064;
    private static final Object synchronizer = new Object();

    @Nullable
    private static volatile Boolean canInject = null;
    private static volatile boolean injected = false;

    @NonNull
    protected abstract String[] getPolicies();

    @AnyThread
    public static boolean haveInjected() {
        return injected;
    }

    @AnyThread
    public static void resetInjected() {
        synchronized (synchronizer) {
            injected = false;
        }
    }

    @WorkerThread
    public static boolean canInject() {
        synchronized (synchronizer) {
            if (canInject != null) {
                return canInject.booleanValue();
            }
            canInject = false;
            List<String> run = Shell.run("sh", new String[]{"supolicy"}, null, false);
            if (run != null) {
                Iterator<String> it = run.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().contains("supolicy")) {
                        canInject = true;
                        break;
                    }
                }
            }
            return canInject.booleanValue();
        }
    }

    @AnyThread
    public static void resetCanInject() {
        synchronized (synchronizer) {
            canInject = null;
        }
    }

    @Nullable
    protected List<String> getInjectCommands() {
        return getInjectCommands(true);
    }

    @Nullable
    @WorkerThread
    protected List<String> getInjectCommands(boolean z) {
        synchronized (synchronizer) {
            if (!Shell.SU.isSELinuxEnforcing()) {
                return null;
            }
            if (z && !canInject()) {
                return null;
            }
            if (injected) {
                return null;
            }
            String[] policies = getPolicies();
            if (policies != null && policies.length > 0) {
                ArrayList arrayList = new ArrayList();
                String str = BuildConfig.FLAVOR;
                for (String str2 : policies) {
                    if (str.length() == 0 || str.length() + str2.length() + 3 < MAX_POLICY_LENGTH) {
                        str = str + " \"" + str2 + "\"";
                    } else {
                        arrayList.add("supolicy --live" + str);
                        str = BuildConfig.FLAVOR;
                    }
                }
                if (str.length() > 0) {
                    arrayList.add("supolicy --live" + str);
                }
                return arrayList;
            }
            return null;
        }
    }

    @WorkerThread
    public void inject() {
        synchronized (synchronizer) {
            List<String> injectCommands = getInjectCommands();
            if (injectCommands != null && injectCommands.size() > 0) {
                Shell.SU.run(injectCommands);
            }
            injected = true;
        }
    }

    @WorkerThread
    public void inject(@NonNull Shell.Interactive interactive, boolean z) {
        synchronized (synchronizer) {
            List<String> injectCommands = getInjectCommands(z);
            if (injectCommands != null && injectCommands.size() > 0) {
                interactive.addCommand(injectCommands);
                if (z) {
                    interactive.waitForIdle();
                }
            }
            injected = true;
        }
    }
}
