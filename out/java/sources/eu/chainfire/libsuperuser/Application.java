package eu.chainfire.libsuperuser;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class Application extends android.app.Application {
    private static final Handler mApplicationHandler = new Handler();

    @AnyThread
    public static void toast(@Nullable Context context, @NonNull final String str) {
        Context context2 = context;
        if (context2 != null) {
            if (!(context2 instanceof Application)) {
                context2 = context2.getApplicationContext();
            }
            if (context2 instanceof Application) {
                final Context context3 = context2;
                ((Application) context2).runInApplicationThread(new Runnable() { // from class: eu.chainfire.libsuperuser.Application.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(context3, str, 1).show();
                    }
                });
            }
        }
    }

    @AnyThread
    public void runInApplicationThread(@NonNull Runnable runnable) {
        mApplicationHandler.post(runnable);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            Class.forName("android.os.AsyncTask");
        } catch (ClassNotFoundException e) {
        }
    }
}
