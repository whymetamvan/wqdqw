package pmm.by.riverxe.hacker;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.Html;
import android.util.Base64;
import android.util.Log;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes.dex */
public class FFMainActivity {
    public static String FFMainActivity = null;
    private static final String TAG = "Mod Menu";
    public static String cacheDir;

    public static void FFMainActivity(Context context) {
        String format = new SimpleDateFormat(new String(Base64.decode("eXl5eU1NZGQ=", 88))).format(Calendar.getInstance().getTime());
        Log.d(new String(Base64.decode("dGltZVN0YW1w", 0)), format);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2027, 0, 31);
        gregorianCalendar.add(7, 0);
        if (Integer.parseInt(format) >= Integer.parseInt(new SimpleDateFormat(new String(Base64.decode("eXl5eU1NZGQ=", 88))).format(gregorianCalendar.getTime()))) {
            Toast.makeText(context, Html.fromHtml(new String(Base64.decode("RW5tYSBBaSBTZXJ2aWNlIGV4cGlyZWQg", 89))), 0).show();
            new Intent("android.intent.action.VIEW", Uri.parse(new String(Base64.decode("aHR0cHM6Ly95b3V0dWJlLmNvbS9AZW5tYWkyMz9zaT1HcG1aaTloR3hqQVEtT2dN", 55))));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: pmm.by.riverxe.hacker.FFMainActivity.100000000
                @Override // java.lang.Runnable
                public void run() {
                    System.exit(0);
                }
            }, 100);
        }
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(context)) {
            context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(new StringBuffer().append("package:").append(context.getPackageName()).toString())));
            Process.killProcess(Process.myPid());
        } else {
            new Handler().postDelayed(new Runnable() { // from class: pmm.by.riverxe.hacker.FFMainActivity.100000001
                @Override // java.lang.Runnable
                public void run() {
                }
            }, 1200);
        }
        cacheDir = new StringBuffer().append(context.getCacheDir().getPath()).append("/").toString();
    }
}
