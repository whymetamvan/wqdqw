package pmm.by.riverxe.hacker;

import adrt.ADRTLogCatReader;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import eu.chainfire.libsuperuser.Shell;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class Loader extends Service {
    private static Button Bypass;
    public static LinearLayout Lin1;
    public static LinearLayout Lin2;
    public static LinearLayout Lin3;
    private static Button logs;
    static String str;
    private static TextView username;
    public TextView Status;
    public boolean StatusOk;
    private TextView StatusText;
    private LinearLayout TTRIVERXE;
    private TextView acecheatsBypass;
    private ImageView acecheatsCloseImage;
    private RelativeLayout acecheatsCollapseView;
    private LinearLayout acecheatsExpanded;
    private FrameLayout acecheatsFrameLayout;
    private ImageView acecheatsIcon;
    private WindowManager.LayoutParams acecheatsMenuParams;
    private LinearLayout acecheatsPatches;
    private ScrollView acecheatsScrollView;
    private ImageView acecheatsStartImage;
    private WindowManager acecheatsWindowManager;
    private AlertDialog alert;
    WindowManager.LayoutParams canvasLayoutParams;
    private Button close;
    public RelativeLayout collapse_view;
    private EditText edittextvalue;
    private WindowManager.LayoutParams espParams;
    private ImageView ffid;
    public FrameLayout frameLayout;
    private FrameLayout loadingOverlay;
    private TextView logView;
    private LinearLayout mButtonPanel;
    public RelativeLayout mCollapsed;
    public WindowManager mEspWindowManager;
    public LinearLayout mExpanded;
    public View mFloatingView;
    private RelativeLayout mRootContainer;
    private ImageView mViewImage3;
    public WindowManager mWindowManager;
    WindowManager.LayoutParams menuparams;
    private ESPView overlayView;
    public WindowManager.LayoutParams params;
    private LinearLayout patches;
    private FrameLayout rootFrame;
    LinearLayout.LayoutParams scrlLL;
    LinearLayout.LayoutParams scrlLLExpanded;
    private ScrollView scrollView;
    private ImageView startimage;
    private ImageView startimage2;
    private LinearLayout view1;
    private LinearLayout view2;
    public WindowManager windowManager;
    private static int selectedMenu = 0;
    public static String TITLE = "<font face=>PK<font>";
    private boolean acecheatsStyle = false;
    private boolean isLogsOpen = false;
    private boolean isPrepared = false;

    /* loaded from: classes.dex */
    private interface BTN {
        void OnWrite(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface InterfaceBool {
        void OnWrite(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface InterfaceBtn {
        void OnWrite();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface InterfaceInt {
        void OnWrite(int i);
    }

    /* loaded from: classes.dex */
    private interface InterfaceStr {
        void OnWrite(String str);
    }

    public static native String Icon();

    public static native String Icon1();

    private native String Icon2();

    private native String Icon3();

    public static native String Icon5();

    private native String Icon6();

    public static native String Icon7();

    public static native String Icon8();

    public static native String Icon9();

    private native int IconSize();

    private native int IconSize1();

    private native int IconSize2();

    private native int IconSize3();

    private native int IconSize4();

    private native int IconSize7();

    private native int IconSize8();

    private native int IconSize9();

    public static native int Init();

    private native boolean IsConnected();

    private native String[] MenuPro1();

    private native String[] MenuPro2();

    private native String[] MenuPro3();

    private native String[] MenuPro4();

    private native String[] MenuPro5();

    private native String[] MenuPro6();

    private native String RIVERXE();

    private native String Title1();

    private native String Title2();

    private native String Title3();

    private native String Title4();

    private native String Title5();

    private native String Title6();

    private native String TitleMain();

    private native String TitleMain1();

    private native String TitleOnn();

    private native String TitleOnn1();

    public static native String VMOSPatch();

    private native String colourOne();

    private native String colourOne1();

    private native String colourTwo();

    private native String colourTwo1();

    private native String getPayloadPath();

    public native void AntLeech();

    public native void Changes(int i, int i2);

    public native String TitleDarkTeamFooter();

    public native String TitleDarkTeamName();

    public native String TitleDarkTeamUser();

    public native String TitleGodsTeamName();

    public native String TitleacecheatsName();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return (IBinder) null;
    }

    private int getLayoutType() {
        int i;
        if (Build.VERSION.SDK_INT >= 26) {
            i = 2038;
        } else if (Build.VERSION.SDK_INT >= 24) {
            i = 2002;
        } else if (Build.VERSION.SDK_INT >= 23) {
            i = 2005;
        } else {
            i = 2003;
        }
        return i;
    }

    private boolean isLibLoaded(int i, String str2) {
        try {
            ArrayList arrayList = new ArrayList();
            Shell.Pool.SU.run(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("grep -c '").append(str2).toString()).append("' /proc/").toString()).append(i).toString()).append("/maps").toString(), arrayList, (List) null, false);
            if (!arrayList.isEmpty()) {
                return Integer.parseInt(((String) arrayList.get(0)).trim()) > 0;
            }
        } catch (Exception e) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int waitForGameReady(String str2, String str3, int i, int i2) throws InterruptedException {
        long currentTimeMillis = System.currentTimeMillis() + i;
        int i3 = -1;
        while (System.currentTimeMillis() < currentTimeMillis) {
            if (i3 <= 0) {
                i3 = Game(str2);
                if (i3 <= 0) {
                    Thread.sleep(i2);
                }
            }
            if (isLibLoaded(i3, str3)) {
                return i3;
            }
            Thread.sleep(i2);
        }
        return -1;
    }

    private void Running() {
        Handler handler = new Handler();
        handler.post(new Runnable(this, handler) { // from class: pmm.by.riverxe.hacker.Loader.100000000
            private final Loader this$0;
            private final Handler val$handler;

            {
                this.this$0 = this;
                this.val$handler = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.ThreadStatus();
                this.this$0.Thread();
                this.val$handler.postDelayed(this, 1000);
            }
        });
    }

    public int Game(String str2) {
        String str3;
        try {
            ArrayList arrayList = new ArrayList();
            Shell.Pool.SU.run(new StringBuffer().append(new StringBuffer().append("(toolbox ps; toolbox ps -A; toybox ps; toybox ps -A) | grep \" ").append(str2).toString()).append("$\"").toString(), arrayList, (List) null, false);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String trim = ((String) it.next()).trim();
                while (true) {
                    str3 = trim;
                    if (!str3.contains("  ")) {
                        break;
                    }
                    trim = str3.replace("  ", " ");
                }
                String[] split = str3.split(" ");
                if (split.length >= 2) {
                    return Integer.parseInt(split[1]);
                }
            }
            return -1;
        } catch (Shell.ShellDiedException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ThreadStatus() {
        if (this.StatusOk) {
            if (!IsConnected()) {
                this.Status.setText(Html.fromHtml("<b>STATUS : </b><font color='#de0c0c'>Offline</font>"));
            } else {
                this.Status.setText(Html.fromHtml("<b>STATUS : </b><font color='#00FF00'>Online</font>"));
            }
        }
    }

    public void addButton(String str2, InterfaceBtn interfaceBtn) {
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(35));
        layoutParams.setMargins(dp(5), dp(2), dp(5), dp(2));
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(dipToPixels());
        textView.setTextColor(this.acecheatsStyle ? -65536 : -1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#555555"));
        gradientDrawable.setCornerRadius(4);
        if (Build.VERSION.SDK_INT >= 21) {
            textView.setElevation(90.0f);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable, (Drawable) null);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        textView.setBackground(rippleDrawable);
        textView.setTypeface(this.acecheatsStyle ? Typeface.create("serif", 1) : (Typeface) null, 1);
        if (str2.contains(eu.chainfire.libsuperuser.BuildConfig.FLAVOR)) {
            String replace = str2.replace(eu.chainfire.libsuperuser.BuildConfig.FLAVOR, eu.chainfire.libsuperuser.BuildConfig.FLAVOR);
            textView.setText(new StringBuffer().append(replace).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn, textView, replace) { // from class: pmm.by.riverxe.hacker.Loader.100000001
                private boolean isActive = true;
                private final Loader this$0;
                private final TextView val$button;
                private final String val$feature2;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                    this.val$button = textView;
                    this.val$feature2 = replace;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                    if (this.isActive) {
                        this.val$button.setText(new StringBuffer().append(this.val$feature2).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
                        this.isActive = false;
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(Color.parseColor("#555555"));
                        gradientDrawable2.setCornerRadius(4);
                        RippleDrawable rippleDrawable2 = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable2, (Drawable) null);
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.val$button.setElevation(90.0f);
                        }
                        this.val$button.setBackground(rippleDrawable2);
                        return;
                    }
                    this.val$button.setText(new StringBuffer().append(this.val$feature2).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
                    this.isActive = true;
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor("#555555"));
                    gradientDrawable3.setCornerRadius(4);
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.val$button.setElevation(90.0f);
                    }
                    RippleDrawable rippleDrawable3 = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable3, (Drawable) null);
                    gradientDrawable3.setOrientation(GradientDrawable.Orientation.TL_BR);
                    this.val$button.setBackground(rippleDrawable3);
                }
            });
        } else {
            textView.setText(str2);
            textView.setBackground(gradientDrawable);
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn) { // from class: pmm.by.riverxe.hacker.Loader.100000002
                private final Loader this$0;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                }
            });
        }
        this.patches.addView(textView);
    }

    private int dp(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public void lambda$initFloating$1$FloatingViewService(View view) {
        this.collapse_view.setVisibility(0);
        this.mExpanded.setVisibility(8);
    }

    public boolean isViewCollapsed() {
        return this.frameLayout == null || this.collapse_view.getVisibility() == 0;
    }

    public static void accont(String str2) {
        File file = new File(str2);
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        accont(file2.getAbsolutePath());
                    }
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }

    private int m6dp(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    private int convertDipToPixels(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public float dipToPixels() {
        return TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
    }

    void Destroy() {
        View view = this.mFloatingView;
        if (view != null) {
            this.mWindowManager.removeView(view);
            this.mFloatingView = (View) null;
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Thread() {
        if (this.frameLayout == null) {
        }
    }

    public static Drawable bruno_icon(Context context, String str2) {
        byte[] decode = Base64.decode(str2, 0);
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
    }

    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000003
            final View collapsedView;
            final View expandedView;
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Loader this$0;

            {
                this.this$0 = this;
                this.collapsedView = this.this$0.mCollapsed;
                this.expandedView = this.this$0.mExpanded;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        this.initialX = this.this$0.params.x;
                        this.initialY = this.this$0.params.y;
                        this.initialTouchX = motionEvent.getRawX();
                        this.initialTouchY = motionEvent.getRawY();
                        return true;
                    case 1:
                        int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                        int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                        if (rawX < 10 && rawY < 10 && this.this$0.isViewCollapsed()) {
                            this.collapsedView.setVisibility(8);
                            this.expandedView.setVisibility(0);
                        }
                        return true;
                    case 2:
                        this.this$0.params.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                        this.this$0.params.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                        this.this$0.mWindowManager.updateViewLayout(this.this$0.mFloatingView, this.this$0.params);
                        return true;
                    default:
                        return false;
                }
            }
        };
    }

    private void setCornerRadius(GradientDrawable gradientDrawable, float f) {
        gradientDrawable.setCornerRadius(f);
    }

    public void addButtonpmm(String str2, InterfaceBtn interfaceBtn) {
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(35));
        layoutParams.setMargins(2, 2, 2, 2);
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(2, 12);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setAllCaps(true);
        textView.setBackground(RIVERXE.Fuckass(getBaseContext()));
        textView.setTypeface((Typeface) null, 1);
        if (str2.contains(eu.chainfire.libsuperuser.BuildConfig.FLAVOR)) {
            String replace = str2.replace(eu.chainfire.libsuperuser.BuildConfig.FLAVOR, eu.chainfire.libsuperuser.BuildConfig.FLAVOR);
            textView.setText(new StringBuffer().append(replace).append(" OFF").toString());
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn, textView, replace) { // from class: pmm.by.riverxe.hacker.Loader.100000004
                private boolean isActive = true;
                private final Loader this$0;
                private final TextView val$button;
                private final String val$feature2;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                    this.val$button = textView;
                    this.val$feature2 = replace;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                    if (this.isActive) {
                        this.val$button.setText(new StringBuffer().append(this.val$feature2).append(" ON").toString());
                        this.isActive = false;
                        this.val$button.setBackground(RIVERXE.Fucking(this.this$0.getBaseContext()));
                    } else {
                        this.val$button.setText(new StringBuffer().append(this.val$feature2).append(" OFF").toString());
                        this.isActive = true;
                        this.val$button.setBackground(RIVERXE.Fuckass(this.this$0.getBaseContext()));
                    }
                }
            });
        } else {
            textView.setText(str2);
            textView.setBackground(RIVERXE.Fuckass(getBaseContext()));
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn) { // from class: pmm.by.riverxe.hacker.Loader.100000005
                private final Loader this$0;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                }
            });
        }
        this.patches.addView(textView);
    }

    public static Drawable bruno_Icon1(Context context, String str2) {
        byte[] decode = Base64.decode(str2, 0);
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
    }

    private GradientDrawable getMenuButtonBg() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(colourOne1()));
        gradientDrawable.setCornerRadius(dp(5));
        return gradientDrawable;
    }

    public static Drawable bruno_icon5(Context context, String str2) {
        byte[] decode = Base64.decode(str2, 0);
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
    }

    public WindowManager.LayoutParams setParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        layoutParams.flags = 8192;
        return layoutParams;
    }

    public static String VersionInject() {
        return Build.MODEL.startsWith("Root") ? "<font color='#00FF00'>Root" : "<font color='#00FF00'>Root";
    }

    private static String currArch() {
        String property = System.getProperty("os.arch");
        if (property != null) {
            if (!property.contains("armv8l") && !property.contains("aarch64")) {
                if (property.contains("i686")) {
                    return "x86";
                }
            } else {
                return "arm64-v8a";
            }
        }
        return "armeabi-v7a";
    }

    @SuppressLint("abi")
    private static String getArch(String str2) {
        if (str2.contains("lib/arm64")) {
            return "arm64";
        }
        if (str2.contains("lib/arm")) {
            return "armv7";
        }
        if (str2.contains("lib/x86")) {
            return "x86";
        }
        return eu.chainfire.libsuperuser.BuildConfig.FLAVOR;
    }

    private void CreateMenuList_PSTeam() {
        String[] MenuPro1 = MenuPro1();
        for (int i = 0; i < MenuPro1.length; i++) {
            int i2 = i;
            String str2 = MenuPro1[i];
            if (str2.contains("Toggle_")) {
                addSwitch_PSTeam(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBool(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000006
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
                    public void OnWrite(boolean z) {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_PSTeam(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000007
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_PSTeam(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000008
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_PSTeam(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000009
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_PSTeam(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000010
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_PSTeam(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000011
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("Category_")) {
                addCategory_PSTeam(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000012
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("PkPmm_")) {
                addButtonpmm(str2.replace("PkPmm_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000013
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    @TargetApi(21)
    public static void CustomToast_PSTeam(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_PSTeam(12, context), dp_PSTeam(12, context), dp_PSTeam(12, context), dp_PSTeam(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context), dp_PSTeam(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    private void FlutuanteService_PSTeam() {
        this.rootFrame = new FrameLayout(getBaseContext());
        this.mRootContainer = new RelativeLayout(getBaseContext());
        this.mCollapsed = new RelativeLayout(getBaseContext());
        this.mExpanded = new LinearLayout(getBaseContext());
        this.view1 = new LinearLayout(getBaseContext());
        ImageView imageView = new ImageView(getBaseContext());
        this.startimage = imageView;
        getAssets();
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.patches = new LinearLayout(getBaseContext());
        this.view2 = new LinearLayout(getBaseContext());
        this.mButtonPanel = new LinearLayout(getBaseContext());
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        relativeLayout.setVerticalGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        setCornerRadius(gradientDrawable, 3.0f);
        gradientDrawable.setColor(Color.parseColor(colourOne()));
        this.close = new Button(this);
        this.close.setLayoutParams(new LinearLayout.LayoutParams(-2, m6dp(33)));
        this.close.setTextSize(2, 10.0f);
        this.close.setTypeface((Typeface) null, 1);
        this.close.setBackgroundColor(Color.parseColor(colourOne()));
        this.close.setTextColor(-1);
        this.close.setBackground(gradientDrawable);
        this.close.setText("CLOSE");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, dp_PSTeam(33, this));
        layoutParams.addRule(11);
        logs = new Button(this);
        logs.setTextSize(2, 10.0f);
        logs.setTypeface((Typeface) null, 1);
        logs.setBackgroundColor(Color.parseColor(colourOne()));
        logs.setTextColor(-1);
        logs.setText("LOGS");
        logs.setLayoutParams(layoutParams);
        logs.setBackground(gradientDrawable);
        logs.setVisibility(8);
        Bypass = new Button(this);
        Bypass.setTextSize(2, 10.0f);
        Bypass.setTypeface((Typeface) null, 1);
        Bypass.setBackgroundColor(Color.parseColor(colourOne()));
        Bypass.setTextColor(-1);
        Bypass.setText("INJECT");
        Bypass.setBackground(gradientDrawable);
        Bypass.setLayoutParams(layoutParams);
        relativeLayout.addView(this.close);
        relativeLayout.addView(Bypass);
        relativeLayout.addView(logs);
        this.rootFrame.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mRootContainer.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.mCollapsed.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.mCollapsed.setVisibility(0);
        this.mExpanded = new LinearLayout(this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#B30E0E0E"));
        setCornerRadius(gradientDrawable2, 8.0f);
        this.mExpanded.setVisibility(8);
        this.mExpanded.setGravity(17);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setBackground(gradientDrawable2);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(m6dp(200), -2));
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.patches.setPadding(7, 2, 7, 2);
        this.patches.setOrientation(1);
        ScrollView scrollView = new ScrollView(getBaseContext());
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_PSTeam(152, this)));
        this.view1.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.view1.setBackgroundColor(0);
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.patches.setOrientation(1);
        this.view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.view2.setBackgroundColor(0);
        this.view2.setPadding(0, 0, 0, 10);
        this.mButtonPanel.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        linearLayout.setPadding(dp_PSTeam(5, this), dp_PSTeam(5, this), dp_PSTeam(5, this), dp_PSTeam(5, this));
        byte[] decode = Base64.decode(Icon(), 0);
        this.startimage = new ImageView(getBaseContext());
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, IconSize(), getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.requestLayout();
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.startimage2 = new ImageView(getBaseContext());
        this.startimage2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension2 = (int) TypedValue.applyDimension(1, IconSize3(), getResources().getDisplayMetrics());
        this.startimage2.getLayoutParams().height = applyDimension2;
        this.startimage2.getLayoutParams().width = applyDimension2;
        this.startimage2.requestLayout();
        this.startimage2.setScaleType(ImageView.ScaleType.FIT_XY);
        this.startimage2.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage2.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage2.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.mViewImage3 = new ImageView(this);
        this.mViewImage3.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.mViewImage3.getLayoutParams().height = dp_PSTeam(IconSize2(), this);
        this.mViewImage3.getLayoutParams().width = dp_PSTeam(IconSize2(), this);
        this.mViewImage3.requestLayout();
        this.mViewImage3.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode2 = Base64.decode(Icon2(), 0);
        this.mViewImage3.setImageAlpha(200);
        this.mViewImage3.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).leftMargin = convertDipToPixels(40);
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = m6dp(10);
        textView.setLayoutParams(layoutParams2);
        textView.setText(TitleMain());
        textView.setTextSize(13.5f);
        textView.setTextColor(Color.parseColor(colourOne()));
        TextView textView2 = new TextView(getBaseContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = m6dp(12);
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = m6dp(12);
        textView2.setLayoutParams(layoutParams3);
        textView2.setText(TitleOnn());
        textView2.setTypeface(Typeface.MONOSPACE, 1);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(Color.parseColor("#FFFFFF"));
        this.rootFrame.addView(this.mRootContainer);
        this.mRootContainer.addView(this.mCollapsed);
        this.mRootContainer.addView(this.mExpanded);
        this.mCollapsed.addView(this.startimage);
        this.mCollapsed.addView(this.mViewImage3);
        this.mExpanded.addView(linearLayout);
        linearLayout.addView(this.startimage2);
        linearLayout.addView(textView);
        this.mExpanded.addView(scrollView);
        scrollView.addView(this.patches);
        this.mExpanded.addView(textView2);
        this.mExpanded.addView(relativeLayout);
        this.mFloatingView = this.rootFrame;
        if (Build.VERSION.SDK_INT >= 26) {
            this.params = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        } else {
            this.params = new WindowManager.LayoutParams(-2, -2, 2002, 8, -3);
        }
        WindowManager.LayoutParams layoutParams4 = this.params;
        layoutParams4.gravity = 51;
        layoutParams4.x = 500;
        layoutParams4.y = 100;
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.mFloatingView, this.params);
        RelativeLayout relativeLayout2 = this.mCollapsed;
        LinearLayout linearLayout2 = this.mExpanded;
        this.mFloatingView.setOnTouchListener(onTouchListener());
        initMenuButton_PSTeam(relativeLayout2, linearLayout2);
    }

    public void Inject_PSTeam() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            Bypass.setText("Failed");
            Bypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, Integer.valueOf(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                Bypass.setText("Inject Failed");
                Bypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                logs.setVisibility(0);
                Bypass.setVisibility(8);
            }
        }
    }

    private void addCategory_PSTeam(String str2) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).append(str2).toString()).append("  ").toString()).append(RIVERXE()).toString()));
        textView.setGravity(17);
        textView.setTextSize(12);
        textView.setTypeface((Typeface) null, 0);
        textView.setTextColor(this.acecheatsStyle ? -65536 : Color.rgb(255, 255, 255));
        textView.setPadding(10, 0, 0, 0);
        linearLayout.addView(textView);
        this.patches.addView(linearLayout);
    }

    private void addSeekBar_PSTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000014
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBar2_PSTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000015
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarColor_PSTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000016
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("GREEN").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarFov_PSTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000017
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarSpot_PSTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000018
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSwitch_PSTeam(String str2, InterfaceBool interfaceBool) {
        Switch r6 = new Switch(this);
        r6.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append("<font color='WHITE'>").toString()).append(str2).toString()).append("</font>").toString()));
        r6.setTextColor(-1);
        r6.setTextSize(14);
        r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000019
            private final Loader this$0;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$sw = interfaceBool;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.val$sw.OnWrite(z);
                if (z) {
                }
            }
        });
        this.patches.addView(r6);
    }

    public static int dp_PSTeam(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 1.0f);
    }

    private void initMenuButton_PSTeam(View view, View view2) {
        LinearLayout linearLayout = this.mExpanded;
        Bypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000020
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.this$0.Inject_PSTeam();
            }
        });
        logs.setOnClickListener(new View.OnClickListener(this, linearLayout) { // from class: pmm.by.riverxe.hacker.Loader.100000021
            private final Loader this$0;
            private final ViewGroup val$vg;

            {
                this.this$0 = this;
                this.val$vg = linearLayout;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int childCount = this.val$vg.getChildCount();
                if (!this.this$0.isLogsOpen) {
                    for (int i = 1; i < childCount - 2; i++) {
                        this.val$vg.getChildAt(i).setVisibility(8);
                    }
                    this.this$0.logView = new TextView(view3.getContext());
                    this.this$0.logView.setTextColor(-1);
                    this.this$0.logView.setTextSize(8.0f);
                    this.this$0.logView.setPadding(40, 40, 40, 40);
                    ActivityManager activityManager = (ActivityManager) view3.getContext().getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    long j = memoryInfo.totalMem / 1048576;
                    long j2 = memoryInfo.availMem / 1048576;
                    float f = 0.0f;
                    try {
                        f = view3.getContext().registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("temperature", 0) / 10.0f;
                    } catch (Exception e) {
                    }
                    this.this$0.logView.setText(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("Device Info\n").append("Model:  ").toString()).append(Build.MODEL).toString()).append("\n").toString()).append("Brand:  ").toString()).append(Build.BRAND).toString()).append("\n").toString()).append("Android:  ").toString()).append(Build.VERSION.RELEASE).toString()).append("\n").toString()).append("SDK:  ").toString()).append(Build.VERSION.SDK_INT).toString()).append("\n").toString()).append("CPU:  ").toString()).append(Build.HARDWARE).toString()).append("\n\n").toString()).append("RAM\n").toString()).append("Total:  ").toString()).append(j).toString()).append(" MB\n").toString()).append("Used:  ").toString()).append(j - j2).toString()).append(" MB\n").toString()).append("Free:  ").toString()).append(j2).toString()).append(" MB\n\n").toString()).append("Temperature\n").toString()).append("🌡Temperature:  ").toString()).append(f).toString()).append("°C").toString());
                    this.val$vg.addView(this.this$0.logView, childCount - 2);
                } else {
                    if (this.this$0.logView != null) {
                        this.val$vg.removeView(this.this$0.logView);
                    }
                    for (int i2 = 1; i2 < this.val$vg.getChildCount() - 2; i2++) {
                        this.val$vg.getChildAt(i2).setVisibility(0);
                    }
                }
                this.this$0.isLogsOpen = !this.this$0.isLogsOpen;
            }
        });
        this.close.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000022
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                this.this$0.mCollapsed.setVisibility(0);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
    }

    public void onCreate_PSTeam() {
        System.loadLibrary("RIVERXE");
        FlutuanteService_PSTeam();
        this.mCollapsed.setVisibility(8);
        this.mExpanded.setVisibility(0);
        ThreadStatus();
        Running();
        CreateMenuList_PSTeam();
        this.mViewImage3.setOnClickListener(new AnonymousClass100000025(this));
        new Thread(new AnonymousClass100000028(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000025, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000025 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000025(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000025.100000023
                private final AnonymousClass100000025 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000025.100000024
                private final AnonymousClass100000025 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000028, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000028 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000028(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000028.100000026
                private final AnonymousClass100000028 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000028.100000027
                        private final AnonymousClass100000028 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_PSTeam();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void CreateMenuList_Sakura() {
        String[] MenuPro3 = MenuPro3();
        for (int i = 0; i < MenuPro3.length; i++) {
            int i2 = i;
            String str2 = MenuPro3[i];
            if (str2.contains("Toggle_")) {
                addSwitch_Sakura(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBool(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000029
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
                    public void OnWrite(boolean z) {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_Sakura(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000030
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_Sakura(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000031
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_Sakura(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000032
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_Sakura(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000033
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_Sakura(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000034
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("Category_")) {
                addCategory_Sakura(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000035
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("PkPmm_")) {
                addButtonpmm(str2.replace("PkPmm_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000036
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    @TargetApi(21)
    public static void CustomToast_Sakura(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_Sakura(12, context), dp_Sakura(12, context), dp_Sakura(12, context), dp_Sakura(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context), dp_Sakura(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    private void FlutuanteService_Sakura() {
        this.rootFrame = new FrameLayout(getBaseContext());
        this.mRootContainer = new RelativeLayout(getBaseContext());
        this.mCollapsed = new RelativeLayout(getBaseContext());
        this.mExpanded = new LinearLayout(getBaseContext());
        this.view1 = new LinearLayout(getBaseContext());
        ImageView imageView = new ImageView(getBaseContext());
        this.startimage = imageView;
        getAssets();
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.patches = new LinearLayout(getBaseContext());
        this.view2 = new LinearLayout(getBaseContext());
        this.mButtonPanel = new LinearLayout(getBaseContext());
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp_Sakura(38, this));
        layoutParams.setMargins(dp_Sakura(8, this), dp_Sakura(4, this), dp_Sakura(8, this), dp_Sakura(4, this));
        Bypass = new Button(this);
        Bypass.setLayoutParams(layoutParams);
        Bypass.setText("INJECT");
        Bypass.setAllCaps(false);
        Bypass.setTextColor(-1);
        Bypass.setTextSize(12.0f);
        Bypass.setTypeface((Typeface) null, 1);
        Bypass.setBackground(getMenuButtonBg());
        this.close = new Button(this);
        this.close.setLayoutParams(layoutParams);
        this.close.setText("CLOSE");
        this.close.setAllCaps(false);
        this.close.setTextColor(-1);
        this.close.setTextSize(12.0f);
        this.close.setTypeface((Typeface) null, 1);
        this.close.setBackground(getMenuButtonBg());
        this.close.setVisibility(8);
        logs = new Button(this);
        logs.setLayoutParams(layoutParams);
        logs.setText("LOGS");
        logs.setAllCaps(false);
        logs.setTextColor(-1);
        logs.setTextSize(12.0f);
        logs.setTypeface((Typeface) null, 1);
        logs.setBackground(getMenuButtonBg());
        logs.setVisibility(8);
        linearLayout.addView(Bypass);
        linearLayout.addView(this.close);
        this.rootFrame.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mRootContainer.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.mCollapsed.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.mCollapsed.setVisibility(0);
        this.mExpanded = new LinearLayout(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#B30E0E0E"));
        setCornerRadius(gradientDrawable, 7.0f);
        this.mExpanded.setVisibility(8);
        this.mExpanded.setGravity(17);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setBackground(gradientDrawable);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(m6dp(230), -2));
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.patches.setPadding(7, 2, 7, 2);
        this.patches.setOrientation(1);
        ScrollView scrollView = new ScrollView(getBaseContext());
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_Sakura(200, this)));
        this.view1.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.view1.setBackgroundColor(0);
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.patches.setOrientation(1);
        this.view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.view2.setBackgroundColor(0);
        this.view2.setPadding(0, 0, 0, 10);
        this.mButtonPanel.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setPadding(dp_Sakura(5, this), dp_Sakura(5, this), dp_Sakura(5, this), dp_Sakura(5, this));
        byte[] decode = Base64.decode(Icon1(), 0);
        this.startimage = new ImageView(getBaseContext());
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, IconSize1(), getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.requestLayout();
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.startimage2 = new ImageView(getBaseContext());
        this.startimage2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension2 = (int) TypedValue.applyDimension(1, IconSize3(), getResources().getDisplayMetrics());
        this.startimage2.getLayoutParams().height = applyDimension2;
        this.startimage2.getLayoutParams().width = applyDimension2;
        this.startimage2.requestLayout();
        this.startimage2.setScaleType(ImageView.ScaleType.FIT_XY);
        this.startimage2.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage2.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage2.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.mViewImage3 = new ImageView(this);
        this.mViewImage3.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.mViewImage3.getLayoutParams().height = dp_Sakura(IconSize2(), this);
        this.mViewImage3.getLayoutParams().width = dp_Sakura(IconSize2(), this);
        this.mViewImage3.requestLayout();
        this.mViewImage3.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode2 = Base64.decode(Icon2(), 0);
        this.mViewImage3.setImageAlpha(200);
        this.mViewImage3.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).leftMargin = convertDipToPixels(40);
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = m6dp(10);
        textView.setLayoutParams(layoutParams2);
        textView.setVisibility(8);
        textView.setTextSize(13.5f);
        textView.setTextColor(Color.parseColor(colourOne1()));
        TextView textView2 = new TextView(getBaseContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = m6dp(4);
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = m6dp(4);
        textView2.setLayoutParams(layoutParams3);
        textView2.setText(TitleOnn1());
        textView2.setTypeface(Typeface.MONOSPACE, 1);
        textView2.setTextSize(7.0f);
        textView2.setTextColor(Color.parseColor("#FFFFFF"));
        this.rootFrame.addView(this.mRootContainer);
        this.mRootContainer.addView(this.mCollapsed);
        this.mRootContainer.addView(this.mExpanded);
        this.mCollapsed.addView(this.startimage);
        this.mCollapsed.addView(this.mViewImage3);
        this.mExpanded.addView(linearLayout2);
        linearLayout2.addView(this.startimage2);
        linearLayout2.addView(textView);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        scrollView.addView(this.patches);
        this.patches.setVisibility(8);
        frameLayout.addView(scrollView);
        this.loadingOverlay = new FrameLayout(this);
        this.loadingOverlay.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setGravity(17);
        linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = new ImageView(this);
        imageView2.setLayoutParams(new LinearLayout.LayoutParams(dp_Sakura(45, this), dp_Sakura(45, this)));
        byte[] decode3 = Base64.decode(Icon3(), 0);
        imageView2.setImageBitmap(BitmapFactory.decodeByteArray(decode3, 0, decode3.length));
        linearLayout3.addView(imageView2);
        this.loadingOverlay.addView(linearLayout3);
        frameLayout.addView(this.loadingOverlay);
        this.mExpanded.addView(frameLayout);
        this.mExpanded.addView(textView2);
        this.mExpanded.addView(linearLayout);
        this.mFloatingView = this.rootFrame;
        if (Build.VERSION.SDK_INT >= 26) {
            this.params = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        } else {
            this.params = new WindowManager.LayoutParams(-2, -2, 2002, 8, -3);
        }
        WindowManager.LayoutParams layoutParams4 = this.params;
        layoutParams4.gravity = 51;
        layoutParams4.x = 500;
        layoutParams4.y = 100;
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.mFloatingView, this.params);
        RelativeLayout relativeLayout = this.mCollapsed;
        LinearLayout linearLayout4 = this.mExpanded;
        this.mFloatingView.setOnTouchListener(onTouchListener());
        initMenuButton_Sakura(relativeLayout, linearLayout4);
    }

    public void Inject_Sakura() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            Bypass.setText("Failed");
            Bypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, Integer.valueOf(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                Bypass.setText("Inject Failed");
                Bypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                this.patches.setVisibility(0);
                this.loadingOverlay.setVisibility(8);
                Bypass.setVisibility(8);
                this.close.setVisibility(0);
            }
        }
    }

    private void addCategory_Sakura(String str2) {
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp_Sakura(25, this));
        layoutParams.setMargins(dp_Sakura(5, this), dp_Sakura(8, this), dp_Sakura(5, this), dp_Sakura(6, this));
        textView.setLayoutParams(layoutParams);
        textView.setText(str2);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTypeface((Typeface) null, 1);
        textView.setTextSize(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(colourOne1()));
        gradientDrawable.setCornerRadius(dp_Sakura(4, this));
        textView.setBackground(gradientDrawable);
        this.patches.addView(textView);
    }

    private void addSeekBar_Sakura(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000037
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBar2_Sakura(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000038
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarColor_Sakura(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000039
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("GREEN").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarFov_Sakura(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000040
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarSpot_Sakura(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(15, 5, 15, 5);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor(colourTwo1())));
        if (Build.VERSION.SDK_INT >= 21) {
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000041
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSwitch_Sakura(String str2, InterfaceBool interfaceBool) {
        Switch r10 = new Switch(this);
        r10.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<font face=><b><font color='WHITE'>").append(str2).toString()).append("</font>").toString()));
        r10.setTextColor(-1);
        r10.setTextSize(12);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(100);
        gradientDrawable.setColor(Color.parseColor("#DDFFFFFF"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(100);
        gradientDrawable2.setColor(Color.parseColor(colourOne1()));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setSize(dp_Sakura(12, this), dp_Sakura(12, this));
        if (Build.VERSION.SDK_INT >= 16) {
            r10.setTrackDrawable(stateListDrawable);
            r10.setThumbDrawable(gradientDrawable3);
        }
        r10.setPadding(10, 5, 10, 5);
        r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000042
            private final Loader this$0;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$sw = interfaceBool;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.val$sw.OnWrite(z);
            }
        });
        this.patches.addView(r10);
    }

    public static int dp_Sakura(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 1.0f);
    }

    private void initMenuButton_Sakura(View view, View view2) {
        Bypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000043
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.this$0.Inject_Sakura();
            }
        });
        logs.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000044
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                Toast.makeText(Loader.logs.getContext(), "System Logs Removed", 1).show();
            }
        });
        this.close.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000045
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                this.this$0.mCollapsed.setVisibility(0);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
    }

    public void onCreate_Sakura() {
        System.loadLibrary("RIVERXE");
        FlutuanteService_Sakura();
        this.mCollapsed.setVisibility(8);
        this.mExpanded.setVisibility(0);
        ThreadStatus();
        Running();
        CreateMenuList_Sakura();
        this.mViewImage3.setOnClickListener(new AnonymousClass100000048(this));
        new Thread(new AnonymousClass100000051(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000048, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000048 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000048(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000048.100000046
                private final AnonymousClass100000048 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000048.100000047
                private final AnonymousClass100000048 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000051, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000051 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000051(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000051.100000049
                private final AnonymousClass100000051 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000051.100000050
                        private final AnonymousClass100000051 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_Sakura();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void CreateMenuList_FFH4X() {
        String[] MenuPro3 = MenuPro3();
        for (int i = 0; i < MenuPro3.length; i++) {
            int i2 = i;
            String str2 = MenuPro3[i];
            if (str2.contains("Toggle_")) {
                addSwitch_FFH4X(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBool(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000052
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
                    public void OnWrite(boolean z) {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_FFH4X(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000053
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_FFH4X(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000054
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_FFH4X(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000055
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_FFH4X(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000056
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_FFH4X(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000057
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("Category_")) {
                addCategory_FFH4X(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000058
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    @TargetApi(21)
    public static void CustomToast_FFH4X(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_FFH4X(12, context), dp_FFH4X(12, context), dp_FFH4X(12, context), dp_FFH4X(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context), dp_FFH4X(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    private void FlutuanteService_FFH4X() {
        this.frameLayout = new FrameLayout(this);
        this.frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.mCollapsed = new RelativeLayout(getBaseContext());
        this.mExpanded = new LinearLayout(getBaseContext());
        this.collapse_view = new RelativeLayout(this);
        this.collapse_view.setLayoutParams(layoutParams);
        this.collapse_view.setAlpha(0.8f);
        this.startimage = new ImageView(getBaseContext());
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, IconSize4(), getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.requestLayout();
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(Icon5(), 0);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.mViewImage3 = new ImageView(this);
        this.mViewImage3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.mViewImage3.getLayoutParams().height = dp_FFH4X(IconSize2(), this);
        this.mViewImage3.getLayoutParams().width = dp_FFH4X(IconSize2(), this);
        this.mViewImage3.requestLayout();
        this.mViewImage3.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode2 = Base64.decode(Icon2(), 0);
        this.mViewImage3.setImageAlpha(1000);
        this.mViewImage3.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).leftMargin = convertDipToPixels(46);
        this.ffid = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.ffid.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        float f = getBaseContext().getResources().getDisplayMetrics().density;
        ((ViewGroup.LayoutParams) layoutParams2).width = (int) ((70.0f * f) + 0.5f);
        ((ViewGroup.LayoutParams) layoutParams2).height = (int) ((65.0f * f) + 0.5f);
        layoutParams2.addRule(21, -1);
        layoutParams2.setMarginEnd((int) ((100.0f * f) + 0.5f));
        this.ffid.getLayoutParams().height = dp_FFH4X(30, this);
        this.ffid.getLayoutParams().width = dp_FFH4X(60, this);
        this.ffid.requestLayout();
        this.ffid.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode3 = Base64.decode(Icon6(), 4);
        this.ffid.setImageBitmap(BitmapFactory.decodeByteArray(decode3, 0, decode3.length));
        ((ViewGroup.MarginLayoutParams) this.ffid.getLayoutParams()).leftMargin = convertDipToPixels(2);
        this.ffid.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000059
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.collapse_view.setVisibility(0);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
        this.mExpanded = new LinearLayout(this);
        this.mExpanded.setVisibility(8);
        this.mExpanded.setBackgroundColor(Color.parseColor("#696969"));
        this.mExpanded.setOrientation(1);
        this.mExpanded.setPadding(5, 0, 5, 0);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(m6dp(280), -2));
        this.mExpanded.getBackground().setAlpha(250);
        this.scrollView = new ScrollView(this);
        this.scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_FFH4X(280, this)));
        this.patches = new LinearLayout(this);
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.patches.setOrientation(1);
        this.patches.setVisibility(0);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(Title1()));
        textView.setTextColor(-256);
        textView.setTextSize(dipToPixels());
        textView.setLayoutParams(setParams());
        TextView textView2 = new TextView(this);
        textView2.setText(Html.fromHtml(Title2()));
        textView2.setTextColor(-256);
        textView2.setTextSize(dipToPixels());
        textView2.setLayoutParams(setParams());
        TextView textView3 = new TextView(this);
        textView3.setText(Html.fromHtml(Title3()));
        textView3.setTextColor(-256);
        textView3.setTextSize(dipToPixels());
        textView3.setLayoutParams(setParams());
        TextView textView4 = new TextView(this);
        textView4.setText(Html.fromHtml(Title4()));
        textView4.setTextColor(-256);
        textView4.setTextSize(dipToPixels());
        textView4.setLayoutParams(setParams());
        TextView textView5 = new TextView(this);
        textView5.setText(Html.fromHtml(Title5()));
        textView5.setTextColor(-256);
        textView5.setTextSize(dipToPixels());
        textView5.setLayoutParams(setParams());
        this.StatusText = new TextView(this);
        this.Status = this.StatusText;
        this.StatusText.setGravity(3);
        this.StatusText.setTextColor(-256);
        this.StatusText.setTextSize(dipToPixels());
        this.StatusText.setLayoutParams(setParams());
        this.StatusOk = true;
        TextView textView6 = new TextView(this);
        textView6.setGravity(3);
        textView6.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Abi : </b><font color='#00FF00'>").append(getArch(getApplicationInfo().nativeLibraryDir)).toString()).append("</font>").toString()));
        textView6.setTextColor(-256);
        textView6.setTextSize(dipToPixels());
        textView6.setLayoutParams(setParams());
        TextView textView7 = new TextView(this);
        textView7.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Model :</b><font color='#00FF00'> ").append(Build.MODEL).toString()).append("</font>").toString()));
        textView7.setTextColor(-256);
        textView7.setTextSize(dipToPixels());
        textView7.setLayoutParams(setParams());
        TextView textView8 = new TextView(this);
        textView8.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Start :</b> ").append(VersionInject()).toString()).append("</font>").toString()));
        textView8.setTextColor(-256);
        textView8.setTextSize(dipToPixels());
        textView8.setLayoutParams(setParams());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp_FFH4X(38, this));
        layoutParams3.setMargins(dp_FFH4X(5, this), dp_FFH4X(5, this), dp_FFH4X(5, this), 0);
        Bypass = new Button(this);
        Bypass.setLayoutParams(layoutParams3);
        Bypass.setTextSize(dipToPixels());
        Bypass.setTypeface((Typeface) null, 1);
        Bypass.setTextColor(-1);
        Bypass.setText("INJECT");
        Bypass.setAllCaps(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-3355444);
        gradientDrawable.setCornerRadius(5);
        Bypass.setBackground(gradientDrawable);
        Bypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000060
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.this$0.Inject_FFH4X();
            }
        });
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        relativeLayout2.setPadding(10, 10, 10, 10);
        relativeLayout2.setVerticalGravity(16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11);
        username = new TextView(this);
        username.setText(Title6());
        username.setGravity(17);
        username.setTextColor(-16777216);
        username.setTextSize(dipToPixels());
        username.setPadding(0, 0, 0, 9);
        username.setLayoutParams(layoutParams4);
        this.frameLayout.addView(relativeLayout);
        relativeLayout.addView(this.collapse_view);
        this.collapse_view.addView(this.startimage);
        this.collapse_view.addView(this.mViewImage3);
        relativeLayout.addView(this.mExpanded);
        this.patches.addView(textView);
        this.patches.addView(textView2);
        this.patches.addView(textView3);
        this.patches.addView(textView4);
        this.patches.addView(textView5);
        this.patches.addView(this.StatusText);
        this.patches.addView(textView6);
        this.patches.addView(textView7);
        this.patches.addView(textView8);
        this.patches.addView(Bypass);
        this.mExpanded.addView(this.scrollView);
        this.scrollView.addView(this.patches);
        relativeLayout2.addView(this.ffid);
        relativeLayout2.addView(username);
        this.mExpanded.addView(relativeLayout2);
        this.menuparams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT > 25 ? 2038 : 2002, 8200, -3);
        WindowManager.LayoutParams layoutParams5 = this.menuparams;
        layoutParams5.gravity = 51;
        layoutParams5.x = 500;
        layoutParams5.y = 100;
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.frameLayout, this.menuparams);
        this.menuparams.flags &= -8193;
        this.mWindowManager.updateViewLayout(this.frameLayout, this.menuparams);
        this.frameLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000061
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.initialX = this.this$0.menuparams.x;
                    this.initialY = this.this$0.menuparams.y;
                    this.initialTouchX = motionEvent.getRawX();
                    this.initialTouchY = motionEvent.getRawY();
                    this.this$0.collapse_view.setAlpha(0.8f);
                    return true;
                }
                if (action == 1) {
                    int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                    int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                    this.this$0.collapse_view.setAlpha(0.8f);
                    if (rawX < 10 && rawY < 10 && this.this$0.isViewCollapsed()) {
                        this.this$0.collapse_view.setVisibility(8);
                        this.this$0.mExpanded.setVisibility(0);
                    }
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                this.this$0.menuparams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                this.this$0.menuparams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
                return true;
            }
        });
    }

    public void Inject_FFH4X() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            Bypass.setText("Failed");
            Bypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, Integer.valueOf(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                Bypass.setText("Inject Failed");
                Bypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                this.patches.setVisibility(0);
                Bypass.setVisibility(8);
            }
        }
    }

    private void addCategory_FFH4X(String str2) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("---------").append(str2).toString()).append(" ---------").toString()));
        textView.setGravity(3);
        textView.setTextSize(12);
        textView.setTypeface((Typeface) null, 0);
        textView.setTextColor(-65536);
        textView.setPadding(10, 0, 0, 0);
        TextView textView2 = new TextView(this);
        textView2.setText("-----> RIVERMOD <-----");
        textView2.setGravity(3);
        textView2.setTextSize(12);
        textView2.setTypeface((Typeface) null, 0);
        textView2.setTextColor(-65536);
        textView2.setPadding(15, 0, 0, 0);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        this.patches.addView(linearLayout);
    }

    private void addSeekBar_FFH4X(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(this.acecheatsStyle ? -65536 : Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(14);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000062
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBar2_FFH4X(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(this.acecheatsStyle ? -65536 : Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(14);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000063
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarColor_FFH4X(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(14);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            ColorStateList valueOf = ColorStateList.valueOf(Color.parseColor("#8D000000"));
            seekBar.setProgressTintList(valueOf);
            seekBar.setThumbTintList(valueOf);
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000064
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("GREEN").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarFov_FFH4X(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(this.acecheatsStyle ? -65536 : Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(14);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000065
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSeekBarSpot_FFH4X(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(this.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(this.acecheatsStyle ? -65536 : Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(14);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000066
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(this.this$0.acecheatsStyle ? "#FF0000" : "WHITE").toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        this.patches.addView(seekBar);
    }

    private void addSwitch_FFH4X(String str2, InterfaceBool interfaceBool) {
        int[] iArr;
        Switch r12 = new Switch(this);
        r12.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b><font color='").append(this.acecheatsStyle ? "#FF0000" : "#FFFFFF").toString()).append("'>").toString()).append(str2).toString()).append("</font></b></font>").toString()));
        r12.setTextColor(this.acecheatsStyle ? -65536 : -1);
        r12.setTextSize(14);
        r12.setTextAlignment(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp_FFH4X(20, this));
        layoutParams.setMargins(0, dp_FFH4X(2, this), 0, dp_FFH4X(2, this));
        r12.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp_FFH4X(12, this));
        gradientDrawable.setColor(Color.parseColor("#40000000"));
        gradientDrawable.setSize(dp_FFH4X(20, this), dp_FFH4X(14, this));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable2.setCornerRadius(dp_FFH4X(12, this));
        if (this.acecheatsStyle) {
            iArr = new int[]{-16711681, -16711681, -16711681};
        } else {
            iArr = r13;
            int[] iArr2 = {Color.parseColor("#8008BBFF"), Color.parseColor("#8008BBFF"), Color.parseColor("#8008BBFF")};
        }
        gradientDrawable2.setColors(iArr);
        gradientDrawable2.setSize(dp_FFH4X(20, this), dp_FFH4X(14, this));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setSize(dp_FFH4X(15, this), dp_FFH4X(15, this));
        r12.setSwitchMinWidth(dp_FFH4X(32, this));
        r12.setThumbTextPadding(0);
        r12.setSwitchPadding(dp_FFH4X(4, this));
        r12.setPadding(0, 0, 0, 0);
        if (Build.VERSION.SDK_INT >= 16) {
            r12.setTrackDrawable(stateListDrawable);
            r12.setThumbDrawable(gradientDrawable3);
        }
        r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000067
            private final Loader this$0;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$sw = interfaceBool;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.val$sw.OnWrite(z);
            }
        });
        this.patches.addView(r12);
    }

    public static int dp_FFH4X(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void onCreate_FFH4X() {
        this.overlayView = new ESPView(this);
        System.loadLibrary("RIVERXE");
        FlutuanteService_FFH4X();
        this.mCollapsed.setVisibility(8);
        this.mExpanded.setVisibility(0);
        ThreadStatus();
        Running();
        CreateMenuList_FFH4X();
        this.mViewImage3.setOnClickListener(new AnonymousClass100000070(this));
        new Thread(new AnonymousClass100000073(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000070, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000070 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000070(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000070.100000068
                private final AnonymousClass100000070 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000070.100000069
                private final AnonymousClass100000070 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000073, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000073 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000073(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000073.100000071
                private final AnonymousClass100000073 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000073.100000072
                        private final AnonymousClass100000073 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_FFH4X();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void CreateMenuList_acecheats() {
        String[] MenuPro4 = MenuPro4();
        for (int i = 0; i < MenuPro4.length; i++) {
            int i2 = i;
            String str2 = MenuPro4[i];
            if (str2.contains("Toggle_")) {
                addSwitch_acecheats(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBool(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000074
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
                    public void OnWrite(boolean z) {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_acecheats(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000075
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_acecheats(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000076
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_acecheats(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000077
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_acecheats(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000078
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_acecheats(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000079
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("Category_")) {
                addCategory_acecheats(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton_acecheats(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000080
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    private void addButton_acecheats(String str2, InterfaceBtn interfaceBtn) {
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp_acecheats(35, this));
        layoutParams.setMargins(dp_acecheats(5, this), dp_acecheats(2, this), dp_acecheats(5, this), dp_acecheats(2, this));
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(dipToPixels());
        textView.setTextColor(-65536);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#555555"));
        gradientDrawable.setCornerRadius(4);
        if (Build.VERSION.SDK_INT >= 21) {
            textView.setElevation(90.0f);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable, (Drawable) null);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        textView.setBackground(rippleDrawable);
        if (str2.contains(eu.chainfire.libsuperuser.BuildConfig.FLAVOR)) {
            String replace = str2.replace(eu.chainfire.libsuperuser.BuildConfig.FLAVOR, eu.chainfire.libsuperuser.BuildConfig.FLAVOR);
            textView.setText(new StringBuffer().append(replace).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn, textView, replace) { // from class: pmm.by.riverxe.hacker.Loader.100000081
                private boolean isActive = true;
                private final Loader this$0;
                private final TextView val$button;
                private final String val$feature2;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                    this.val$button = textView;
                    this.val$feature2 = replace;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                    if (this.isActive) {
                        this.val$button.setText(new StringBuffer().append(this.val$feature2).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
                        this.isActive = false;
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(Color.parseColor("#555555"));
                        gradientDrawable2.setCornerRadius(4);
                        RippleDrawable rippleDrawable2 = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable2, (Drawable) null);
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.val$button.setElevation(90.0f);
                        }
                        this.val$button.setBackground(rippleDrawable2);
                        return;
                    }
                    this.val$button.setText(new StringBuffer().append(this.val$feature2).append(eu.chainfire.libsuperuser.BuildConfig.FLAVOR).toString());
                    this.isActive = true;
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor("#555555"));
                    gradientDrawable3.setCornerRadius(4);
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.val$button.setElevation(90.0f);
                    }
                    RippleDrawable rippleDrawable3 = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#696969")}), gradientDrawable3, (Drawable) null);
                    gradientDrawable3.setOrientation(GradientDrawable.Orientation.TL_BR);
                    this.val$button.setBackground(rippleDrawable3);
                }
            });
        } else {
            textView.setText(str2);
            textView.setBackground(gradientDrawable);
            textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn) { // from class: pmm.by.riverxe.hacker.Loader.100000082
                private final Loader this$0;
                private final InterfaceBtn val$interfaceBtn;

                {
                    this.this$0 = this;
                    this.val$interfaceBtn = interfaceBtn;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.val$interfaceBtn.OnWrite();
                }
            });
        }
        this.acecheatsPatches.addView(textView);
    }

    private void addCategory_acecheats(String str2) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("---------").append(str2).toString()).append(" ---------").toString()));
        textView.setGravity(3);
        textView.setTextSize(14);
        textView.setTypeface((Typeface) null, 0);
        textView.setTextColor(-65536);
        textView.setPadding(10, 0, 0, 0);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(linearLayout);
    }

    private void addSeekBar_acecheats(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(16);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(-16711936));
            seekBar.setThumbTintList(ColorStateList.valueOf(-16711936));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000083
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.acecheatsPatches.addView(linearLayout);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(seekBar);
    }

    private void addSeekBar2_acecheats(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FFFFFF").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(16);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(-16711936));
            seekBar.setThumbTintList(ColorStateList.valueOf(-16711936));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000084
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.acecheatsPatches.addView(linearLayout);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(seekBar);
    }

    private void addSeekBarColor_acecheats(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(11);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            ColorStateList valueOf = ColorStateList.valueOf(Color.parseColor("#FFFFFF"));
            seekBar.setProgressTintList(valueOf);
            seekBar.setThumbTintList(valueOf);
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000085
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.acecheatsPatches.addView(linearLayout);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(seekBar);
    }

    private void addSeekBarFov_acecheats(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FFFFFF").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(16);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(-16711936));
            seekBar.setThumbTintList(ColorStateList.valueOf(-16711936));
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000086
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.acecheatsPatches.addView(linearLayout);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(seekBar);
    }

    private void addSeekBarSpot_acecheats(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FFFFFF").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(16);
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(-16711936));
            seekBar.setThumbTintList(ColorStateList.valueOf(-16711936));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000087
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='WHITE'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append(-1).toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.acecheatsPatches.addView(linearLayout);
        linearLayout.addView(textView);
        this.acecheatsPatches.addView(seekBar);
    }

    private void addSwitch_acecheats(String str2, InterfaceBool interfaceBool) {
        Switch r13 = new Switch(this);
        r13.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b><font color='").append(-1).toString()).append("'>").toString()).append(str2).toString()).append("</font></b></font>").toString()));
        r13.setTextColor(-1);
        r13.setTextSize(16);
        r13.setTextAlignment(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp_acecheats(25, this));
        layoutParams.setMargins(0, dp_acecheats(2, this), 0, dp_acecheats(2, this));
        r13.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp_acecheats(12, this));
        gradientDrawable.setColor(Color.parseColor("#FF808080"));
        gradientDrawable.setSize(dp_acecheats(48, this), dp_acecheats(14, this));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable2.setCornerRadius(dp_acecheats(12, this));
        gradientDrawable2.setColor(Color.parseColor("#FF808080"));
        gradientDrawable2.setSize(dp_acecheats(48, this), dp_acecheats(14, this));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setSize(dp_acecheats(20, this), dp_acecheats(20, this));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(-16711936);
        gradientDrawable4.setSize(dp_acecheats(20, this), dp_acecheats(20, this));
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{android.R.attr.state_checked}, gradientDrawable4);
        stateListDrawable2.addState(new int[0], gradientDrawable3);
        if (Build.VERSION.SDK_INT >= 16) {
            r13.setTrackDrawable(stateListDrawable);
            r13.setThumbDrawable(stateListDrawable2);
        }
        r13.setSwitchMinWidth(dp_acecheats(37, this));
        r13.setThumbTextPadding(0);
        r13.setSwitchPadding(dp_acecheats(4, this));
        r13.setPadding(0, 0, 0, 0);
        r13.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000088
            private final Loader this$0;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$sw = interfaceBool;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.val$sw.OnWrite(z);
            }
        });
        this.acecheatsPatches.addView(r13);
    }

    public static int dp_acecheats(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void Inject_acecheats() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            this.acecheatsBypass.setText("FAILED");
            this.acecheatsBypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, new Integer(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                this.acecheatsBypass.setText("INJECT FAILED");
                this.acecheatsBypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                this.acecheatsBypass.setText("CLOSE");
                this.acecheatsBypass.setTextColor(-1);
            }
        }
    }

    public static void CustomToast_acecheats(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_acecheats(12, context), dp_acecheats(12, context), dp_acecheats(12, context), dp_acecheats(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context), dp_acecheats(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    private void FlutuanteService_acecheats() {
        this.acecheatsFrameLayout = new FrameLayout(this);
        this.acecheatsFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.acecheatsCollapseView = new RelativeLayout(this);
        this.acecheatsCollapseView.setLayoutParams(layoutParams);
        this.acecheatsCollapseView.setAlpha(0.8f);
        this.acecheatsExpanded = new LinearLayout(this);
        this.acecheatsExpanded.setVisibility(8);
        this.acecheatsExpanded.setOrientation(1);
        this.acecheatsExpanded.setPadding(dp_acecheats(5, this), 20, dp_acecheats(5, this), 40);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.argb(140, 0, 0, 0));
        gradientDrawable.setCornerRadius(dp_acecheats(8, this));
        this.acecheatsExpanded.setBackground(gradientDrawable);
        this.acecheatsExpanded.setLayoutParams(new LinearLayout.LayoutParams(m6dp(230), -2));
        this.acecheatsStartImage = new ImageView(this);
        this.acecheatsStartImage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int dp_acecheats = dp_acecheats(60, this);
        int dp_acecheats2 = dp_acecheats(40, this);
        this.acecheatsStartImage.getLayoutParams().width = dp_acecheats;
        this.acecheatsStartImage.getLayoutParams().height = dp_acecheats2;
        this.acecheatsStartImage.requestLayout();
        this.acecheatsStartImage.setScaleType(ImageView.ScaleType.FIT_XY);
        try {
            byte[] decode = Base64.decode(Icon7(), 0);
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            if (decodeByteArray != null) {
                this.acecheatsStartImage.setImageBitmap(decodeByteArray);
            }
        } catch (Throwable th) {
        }
        this.acecheatsStartImage.setImageAlpha(255);
        ((ViewGroup.MarginLayoutParams) this.acecheatsStartImage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.acecheatsIcon = new ImageView(this);
        this.acecheatsIcon.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.acecheatsIcon.getLayoutParams().height = dp_acecheats(20, this);
        this.acecheatsIcon.getLayoutParams().width = dp_acecheats(20, this);
        this.acecheatsIcon.requestLayout();
        this.acecheatsIcon.setScaleType(ImageView.ScaleType.FIT_XY);
        try {
            byte[] decode2 = Base64.decode(Icon2(), 0);
            this.acecheatsIcon.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        } catch (Throwable th2) {
        }
        this.acecheatsIcon.setImageAlpha(255);
        ((ViewGroup.MarginLayoutParams) this.acecheatsIcon.getLayoutParams()).leftMargin = convertDipToPixels(50);
        ((ViewGroup.MarginLayoutParams) this.acecheatsIcon.getLayoutParams()).topMargin = convertDipToPixels(0);
        TextView textView = new TextView(this);
        textView.setText(TitleacecheatsName());
        textView.setTextColor(-1);
        textView.setTextSize(22);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setPadding(0, -10, 0, 0);
        this.acecheatsExpanded.addView(textView, new LinearLayout.LayoutParams(-1, dp_acecheats(40, this)));
        this.acecheatsScrollView = new ScrollView(this);
        this.acecheatsScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_acecheats(230, this)));
        this.acecheatsScrollView.setVerticalScrollBarEnabled(false);
        this.acecheatsPatches = new LinearLayout(this);
        this.acecheatsPatches.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.acecheatsPatches.setOrientation(1);
        this.acecheatsScrollView.addView(this.acecheatsPatches);
        this.acecheatsExpanded.addView(this.acecheatsScrollView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        this.acecheatsBypass = new TextView(this);
        this.acecheatsBypass.setLayoutParams(layoutParams2);
        this.acecheatsBypass.setTextSize(12);
        this.acecheatsBypass.setTextColor(-1);
        this.acecheatsBypass.setText("INJECT");
        this.acecheatsBypass.setGravity(17);
        this.acecheatsBypass.setClickable(true);
        this.acecheatsBypass.setFocusable(true);
        this.acecheatsBypass.setPadding(dp_acecheats(5, this), dp_acecheats(10, this), dp_acecheats(5, this), dp_acecheats(0, this));
        this.acecheatsBypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000089
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String charSequence = this.this$0.acecheatsBypass.getText().toString();
                if (charSequence.equals("INJECT") || charSequence.equals("INJECT FAILED")) {
                    this.this$0.Inject_acecheats();
                } else if (charSequence.equals("CLOSE")) {
                    this.this$0.acecheatsCollapseView.setVisibility(0);
                    this.this$0.acecheatsExpanded.setVisibility(8);
                }
            }
        });
        this.acecheatsExpanded.addView(this.acecheatsBypass, layoutParams2);
        this.acecheatsFrameLayout.addView(relativeLayout);
        relativeLayout.addView(this.acecheatsCollapseView);
        this.acecheatsCollapseView.addView(this.acecheatsStartImage);
        this.acecheatsCollapseView.addView(this.acecheatsIcon);
        relativeLayout.addView(this.acecheatsExpanded);
        this.acecheatsMenuParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT > 25 ? 2038 : 2002, 8200, -3);
        this.acecheatsMenuParams.gravity = 51;
        this.acecheatsMenuParams.x = 500;
        this.acecheatsMenuParams.y = 100;
        this.acecheatsWindowManager = (WindowManager) getSystemService("window");
        this.acecheatsWindowManager.addView(this.acecheatsFrameLayout, this.acecheatsMenuParams);
        this.acecheatsMenuParams.flags &= -8193;
        this.acecheatsWindowManager.updateViewLayout(this.acecheatsFrameLayout, this.acecheatsMenuParams);
        this.acecheatsFrameLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000090
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.initialX = this.this$0.acecheatsMenuParams.x;
                    this.initialY = this.this$0.acecheatsMenuParams.y;
                    this.initialTouchX = motionEvent.getRawX();
                    this.initialTouchY = motionEvent.getRawY();
                    return true;
                }
                if (action == 1) {
                    int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                    int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                    if (rawX < 10 && rawY < 10 && this.this$0.acecheatsCollapseView.getVisibility() == 0) {
                        this.this$0.acecheatsCollapseView.setVisibility(8);
                        this.this$0.acecheatsExpanded.setVisibility(0);
                    }
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                this.this$0.acecheatsMenuParams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                this.this$0.acecheatsMenuParams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                this.this$0.acecheatsWindowManager.updateViewLayout(this.this$0.acecheatsFrameLayout, this.this$0.acecheatsMenuParams);
                return true;
            }
        });
    }

    private void onCreate_acecheats() {
        this.overlayView = new ESPView(this);
        System.loadLibrary("RIVERXE");
        FlutuanteService_acecheats();
        this.acecheatsCollapseView.setVisibility(8);
        this.acecheatsExpanded.setVisibility(0);
        CreateMenuList_acecheats();
        this.acecheatsIcon.setOnClickListener(new AnonymousClass100000093(this));
        new Thread(new AnonymousClass100000096(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000093, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000093 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000093(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000093.100000091
                private final AnonymousClass100000093 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    this.this$0.this$0.stopSelf();
                    if (this.this$0.this$0.acecheatsWindowManager != null && this.this$0.this$0.acecheatsFrameLayout != null) {
                        this.this$0.this$0.acecheatsWindowManager.removeView(this.this$0.this$0.acecheatsFrameLayout);
                    }
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000093.100000092
                private final AnonymousClass100000093 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create();
            int i = Build.VERSION.SDK_INT > 25 ? 2038 : 2002;
            if (create.getWindow() != null) {
                create.getWindow().setType(i);
            }
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000096, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000096 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000096(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000096.100000094
                private final AnonymousClass100000096 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000096.100000095
                        private final AnonymousClass100000096 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_acecheats();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void CreateMenuList_DarkTeam() {
        String[] MenuPro5 = MenuPro5();
        if (MenuPro5 == null) {
            return;
        }
        for (int i = 0; i < MenuPro5.length; i++) {
            int i2 = i;
            String str2 = MenuPro5[i];
            if (str2.contains("Toggle_")) {
                addSwitch_DarkTeam(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBool(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000097
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
                    public void OnWrite(boolean z) {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_DarkTeam(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000098
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_DarkTeam(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new AnonymousClass100000099(this, i2));
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_DarkTeam(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000100
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_DarkTeam(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000101
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_DarkTeam(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new AnonymousClass100000102(this, i2));
            } else if (str2.contains("Category_")) {
                addCategory_DarkTeam(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton_DarkTeam(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000103
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000099, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000099 implements InterfaceInt {
        private final Loader this$0;
        private final int val$feature;

        AnonymousClass100000099(Loader loader, int i) {
            this.this$0 = loader;
            this.val$feature = i;
        }

        @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
        public void OnWrite(int i) {
            this.this$0.Changes(this.val$feature, i);
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000099$100000097, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000097 implements DialogInterface.OnClickListener {
            private final AnonymousClass100000099 this$0;

            AnonymousClass100000097(AnonymousClass100000099 anonymousClass100000099) {
                this.this$0 = anonymousClass100000099;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                this.this$0.this$0.stopSelf();
                if (this.this$0.this$0.acecheatsWindowManager != null && this.this$0.this$0.acecheatsFrameLayout != null) {
                    this.this$0.this$0.acecheatsWindowManager.removeView(this.this$0.this$0.acecheatsFrameLayout);
                }
                System.exit(0);
            }
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000099$100000098, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000098 implements DialogInterface.OnClickListener {
            private final AnonymousClass100000099 this$0;

            AnonymousClass100000098(AnonymousClass100000099 anonymousClass100000099) {
                this.this$0 = anonymousClass100000099;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000102, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000102 implements InterfaceInt {
        private final Loader this$0;
        private final int val$feature;

        AnonymousClass100000102(Loader loader, int i) {
            this.this$0 = loader;
            this.val$feature = i;
        }

        @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
        public void OnWrite(int i) {
            this.this$0.Changes(this.val$feature, i);
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000102$100000100, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000100 implements Runnable {
            private final AnonymousClass100000102 this$0;

            AnonymousClass100000100(AnonymousClass100000102 anonymousClass100000102) {
                this.this$0 = anonymousClass100000102;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(268435456);
                        this.this$0.this$0.startActivity(launchIntentForPackage);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000102$100000101, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000101 implements Runnable {
            private final AnonymousClass100000102 this$0;

            AnonymousClass100000101(AnonymousClass100000102 anonymousClass100000102) {
                this.this$0 = anonymousClass100000102;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.this$0.Inject_acecheats();
            }
        }
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000091, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000091 implements CompoundButton.OnCheckedChangeListener {
        private final Loader this$0;
        private final InterfaceBool val$sw;

        AnonymousClass100000091(Loader loader, InterfaceBool interfaceBool) {
            this.this$0 = loader;
            this.val$sw = interfaceBool;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.val$sw.OnWrite(z);
        }
    }

    @TargetApi(21)
    public static void CustomToast_DarkTeam(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_DarkTeam(12, context), dp_DarkTeam(12, context), dp_DarkTeam(12, context), dp_DarkTeam(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context), dp_DarkTeam(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000092, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000092 implements SeekBar.OnSeekBarChangeListener {
        private final Loader this$0;
        private final InterfaceInt val$sb3;
        private final String val$str3;
        private final TextView val$textView2;

        AnonymousClass100000092(Loader loader, InterfaceInt interfaceInt, TextView textView, String str) {
            this.this$0 = loader;
            this.val$sb3 = interfaceInt;
            this.val$textView2 = textView;
            this.val$str3 = str;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.val$sb3.OnWrite(i);
            this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF5252'>").toString()).append(i).toString()).append("</font>").toString()));
        }
    }

    private Typeface darkTeamTypeface() {
        return Typeface.createFromAsset(getAssets(), "fonts/Blenda Script.otf");
    }

    private void FlutuanteService_DarkTeam() {
        this.frameLayout = new FrameLayout(this);
        this.frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.mCollapsed = new RelativeLayout(getBaseContext());
        this.mExpanded = new LinearLayout(getBaseContext());
        this.collapse_view = new RelativeLayout(this);
        this.collapse_view.setLayoutParams(layoutParams);
        this.collapse_view.setAlpha(1.0f);
        this.startimage = new ImageView(getBaseContext());
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, IconSize8(), getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.requestLayout();
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(Icon8(), 0);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.mViewImage3 = new ImageView(this);
        this.mViewImage3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.mViewImage3.getLayoutParams().height = dp_DarkTeam(IconSize2(), this);
        this.mViewImage3.getLayoutParams().width = dp_DarkTeam(IconSize2(), this);
        this.mViewImage3.requestLayout();
        this.mViewImage3.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode2 = Base64.decode(Icon2(), 0);
        this.mViewImage3.setImageAlpha(1000);
        this.mViewImage3.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).leftMargin = convertDipToPixels(46);
        this.ffid = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.ffid.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        float f = getBaseContext().getResources().getDisplayMetrics().density;
        ((ViewGroup.LayoutParams) layoutParams2).width = (int) ((70.0f * f) + 0.5f);
        ((ViewGroup.LayoutParams) layoutParams2).height = (int) ((65.0f * f) + 0.5f);
        layoutParams2.addRule(21, -1);
        layoutParams2.setMarginEnd((int) ((100.0f * f) + 0.5f));
        this.ffid.getLayoutParams().height = dp_DarkTeam(30, this);
        this.ffid.getLayoutParams().width = dp_DarkTeam(60, this);
        this.ffid.requestLayout();
        this.ffid.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode3 = Base64.decode(Icon6(), 4);
        this.ffid.setImageBitmap(BitmapFactory.decodeByteArray(decode3, 0, decode3.length));
        ((ViewGroup.MarginLayoutParams) this.ffid.getLayoutParams()).leftMargin = convertDipToPixels(2);
        this.ffid.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000104
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.collapse_view.setVisibility(0);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
        this.mExpanded = new LinearLayout(this);
        this.mExpanded.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(dp_DarkTeam(5, this));
        this.mExpanded.setBackground(gradientDrawable);
        this.mExpanded.setClipToOutline(true);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setPadding(0, 0, 0, 0);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(dp_DarkTeam(280, this), -2));
        this.scrollView = new ScrollView(this);
        this.scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_DarkTeam(280, this)));
        this.patches = new LinearLayout(this);
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.patches.setOrientation(1);
        this.patches.setVisibility(8);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(Title1()));
        textView.setTextColor(-256);
        textView.setTextSize(dipToPixels());
        textView.setLayoutParams(setParams());
        TextView textView2 = new TextView(this);
        textView2.setText(Html.fromHtml(Title2()));
        textView2.setTextColor(-256);
        textView2.setTextSize(dipToPixels());
        textView2.setLayoutParams(setParams());
        TextView textView3 = new TextView(this);
        textView3.setText(Html.fromHtml(Title3()));
        textView3.setTextColor(-256);
        textView3.setTextSize(dipToPixels());
        textView3.setLayoutParams(setParams());
        TextView textView4 = new TextView(this);
        textView4.setText(Html.fromHtml(Title4()));
        textView4.setTextColor(-256);
        textView4.setTextSize(dipToPixels());
        textView4.setLayoutParams(setParams());
        TextView textView5 = new TextView(this);
        textView5.setText(Html.fromHtml(Title5()));
        textView5.setTextColor(-256);
        textView5.setTextSize(dipToPixels());
        textView5.setLayoutParams(setParams());
        this.StatusText = new TextView(this);
        this.Status = this.StatusText;
        this.StatusText.setGravity(3);
        this.StatusText.setTextColor(-256);
        this.StatusText.setTextSize(dipToPixels());
        this.StatusText.setLayoutParams(setParams());
        this.StatusOk = true;
        TextView textView6 = new TextView(this);
        textView6.setGravity(3);
        textView6.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Abi : </b><font color='#00FF00'>").append(getArch(getApplicationInfo().nativeLibraryDir)).toString()).append("</font>").toString()));
        textView6.setTextColor(-256);
        textView6.setTextSize(dipToPixels());
        textView6.setLayoutParams(setParams());
        TextView textView7 = new TextView(this);
        textView7.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Model :</b><font color='#00FF00'> ").append(Build.MODEL).toString()).append("</font>").toString()));
        textView7.setTextColor(-256);
        textView7.setTextSize(dipToPixels());
        textView7.setLayoutParams(setParams());
        TextView textView8 = new TextView(this);
        textView8.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Start :</b> ").append(VersionInject()).toString()).append("</font>").toString()));
        textView8.setTextColor(-256);
        textView8.setTextSize(dipToPixels());
        textView8.setLayoutParams(setParams());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp_DarkTeam(38, this));
        layoutParams3.setMargins(dp_DarkTeam(5, this), dp_DarkTeam(5, this), dp_DarkTeam(5, this), 0);
        Bypass = new Button(this);
        Bypass.setLayoutParams(layoutParams3);
        Bypass.setTextSize(dipToPixels());
        Bypass.setTypeface((Typeface) null, 1);
        Bypass.setTextColor(-1);
        Bypass.setText("INJECT");
        Bypass.setAllCaps(false);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-3355444);
        gradientDrawable2.setCornerRadius(5);
        Bypass.setBackground(gradientDrawable2);
        Bypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000105
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.this$0.Inject_DarkTeam();
            }
        });
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        relativeLayout2.setPadding(10, 10, 10, 10);
        relativeLayout2.setVerticalGravity(16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11);
        username = new TextView(this);
        username.setGravity(17);
        username.setTextColor(-1);
        username.setTextSize(dipToPixels());
        username.setPadding(0, 0, 0, 9);
        username.setLayoutParams(layoutParams4);
        this.frameLayout.addView(relativeLayout);
        relativeLayout.addView(this.collapse_view);
        this.collapse_view.addView(this.startimage);
        this.collapse_view.addView(this.mViewImage3);
        relativeLayout.addView(this.mExpanded);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-53221, -6815744}));
        TextView textView9 = new TextView(this);
        textView9.setText(TitleDarkTeamName());
        textView9.setTextColor(-1);
        textView9.setTextSize(30);
        textView9.setGravity(17);
        textView9.setTypeface(darkTeamTypeface());
        linearLayout.addView(textView9, new LinearLayout.LayoutParams(-1, dp_DarkTeam(62, this)));
        TextView textView10 = new TextView(this);
        textView10.setText(TitleDarkTeamUser());
        textView10.setTextColor(-1);
        textView10.setTextSize(13);
        textView10.setSingleLine(true);
        textView10.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 26) {
            textView10.setAutoSizeTextTypeUniformWithConfiguration(8, 13, 1, 2);
        }
        textView10.setGravity(17);
        textView10.setTypeface(darkTeamTypeface());
        linearLayout.addView(textView10, new LinearLayout.LayoutParams(-1, dp_DarkTeam(26, this)));
        this.mExpanded.addView(linearLayout);
        FrameLayout frameLayout = new FrameLayout(this);
        this.mExpanded.addView(frameLayout, new LinearLayout.LayoutParams(-1, dp_DarkTeam(200, this)));
        frameLayout.addView(this.scrollView, new FrameLayout.LayoutParams(-1, -1));
        this.scrollView.addView(this.patches);
        Bypass.setBackgroundColor(0);
        Bypass.setTextColor(-1);
        Bypass.setTextSize(16);
        Bypass.setTypeface(darkTeamTypeface());
        Bypass.setClickable(false);
        frameLayout.addView(Bypass, new FrameLayout.LayoutParams(-1, -1, 17));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-16777216);
        View view = new View(this);
        view.setBackgroundColor(-3355444);
        linearLayout2.addView(view, new LinearLayout.LayoutParams(-1, dp_DarkTeam(2, this)));
        TextView textView11 = new TextView(this);
        textView11.setText(TitleDarkTeamFooter());
        textView11.setTextColor(-53205);
        textView11.setTextSize(15);
        textView11.setTypeface(darkTeamTypeface());
        textView11.setGravity(17);
        textView11.setPadding(dp_DarkTeam(4, this), dp_DarkTeam(5, this), dp_DarkTeam(4, this), dp_DarkTeam(5, this));
        linearLayout2.addView(textView11, new LinearLayout.LayoutParams(-1, -2));
        View view2 = new View(this);
        view2.setBackgroundColor(-3355444);
        linearLayout2.addView(view2, new LinearLayout.LayoutParams(-1, dp_DarkTeam(2, this)));
        this.mExpanded.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOnTouchListener(darkTeamDragListener(true));
        linearLayout2.setOnTouchListener(darkTeamDragListener(true));
        this.menuparams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT > 25 ? 2038 : 2002, 8200, -3);
        WindowManager.LayoutParams layoutParams5 = this.menuparams;
        layoutParams5.gravity = 51;
        layoutParams5.x = 500;
        layoutParams5.y = 100;
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.frameLayout, this.menuparams);
        this.menuparams.flags &= -8193;
        this.mWindowManager.updateViewLayout(this.frameLayout, this.menuparams);
        this.frameLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000106
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view3, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.initialX = this.this$0.menuparams.x;
                    this.initialY = this.this$0.menuparams.y;
                    this.initialTouchX = motionEvent.getRawX();
                    this.initialTouchY = motionEvent.getRawY();
                    this.this$0.collapse_view.setAlpha(0.8f);
                    return true;
                }
                if (action == 1) {
                    int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                    int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                    this.this$0.collapse_view.setAlpha(0.8f);
                    if (Math.abs(rawX) < 10 && Math.abs(rawY) < 10 && this.this$0.collapse_view.getVisibility() == 0) {
                        this.this$0.collapse_view.setVisibility(8);
                        this.this$0.mExpanded.setVisibility(0);
                    }
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                this.this$0.menuparams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                this.this$0.menuparams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
                return true;
            }
        });
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000094, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000094 implements View.OnTouchListener {
        private float initialTouchX;
        private float initialTouchY;
        private int initialX;
        private int initialY;
        private final Loader this$0;

        AnonymousClass100000094(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.initialX = this.this$0.menuparams.x;
                this.initialY = this.this$0.menuparams.y;
                this.initialTouchX = motionEvent.getRawX();
                this.initialTouchY = motionEvent.getRawY();
                this.this$0.collapse_view.setAlpha(0.85f);
                return true;
            }
            if (action == 1) {
                int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                this.this$0.collapse_view.setAlpha(0.85f);
                if (rawX < 10 && rawY < 10 && this.this$0.isViewCollapsed()) {
                    this.this$0.collapse_view.setVisibility(8);
                    this.this$0.mExpanded.setVisibility(0);
                }
                return true;
            }
            if (action != 2) {
                return false;
            }
            this.this$0.menuparams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
            this.this$0.menuparams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
            this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
            return true;
        }
    }

    private View.OnTouchListener darkTeamDragListener(boolean z) {
        return new View.OnTouchListener(this, z) { // from class: pmm.by.riverxe.hacker.Loader.100000107
            private float downX;
            private float downY;
            private boolean dragged;
            private final int slop;
            private int startX;
            private int startY;
            private final Loader this$0;
            private final boolean val$closeOnTap;

            {
                this.this$0 = this;
                this.val$closeOnTap = z;
                this.slop = ViewConfiguration.get(this.this$0).getScaledTouchSlop();
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getActionMasked()) {
                    case 0:
                        this.downX = motionEvent.getRawX();
                        this.downY = motionEvent.getRawY();
                        this.startX = this.this$0.menuparams.x;
                        this.startY = this.this$0.menuparams.y;
                        this.dragged = false;
                        return true;
                    case 1:
                        if (this.val$closeOnTap && !this.dragged && Math.abs(motionEvent.getRawX() - this.downX) <= this.slop && Math.abs(motionEvent.getRawY() - this.downY) <= this.slop) {
                            this.this$0.collapse_view.setVisibility(0);
                            this.this$0.mExpanded.setVisibility(8);
                        }
                        return true;
                    case 2:
                        float rawX = motionEvent.getRawX() - this.downX;
                        float rawY = motionEvent.getRawY() - this.downY;
                        if (Math.abs(rawX) > this.slop || Math.abs(rawY) > this.slop) {
                            this.dragged = true;
                        }
                        if (this.dragged) {
                            this.this$0.menuparams.x = this.startX + Math.round(rawX);
                            this.this$0.menuparams.y = this.startY + Math.round(rawY);
                            this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
                        }
                        return true;
                    case 3:
                        return true;
                    default:
                        return true;
                }
            }
        };
    }

    public void Inject_DarkTeam() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            Bypass.setText("Failed");
            Bypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, Integer.valueOf(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                Bypass.setText("Inject Failed");
                Bypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                this.patches.setVisibility(0);
                Bypass.setVisibility(8);
            }
        }
    }

    private void addCategory_DarkTeam(String str2) {
        TextView textView = new TextView(this);
        textView.setText(str2.trim());
        textView.setTextColor(-52429);
        textView.setTextSize(16);
        textView.setTypeface(darkTeamTypeface());
        textView.setGravity(17);
        textView.setPadding(4, 4, 4, 4);
        View view = new View(this);
        view.setBackgroundColor(-1);
        this.patches.addView(view, new LinearLayout.LayoutParams(-1, dp_DarkTeam(1, this)));
        this.patches.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        View view2 = new View(this);
        view2.setBackgroundColor(-1);
        this.patches.addView(view2, new LinearLayout.LayoutParams(-1, dp_DarkTeam(1, this)));
    }

    private void addSeekBar_DarkTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(darkTeamTypeface());
        textView.setTypeface(darkTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000108
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_DarkTeam(seekBar);
        this.patches.addView(seekBar);
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000095, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000095 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000095(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String charSequence = this.this$0.acecheatsBypass.getText().toString();
            if (charSequence.equals("INJECT") || charSequence.equals("INJECT FAILED")) {
                this.this$0.Inject_acecheats();
            } else if (charSequence.equals("CLOSE")) {
                this.this$0.acecheatsCollapseView.setVisibility(0);
                this.this$0.acecheatsExpanded.setVisibility(8);
            }
        }
    }

    private void addSeekBar2_DarkTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(darkTeamTypeface());
        textView.setTypeface(darkTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000109
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_DarkTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarColor_DarkTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='#FF3333'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(darkTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            ColorStateList valueOf = ColorStateList.valueOf(Color.parseColor("#8D000000"));
            seekBar.setProgressTintList(valueOf);
            seekBar.setThumbTintList(valueOf);
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000110
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("GREEN").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_DarkTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarFov_DarkTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(darkTeamTypeface());
        textView.setTypeface(darkTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000111
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_DarkTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarSpot_DarkTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(str2).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(-1);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(darkTeamTypeface());
        textView.setTypeface(darkTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000112
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='#FF3333'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=><b>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#FF3333").toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_DarkTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSwitch_DarkTeam(String str2, InterfaceBool interfaceBool) {
        CheckedTextView checkedTextView = new CheckedTextView(this);
        checkedTextView.setText(str2.trim());
        checkedTextView.setTextColor(-1);
        checkedTextView.setTextSize(17);
        checkedTextView.setTypeface(darkTeamTypeface());
        checkedTextView.setGravity(16);
        checkedTextView.setPadding(dp_DarkTeam(3, this), 0, dp_DarkTeam(6, this), 0);
        checkedTextView.setCheckMarkDrawable(new Drawable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000113
            final Paint paint = new Paint(3);
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.graphics.drawable.Drawable
            public boolean isStateful() {
                return true;
            }

            @Override // android.graphics.drawable.Drawable
            protected boolean onStateChange(int[] iArr) {
                invalidateSelf();
                return true;
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                return Loader.dp_DarkTeam(22, this.this$0);
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicHeight() {
                return Loader.dp_DarkTeam(22, this.this$0);
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                boolean z = false;
                for (int i : getState()) {
                    if (i == 16842912) {
                        z = true;
                    }
                }
                if (z) {
                    Rect bounds = getBounds();
                    this.paint.setColor(-65536);
                    this.paint.setStrokeWidth(Loader.dp_DarkTeam(3, this.this$0));
                    this.paint.setStyle(Paint.Style.STROKE);
                    this.paint.setStrokeCap(Paint.Cap.ROUND);
                    Path path = new Path();
                    path.moveTo(bounds.left + (bounds.width() * 0.18f), bounds.top + (bounds.height() * 0.52f));
                    path.lineTo(bounds.left + (bounds.width() * 0.4f), bounds.top + (bounds.height() * 0.74f));
                    path.lineTo(bounds.left + (bounds.width() * 0.83f), bounds.top + (bounds.height() * 0.25f));
                    canvas.drawPath(path, this.paint);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
                this.paint.setAlpha(i);
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
                this.paint.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -3;
            }
        });
        checkedTextView.setOnClickListener(new View.OnClickListener(this, checkedTextView, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000114
            private final Loader this$0;
            private final CheckedTextView val$check;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$check = checkedTextView;
                this.val$sw = interfaceBool;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$check.toggle();
                this.val$sw.OnWrite(this.val$check.isChecked());
            }
        });
        this.patches.addView(checkedTextView, new LinearLayout.LayoutParams(-1, dp_DarkTeam(28, this)));
    }

    private void styleSeek_DarkTeam(SeekBar seekBar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setStroke(dp_DarkTeam(2, this), -52429);
        gradientDrawable.setSize(dp_DarkTeam(20, this), dp_DarkTeam(20, this));
        seekBar.setThumbTintList((ColorStateList) null);
        seekBar.setThumb(gradientDrawable);
        seekBar.setProgressTintList(ColorStateList.valueOf(-1));
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(-13421773));
    }

    public static int dp_DarkTeam(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void onCreate_DarkTeam() {
        this.overlayView = new ESPView(this);
        System.loadLibrary("RIVERXE");
        FlutuanteService_DarkTeam();
        this.collapse_view.setVisibility(8);
        this.mExpanded.setVisibility(0);
        ThreadStatus();
        Running();
        CreateMenuList_DarkTeam();
        this.mViewImage3.setOnClickListener(new AnonymousClass100000117(this));
        new Thread(new AnonymousClass100000120(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000117, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000117 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000117(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000117.100000115
                private final AnonymousClass100000117 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000117.100000116
                private final AnonymousClass100000117 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000120, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000120 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000120(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000120.100000118
                private final AnonymousClass100000120 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000120.100000119
                        private final AnonymousClass100000120 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_DarkTeam();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void addButton_DarkTeam(String str2, InterfaceBtn interfaceBtn) {
        TextView textView = new TextView(this);
        textView.setText(str2);
        textView.setTextColor(-52429);
        textView.setTypeface(darkTeamTypeface());
        textView.setGravity(16);
        textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn) { // from class: pmm.by.riverxe.hacker.Loader.100000121
            private final Loader this$0;
            private final InterfaceBtn val$callback;

            {
                this.this$0 = this;
                this.val$callback = interfaceBtn;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$callback.OnWrite();
            }
        });
        this.patches.addView(textView, new LinearLayout.LayoutParams(-1, dp_DarkTeam(32, this)));
    }

    private void CreateMenuList_GodsTeam() {
        String[] MenuPro6 = MenuPro6();
        if (MenuPro6 == null) {
            return;
        }
        for (int i = 0; i < MenuPro6.length; i++) {
            int i2 = i;
            String str2 = MenuPro6[i];
            if (str2.contains("Toggle_")) {
                addSwitch_GodsTeam(str2.replace("Toggle_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new AnonymousClass100000122(this, i2));
            } else if (str2.contains("SeekBar_")) {
                String[] split = str2.split("_");
                addSeekBar_GodsTeam(split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000123
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekBar2_")) {
                String[] split2 = str2.split("_");
                addSeekBar2_GodsTeam(split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000124
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekSpot_")) {
                String[] split3 = str2.split("_");
                addSeekBarSpot_GodsTeam(split3[1], Integer.parseInt(split3[2]), Integer.parseInt(split3[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000125
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekFov_")) {
                String[] split4 = str2.split("_");
                addSeekBarFov_GodsTeam(split4[1], Integer.parseInt(split4[2]), Integer.parseInt(split4[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000126
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("SeekColor_")) {
                String[] split5 = str2.split("_");
                addSeekBarColor_GodsTeam(split5[1], Integer.parseInt(split5[2]), Integer.parseInt(split5[3]), new InterfaceInt(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000127
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceInt
                    public void OnWrite(int i3) {
                        this.this$0.Changes(this.val$feature, i3);
                    }
                });
            } else if (str2.contains("Category_")) {
                addCategory_GodsTeam(str2.replace("Category_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR));
            } else if (str2.contains("Button_")) {
                addButton_GodsTeam(str2.replace("Button_", eu.chainfire.libsuperuser.BuildConfig.FLAVOR), new InterfaceBtn(this, i2) { // from class: pmm.by.riverxe.hacker.Loader.100000128
                    private final Loader this$0;
                    private final int val$feature;

                    {
                        this.this$0 = this;
                        this.val$feature = i2;
                    }

                    @Override // pmm.by.riverxe.hacker.Loader.InterfaceBtn
                    public void OnWrite() {
                        this.this$0.Changes(this.val$feature, 0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000122, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000122 implements InterfaceBool {
        private final Loader this$0;
        private final int val$feature;

        AnonymousClass100000122(Loader loader, int i) {
            this.this$0 = loader;
            this.val$feature = i;
        }

        @Override // pmm.by.riverxe.hacker.Loader.InterfaceBool
        public void OnWrite(boolean z) {
            this.this$0.Changes(this.val$feature, 0);
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000122$100000120, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000120 implements Runnable {
            private final AnonymousClass100000122 this$0;

            AnonymousClass100000120(AnonymousClass100000122 anonymousClass100000122) {
                this.this$0 = anonymousClass100000122;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(268435456);
                        this.this$0.this$0.startActivity(launchIntentForPackage);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000122$100000121, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000121 implements Runnable {
            private final AnonymousClass100000122 this$0;

            AnonymousClass100000121(AnonymousClass100000122 anonymousClass100000122) {
                this.this$0 = anonymousClass100000122;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.this$0.Inject_DarkTeam();
            }
        }
    }

    @TargetApi(21)
    public static void CustomToast_GodsTeam(String str2, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(dp_GodsTeam(12, context), dp_GodsTeam(12, context), dp_GodsTeam(12, context), dp_GodsTeam(12, context));
        linearLayout.setAlpha(0.9f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadii(new float[]{dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context), dp_GodsTeam(5, context)});
        linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{-1}), gradientDrawable, (Drawable) null));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setDuration(1);
        toast.setView(linearLayout);
        toast.show();
    }

    private Typeface godsTeamTypeface() {
        return Typeface.DEFAULT;
    }

    private void FlutuanteService_GodsTeam() {
        this.frameLayout = new FrameLayout(this);
        this.frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.mCollapsed = new RelativeLayout(getBaseContext());
        this.mExpanded = new LinearLayout(getBaseContext());
        this.collapse_view = new RelativeLayout(this);
        this.collapse_view.setLayoutParams(layoutParams);
        this.collapse_view.setAlpha(1.0f);
        this.startimage = new ImageView(getBaseContext());
        this.startimage.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, IconSize9(), getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.requestLayout();
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(Icon9(), 0);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        this.startimage.setImageAlpha(1000);
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.mViewImage3 = new ImageView(this);
        this.mViewImage3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.mViewImage3.getLayoutParams().height = dp_GodsTeam(IconSize2(), this);
        this.mViewImage3.getLayoutParams().width = dp_GodsTeam(IconSize2(), this);
        this.mViewImage3.requestLayout();
        this.mViewImage3.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode2 = Base64.decode(Icon2(), 0);
        this.mViewImage3.setImageAlpha(1000);
        this.mViewImage3.setImageBitmap(BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).leftMargin = convertDipToPixels(60);
        ((ViewGroup.MarginLayoutParams) this.mViewImage3.getLayoutParams()).topMargin = convertDipToPixels(4);
        this.ffid = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.ffid.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        float f = getBaseContext().getResources().getDisplayMetrics().density;
        ((ViewGroup.LayoutParams) layoutParams2).width = (int) ((70.0f * f) + 0.5f);
        ((ViewGroup.LayoutParams) layoutParams2).height = (int) ((65.0f * f) + 0.5f);
        layoutParams2.addRule(21, -1);
        layoutParams2.setMarginEnd((int) ((100.0f * f) + 0.5f));
        this.ffid.getLayoutParams().height = dp_GodsTeam(30, this);
        this.ffid.getLayoutParams().width = dp_GodsTeam(60, this);
        this.ffid.requestLayout();
        this.ffid.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode3 = Base64.decode(Icon9(), 4);
        this.ffid.setImageBitmap(BitmapFactory.decodeByteArray(decode3, 0, decode3.length));
        ((ViewGroup.MarginLayoutParams) this.ffid.getLayoutParams()).leftMargin = convertDipToPixels(2);
        this.ffid.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000129
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.collapse_view.setVisibility(0);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
        this.mExpanded = new LinearLayout(this);
        this.mExpanded.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-13618634);
        gradientDrawable.setCornerRadius(dp_GodsTeam(5, this));
        this.mExpanded.setBackground(gradientDrawable);
        this.mExpanded.setClipToOutline(true);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setPadding(0, 0, 0, 0);
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(dp_GodsTeam(280, this), -2));
        this.scrollView = new ScrollView(this);
        this.scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp_GodsTeam(280, this)));
        this.patches = new LinearLayout(this);
        this.patches.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.patches.setOrientation(1);
        this.patches.setVisibility(8);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(Title1()));
        textView.setTextColor(-256);
        textView.setTextSize(dipToPixels());
        textView.setLayoutParams(setParams());
        TextView textView2 = new TextView(this);
        textView2.setText(Html.fromHtml(Title2()));
        textView2.setTextColor(-256);
        textView2.setTextSize(dipToPixels());
        textView2.setLayoutParams(setParams());
        TextView textView3 = new TextView(this);
        textView3.setText(Html.fromHtml(Title3()));
        textView3.setTextColor(-256);
        textView3.setTextSize(dipToPixels());
        textView3.setLayoutParams(setParams());
        TextView textView4 = new TextView(this);
        textView4.setText(Html.fromHtml(Title4()));
        textView4.setTextColor(-256);
        textView4.setTextSize(dipToPixels());
        textView4.setLayoutParams(setParams());
        TextView textView5 = new TextView(this);
        textView5.setText(Html.fromHtml(Title5()));
        textView5.setTextColor(-256);
        textView5.setTextSize(dipToPixels());
        textView5.setLayoutParams(setParams());
        this.StatusText = new TextView(this);
        this.Status = this.StatusText;
        this.StatusText.setGravity(3);
        this.StatusText.setTextColor(-256);
        this.StatusText.setTextSize(dipToPixels());
        this.StatusText.setLayoutParams(setParams());
        this.StatusOk = true;
        TextView textView6 = new TextView(this);
        textView6.setGravity(3);
        textView6.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Abi : </b><font color='#00FF00'>").append(getArch(getApplicationInfo().nativeLibraryDir)).toString()).append("</font>").toString()));
        textView6.setTextColor(-256);
        textView6.setTextSize(dipToPixels());
        textView6.setLayoutParams(setParams());
        TextView textView7 = new TextView(this);
        textView7.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Model :</b><font color='#00FF00'> ").append(Build.MODEL).toString()).append("</font>").toString()));
        textView7.setTextColor(-256);
        textView7.setTextSize(dipToPixels());
        textView7.setLayoutParams(setParams());
        TextView textView8 = new TextView(this);
        textView8.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<b>Start :</b> ").append(VersionInject()).toString()).append("</font>").toString()));
        textView8.setTextColor(-256);
        textView8.setTextSize(dipToPixels());
        textView8.setLayoutParams(setParams());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp_GodsTeam(38, this));
        layoutParams3.setMargins(dp_GodsTeam(5, this), dp_GodsTeam(5, this), dp_GodsTeam(5, this), 0);
        Bypass = new Button(this);
        Bypass.setLayoutParams(layoutParams3);
        Bypass.setTextSize(dipToPixels());
        Bypass.setTypeface((Typeface) null, 1);
        Bypass.setTextColor(-1);
        Bypass.setText("INJECT");
        Bypass.setAllCaps(false);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-3355444);
        gradientDrawable2.setCornerRadius(5);
        Bypass.setBackground(gradientDrawable2);
        Bypass.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000130
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.this$0.Inject_GodsTeam();
            }
        });
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        relativeLayout2.setPadding(10, 10, 10, 10);
        relativeLayout2.setVerticalGravity(16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11);
        username = new TextView(this);
        username.setGravity(17);
        username.setTextColor(-1);
        username.setTextSize(dipToPixels());
        username.setPadding(0, 0, 0, 9);
        username.setLayoutParams(layoutParams4);
        this.frameLayout.addView(relativeLayout);
        relativeLayout.addView(this.collapse_view);
        this.collapse_view.addView(this.startimage);
        this.collapse_view.addView(this.mViewImage3);
        relativeLayout.addView(this.mExpanded);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-14539736, -14539736}));
        TextView textView9 = new TextView(this);
        textView9.setText(TitleGodsTeamName());
        textView9.setTextColor(-1);
        textView9.setTextSize(22);
        textView9.setGravity(17);
        textView9.setTypeface(godsTeamTypeface());
        linearLayout.addView(textView9, new LinearLayout.LayoutParams(-1, dp_GodsTeam(42, this)));
        this.mExpanded.addView(linearLayout);
        FrameLayout frameLayout = new FrameLayout(this);
        this.mExpanded.addView(frameLayout, new LinearLayout.LayoutParams(-1, dp_GodsTeam(250, this)));
        frameLayout.addView(this.scrollView, new FrameLayout.LayoutParams(-1, -1));
        this.scrollView.addView(this.patches);
        Bypass.setBackgroundColor(0);
        Bypass.setTextColor(-1);
        Bypass.setTextSize(16);
        Bypass.setTypeface(godsTeamTypeface());
        Bypass.setClickable(false);
        frameLayout.addView(Bypass, new FrameLayout.LayoutParams(-1, -1, 17));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-14539736);
        View view = new View(this);
        view.setBackgroundColor(-14539736);
        linearLayout2.addView(view, new LinearLayout.LayoutParams(-1, dp_GodsTeam(2, this)));
        TextView textView10 = new TextView(this);
        textView10.setText("CLOSE");
        textView10.setTextColor(-2236963);
        textView10.setTextSize(15);
        textView10.setTypeface(godsTeamTypeface());
        textView10.setGravity(19);
        textView10.setPadding(dp_GodsTeam(4, this), dp_GodsTeam(5, this), dp_GodsTeam(4, this), dp_GodsTeam(5, this));
        linearLayout2.addView(textView10, new LinearLayout.LayoutParams(-1, dp_GodsTeam(50, this)));
        View view2 = new View(this);
        view2.setBackgroundColor(-14539736);
        linearLayout2.addView(view2, new LinearLayout.LayoutParams(-1, dp_GodsTeam(2, this)));
        this.mExpanded.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOnTouchListener(godsTeamDragListener(true));
        linearLayout2.setOnTouchListener(godsTeamDragListener(true));
        this.menuparams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT > 25 ? 2038 : 2002, 8200, -3);
        WindowManager.LayoutParams layoutParams5 = this.menuparams;
        layoutParams5.gravity = 51;
        layoutParams5.x = 500;
        layoutParams5.y = 100;
        this.mWindowManager = (WindowManager) getSystemService("window");
        this.mWindowManager.addView(this.frameLayout, this.menuparams);
        this.menuparams.flags &= -8193;
        this.mWindowManager.updateViewLayout(this.frameLayout, this.menuparams);
        this.frameLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000131
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Loader this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view3, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.initialX = this.this$0.menuparams.x;
                    this.initialY = this.this$0.menuparams.y;
                    this.initialTouchX = motionEvent.getRawX();
                    this.initialTouchY = motionEvent.getRawY();
                    this.this$0.collapse_view.setAlpha(0.8f);
                    return true;
                }
                if (action == 1) {
                    int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                    int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                    this.this$0.collapse_view.setAlpha(0.8f);
                    if (Math.abs(rawX) < 10 && Math.abs(rawY) < 10 && this.this$0.collapse_view.getVisibility() == 0) {
                        this.this$0.collapse_view.setVisibility(8);
                        this.this$0.mExpanded.setVisibility(0);
                    }
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                this.this$0.menuparams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                this.this$0.menuparams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
                return true;
            }
        });
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000115, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000115 extends Drawable {
        final Paint paint = new Paint(3);
        private final Loader this$0;

        AnonymousClass100000115(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onStateChange(int[] iArr) {
            invalidateSelf();
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return Loader.dp_DarkTeam(22, this.this$0);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return Loader.dp_DarkTeam(22, this.this$0);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            boolean z = false;
            for (int i : getState()) {
                if (i == 16842912) {
                    z = true;
                }
            }
            if (z) {
                Rect bounds = getBounds();
                this.paint.setColor(-10166811);
                this.paint.setStrokeWidth(Loader.dp_DarkTeam(3, this.this$0));
                this.paint.setStyle(Paint.Style.STROKE);
                this.paint.setStrokeCap(Paint.Cap.ROUND);
                Path path = new Path();
                path.moveTo(bounds.left + (bounds.width() * 0.18f), bounds.top + (bounds.height() * 0.52f));
                path.lineTo(bounds.left + (bounds.width() * 0.4f), bounds.top + (bounds.height() * 0.74f));
                path.lineTo(bounds.left + (bounds.width() * 0.83f), bounds.top + (bounds.height() * 0.25f));
                canvas.drawPath(path, this.paint);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000116, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000116 implements View.OnClickListener {
        private final Loader this$0;
        private final CheckedTextView val$check;
        private final InterfaceBool val$sw;

        AnonymousClass100000116(Loader loader, CheckedTextView checkedTextView, InterfaceBool interfaceBool) {
            this.this$0 = loader;
            this.val$check = checkedTextView;
            this.val$sw = interfaceBool;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$check.toggle();
            this.val$sw.OnWrite(this.val$check.isChecked());
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000116$100000114, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000114 implements DialogInterface.OnClickListener {
            private final AnonymousClass100000116 this$0;

            AnonymousClass100000114(AnonymousClass100000116 anonymousClass100000116) {
                this.this$0 = anonymousClass100000116;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                this.this$0.this$0.stopSelf();
                this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                System.exit(0);
            }
        }

        /* renamed from: pmm.by.riverxe.hacker.Loader$100000116$100000115, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass100000115 implements DialogInterface.OnClickListener {
            private final AnonymousClass100000116 this$0;

            AnonymousClass100000115(AnonymousClass100000116 anonymousClass100000116) {
                this.this$0 = anonymousClass100000116;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }
    }

    /* renamed from: pmm.by.riverxe.hacker.Loader$100000119, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass100000119 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000119(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000119.100000117
                private final AnonymousClass100000119 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000119.100000118
                private final AnonymousClass100000119 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    private View.OnTouchListener godsTeamDragListener(boolean z) {
        return new View.OnTouchListener(this, z) { // from class: pmm.by.riverxe.hacker.Loader.100000132
            private float downX;
            private float downY;
            private boolean dragged;
            private final int slop;
            private int startX;
            private int startY;
            private final Loader this$0;
            private final boolean val$closeOnTap;

            {
                this.this$0 = this;
                this.val$closeOnTap = z;
                this.slop = ViewConfiguration.get(this.this$0).getScaledTouchSlop();
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getActionMasked()) {
                    case 0:
                        this.downX = motionEvent.getRawX();
                        this.downY = motionEvent.getRawY();
                        this.startX = this.this$0.menuparams.x;
                        this.startY = this.this$0.menuparams.y;
                        this.dragged = false;
                        return true;
                    case 1:
                        if (this.val$closeOnTap && !this.dragged && Math.abs(motionEvent.getRawX() - this.downX) <= this.slop && Math.abs(motionEvent.getRawY() - this.downY) <= this.slop) {
                            this.this$0.collapse_view.setVisibility(0);
                            this.this$0.mExpanded.setVisibility(8);
                        }
                        return true;
                    case 2:
                        float rawX = motionEvent.getRawX() - this.downX;
                        float rawY = motionEvent.getRawY() - this.downY;
                        if (Math.abs(rawX) > this.slop || Math.abs(rawY) > this.slop) {
                            this.dragged = true;
                        }
                        if (this.dragged) {
                            this.this$0.menuparams.x = this.startX + Math.round(rawX);
                            this.this$0.menuparams.y = this.startY + Math.round(rawY);
                            this.this$0.mWindowManager.updateViewLayout(this.this$0.frameLayout, this.this$0.menuparams);
                        }
                        return true;
                    case 3:
                        return true;
                    default:
                        return true;
                }
            }
        };
    }

    public void Inject_GodsTeam() {
        int Game;
        try {
            Game = Game("com.dts.freefireth");
        } catch (Exception e) {
            Toast.makeText(this, "Inject Failed", 0).show();
            Bypass.setText("Failed");
            Bypass.setTextColor(-65536);
        }
        if (Game > 0) {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libinject.so").toString();
            String stringBuffer2 = new StringBuffer().append(new StringBuffer().append(getApplicationInfo().nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(getPackageManager().getApplicationInfo("pmm.by.riverxe.hacker", 0).nativeLibraryDir).append(File.separator).toString()).append("libRIVERMOD.so").toString();
            String str2 = "u:object_r:system_lib_file:s0";
            ArrayList<String> arrayList = new ArrayList();
            Shell.Pool.SU.run("ls -lZ /system/lib/libandroid_runtime.so", arrayList, (List) null, false);
            for (String str3 : arrayList) {
                if (str3.contains(" u:object_r:") && str3.contains(":s0 ")) {
                    String substring = str3.substring(str3.indexOf("u:object_r:"));
                    str2 = substring.substring(0, substring.indexOf(32));
                }
            }
            Shell.Pool.SU.run(new StringBuffer().append("chmod +x ").append(stringBuffer).toString());
            Shell.Pool.SU.run(new String[]{new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("cp ").append(stringBuffer2).toString()).append(" ").toString()).append(stringBuffer3).toString(), new StringBuffer().append("chmod 777 ").append(stringBuffer3).toString(), new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("chcon ").append(str2).toString()).append(" ").toString()).append(stringBuffer3).toString()});
            Shell.Pool.SU.run(String.format("%s %d %s", stringBuffer, Integer.valueOf(Game), stringBuffer3));
            if (Init() > 0) {
                Toast.makeText(this, "Fails to Start", 0).show();
                Bypass.setText("Inject Failed");
                Bypass.setTextColor(-65536);
            } else {
                Toast.makeText(this, "Started successfully", 0).show();
                this.patches.setVisibility(0);
                Bypass.setVisibility(8);
            }
        }
    }

    private void addCategory_GodsTeam(String str2) {
        TextView textView = new TextView(this);
        textView.setText(str2.trim());
        textView.setTextColor(-2236963);
        textView.setTextSize(17);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        textView.setBackgroundColor(-14144978);
        this.patches.addView(textView, new LinearLayout.LayoutParams(-1, dp_GodsTeam(30, this)));
    }

    private void addSeekBar_GodsTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(str2).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-2236963);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(godsTeamTypeface());
        textView.setTypeface(godsTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000133
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append(new StringBuffer().append(new StringBuffer().append(i3 / 10).append("x").toString()).append("</font>").toString()).toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_GodsTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBar2_GodsTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(str2).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-2236963);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(godsTeamTypeface());
        textView.setTypeface(godsTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000134
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append(0).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_GodsTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarColor_GodsTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(str2).toString()).append(": <font color='#4CAF50'>").toString()).append("WHITE").toString()).append("</font>").toString()));
        textView.setTextColor(Color.rgb(255, 255, 255));
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(godsTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        if (Build.VERSION.SDK_INT >= 21) {
            ColorStateList valueOf = ColorStateList.valueOf(Color.parseColor("#8D000000"));
            seekBar.setProgressTintList(valueOf);
            seekBar.setThumbTintList(valueOf);
        }
        seekBar.setMax(i2);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000135
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("WHITE").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("DARK RED").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("LIME").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("BLUE").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("MAGENTA").toString()).append("</font>").toString()));
                } else if (i3 == 5) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("YELLOW").toString()).append("</font>").toString()));
                } else if (i3 == 6) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("BLACK").toString()).append("</font>").toString()));
                } else if (i3 == 7) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("GREEN").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_GodsTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarFov_GodsTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(str2).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
        textView.setTextColor(-2236963);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(godsTeamTypeface());
        textView.setTypeface(godsTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(360);
        seekBar.setProgress(360);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(360);
        seekBar.setProgress(360);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2, textView) { // from class: pmm.by.riverxe.hacker.Loader.100000136
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
                this.val$textView = textView;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(360).toString()).append("x").toString()).append("</font>").toString()));
                } else {
                    this.val$sb3.OnWrite(i3);
                    this.val$textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append(i3).toString()).append("x").toString()).append("</font>").toString()));
                }
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_GodsTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSeekBarSpot_GodsTeam(String str2, int i, int i2, InterfaceInt interfaceInt) {
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(str2).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
        textView.setTextColor(-2236963);
        textView.setPadding(0, 2, 0, 2);
        textView.setTextSize(17);
        textView.setTypeface(godsTeamTypeface());
        textView.setTypeface(godsTeamTypeface());
        SeekBar seekBar = new SeekBar(this);
        seekBar.setPadding(15, 5, 15, 5);
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        if (Build.VERSION.SDK_INT >= 21) {
            seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFE0E0E0")));
            seekBar.setProgressTintList(ColorStateList.valueOf(this.acecheatsStyle ? Color.parseColor("#8008BBFF") : Color.parseColor("#8008BBFF")));
            seekBar.setThumbTintList(ColorStateList.valueOf(-1));
        }
        seekBar.setMax(i2);
        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this, interfaceInt, textView, str2) { // from class: pmm.by.riverxe.hacker.Loader.100000137
            private String itv;
            int l;
            private final Loader this$0;
            private final InterfaceInt val$sb3;
            private final String val$str3;
            private final TextView val$textView2;

            {
                this.this$0 = this;
                this.val$sb3 = interfaceInt;
                this.val$textView2 = textView;
                this.val$str3 = str2;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i3, boolean z) {
                if (i3 == 0) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='#4CAF50'>").toString()).append("</font>").toString()));
                } else if (i3 == 1) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append("HEAD").toString()).append("</font>").toString()));
                } else if (i3 == 2) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append("NECK").toString()).append("</font>").toString()));
                } else if (i3 == 3) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append("CHEST").toString()).append("</font>").toString()));
                } else if (i3 == 4) {
                    seekBar2.setProgress(i3);
                    this.val$sb3.OnWrite(i3);
                    this.val$textView2.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<font face=>").append(this.val$str3).toString()).append(": <font color='").toString()).append("#4CAF50").toString()).append("'>").toString()).append("FEET").toString()).append("</font>").toString()));
                }
                this.val$sb3.OnWrite(i3);
            }
        });
        this.patches.addView(linearLayout);
        linearLayout.addView(textView);
        styleSeek_GodsTeam(seekBar);
        this.patches.addView(seekBar);
    }

    private void addSwitch_GodsTeam(String str2, InterfaceBool interfaceBool) {
        CheckBox checkBox = new CheckBox(this);
        checkBox.setText(new StringBuffer().append("→").append(str2.trim()).toString());
        checkBox.setTextColor(-2236963);
        checkBox.setTextSize(17);
        checkBox.setButtonTintList(ColorStateList.valueOf(-5593857));
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this, interfaceBool) { // from class: pmm.by.riverxe.hacker.Loader.100000138
            private final Loader this$0;
            private final InterfaceBool val$sw;

            {
                this.this$0 = this;
                this.val$sw = interfaceBool;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.val$sw.OnWrite(z);
            }
        });
        this.patches.addView(checkBox, new LinearLayout.LayoutParams(-1, dp_GodsTeam(38, this)));
    }

    private void styleSeek_GodsTeam(SeekBar seekBar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-1);
        gradientDrawable.setSize(dp_GodsTeam(16, this), dp_GodsTeam(16, this));
        seekBar.setThumbTintList((ColorStateList) null);
        seekBar.setThumb(gradientDrawable);
        int dp_GodsTeam = dp_GodsTeam(10, this);
        int dp_GodsTeam2 = dp_GodsTeam(5, this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-11184811);
        gradientDrawable2.setCornerRadius(dp_GodsTeam2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-5593857);
        gradientDrawable3.setCornerRadius(dp_GodsTeam2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, new ScaleDrawable(gradientDrawable3, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.progress);
        for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
            layerDrawable.setLayerHeight(i, dp_GodsTeam);
            layerDrawable.setLayerGravity(i, 16);
        }
        seekBar.setProgressTintList((ColorStateList) null);
        seekBar.setProgressBackgroundTintList((ColorStateList) null);
        seekBar.setProgressDrawable(layerDrawable);
    }

    public static int dp_GodsTeam(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void onCreate_GodsTeam() {
        this.overlayView = new ESPView(this);
        System.loadLibrary("RIVERXE");
        FlutuanteService_GodsTeam();
        this.collapse_view.setVisibility(8);
        this.mExpanded.setVisibility(0);
        ThreadStatus();
        Running();
        CreateMenuList_GodsTeam();
        this.mViewImage3.setOnClickListener(new AnonymousClass100000141(this));
        new Thread(new AnonymousClass100000144(this)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000141, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000141 implements View.OnClickListener {
        private final Loader this$0;

        AnonymousClass100000141(Loader loader) {
            this.this$0 = loader;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            AlertDialog create = new AlertDialog.Builder(this.this$0.getBaseContext()).setMessage("\n\tDo you want to close??").setPositiveButton("OK", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000141.100000139
                private final AnonymousClass100000141 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    this.this$0.this$0.stopSelf();
                    this.this$0.this$0.mWindowManager.removeView(this.this$0.this$0.frameLayout);
                    System.exit(0);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.Loader.100000141.100000140
                private final AnonymousClass100000141 this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            }).create();
            if (Build.VERSION.SDK_INT > 25) {
                i = 2038;
            } else {
                i = 2002;
            }
            create.getWindow().setType(i);
            create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.Loader$100000144, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000144 implements Runnable {
        private final Loader this$0;

        AnonymousClass100000144(Loader loader) {
            this.this$0 = loader;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000144.100000142
                private final AnonymousClass100000144 this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent launchIntentForPackage = this.this$0.this$0.getPackageManager().getLaunchIntentForPackage("com.dts.freefireth");
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            this.this$0.this$0.startActivity(launchIntentForPackage);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            try {
                if (this.this$0.waitForGameReady("com.dts.freefireth", "libc.so", 60000, 50) > 0) {
                    handler.post(new Runnable(this) { // from class: pmm.by.riverxe.hacker.Loader.100000144.100000143
                        private final AnonymousClass100000144 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            this.this$0.this$0.Inject_GodsTeam();
                        }
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void addButton_GodsTeam(String str2, InterfaceBtn interfaceBtn) {
        TextView textView = new TextView(this);
        textView.setText(str2);
        textView.setTextColor(-52429);
        textView.setTypeface(godsTeamTypeface());
        textView.setGravity(16);
        textView.setOnClickListener(new View.OnClickListener(this, interfaceBtn) { // from class: pmm.by.riverxe.hacker.Loader.100000145
            private final Loader this$0;
            private final InterfaceBtn val$callback;

            {
                this.this$0 = this;
                this.val$callback = interfaceBtn;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$callback.OnWrite();
            }
        });
        this.patches.addView(textView, new LinearLayout.LayoutParams(-1, dp_GodsTeam(32, this)));
    }

    private void CreateMenuList() {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                CreateMenuList_PSTeam();
                return;
            case 1:
                CreateMenuList_Sakura();
                return;
            case 2:
                CreateMenuList_FFH4X();
                return;
            case 3:
                CreateMenuList_acecheats();
                return;
            case 4:
                CreateMenuList_DarkTeam();
                return;
            case 5:
                CreateMenuList_GodsTeam();
                return;
            default:
                return;
        }
    }

    public static void CustomToast(String str2, Context context) {
        selectedMenu = MainActivity.getSelectedMenuId(context);
        switch (selectedMenu) {
            case 0:
                CustomToast_PSTeam(str2, context);
                return;
            case 1:
                CustomToast_Sakura(str2, context);
                return;
            case 2:
                CustomToast_FFH4X(str2, context);
                return;
            case 3:
                CustomToast_acecheats(str2, context);
                return;
            case 4:
                CustomToast_DarkTeam(str2, context);
                return;
            case 5:
                CustomToast_GodsTeam(str2, context);
                return;
            default:
                return;
        }
    }

    private void FlutuanteService() {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                FlutuanteService_PSTeam();
                return;
            case 1:
                FlutuanteService_Sakura();
                return;
            case 2:
                FlutuanteService_FFH4X();
                return;
            case 3:
                FlutuanteService_acecheats();
                return;
            case 4:
                FlutuanteService_DarkTeam();
                return;
            case 5:
                FlutuanteService_GodsTeam();
                return;
            default:
                return;
        }
    }

    public void Inject() {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                Inject_PSTeam();
                return;
            case 1:
                Inject_Sakura();
                return;
            case 2:
                Inject_FFH4X();
                return;
            case 3:
                Inject_acecheats();
                return;
            case 4:
                Inject_DarkTeam();
                return;
            case 5:
                Inject_GodsTeam();
                return;
            default:
                return;
        }
    }

    private void addCategory(String str2) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addCategory_PSTeam(str2);
                return;
            case 1:
                addCategory_Sakura(str2);
                return;
            case 2:
                addCategory_FFH4X(str2);
                return;
            case 3:
                addCategory_acecheats(str2);
                return;
            case 4:
                addCategory_DarkTeam(str2);
                return;
            case 5:
                addCategory_GodsTeam(str2);
                return;
            default:
                return;
        }
    }

    private void addSeekBar(String str2, int i, int i2, InterfaceInt interfaceInt) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSeekBar_PSTeam(str2, i, i2, interfaceInt);
                return;
            case 1:
                addSeekBar_Sakura(str2, i, i2, interfaceInt);
                return;
            case 2:
                addSeekBar_FFH4X(str2, i, i2, interfaceInt);
                return;
            case 3:
                addSeekBar_acecheats(str2, i, i2, interfaceInt);
                return;
            case 4:
                addSeekBar_DarkTeam(str2, i, i2, interfaceInt);
                return;
            case 5:
                addSeekBar_GodsTeam(str2, i, i2, interfaceInt);
                return;
            default:
                return;
        }
    }

    private void addSeekBar2(String str2, int i, int i2, InterfaceInt interfaceInt) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSeekBar2_PSTeam(str2, i, i2, interfaceInt);
                return;
            case 1:
                addSeekBar2_Sakura(str2, i, i2, interfaceInt);
                return;
            case 2:
                addSeekBar2_FFH4X(str2, i, i2, interfaceInt);
                return;
            case 3:
                addSeekBar2_acecheats(str2, i, i2, interfaceInt);
                return;
            case 4:
                addSeekBar2_DarkTeam(str2, i, i2, interfaceInt);
                return;
            case 5:
                addSeekBar2_GodsTeam(str2, i, i2, interfaceInt);
                return;
            default:
                return;
        }
    }

    private void addSeekBarColor(String str2, int i, int i2, InterfaceInt interfaceInt) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSeekBarColor_PSTeam(str2, i, i2, interfaceInt);
                return;
            case 1:
                addSeekBarColor_Sakura(str2, i, i2, interfaceInt);
                return;
            case 2:
                addSeekBarColor_FFH4X(str2, i, i2, interfaceInt);
                return;
            case 3:
                addSeekBarColor_acecheats(str2, i, i2, interfaceInt);
                return;
            case 4:
                addSeekBarColor_DarkTeam(str2, i, i2, interfaceInt);
                return;
            case 5:
                addSeekBarColor_GodsTeam(str2, i, i2, interfaceInt);
                return;
            default:
                return;
        }
    }

    private void addSeekBarFov(String str2, int i, int i2, InterfaceInt interfaceInt) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSeekBarFov_PSTeam(str2, i, i2, interfaceInt);
                return;
            case 1:
                addSeekBarFov_Sakura(str2, i, i2, interfaceInt);
                return;
            case 2:
                addSeekBarFov_FFH4X(str2, i, i2, interfaceInt);
                return;
            case 3:
                addSeekBarFov_acecheats(str2, i, i2, interfaceInt);
                return;
            case 4:
                addSeekBarFov_DarkTeam(str2, i, i2, interfaceInt);
                return;
            case 5:
                addSeekBarFov_GodsTeam(str2, i, i2, interfaceInt);
                return;
            default:
                return;
        }
    }

    private void addSeekBarSpot(String str2, int i, int i2, InterfaceInt interfaceInt) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSeekBarSpot_PSTeam(str2, i, i2, interfaceInt);
                return;
            case 1:
                addSeekBarSpot_Sakura(str2, i, i2, interfaceInt);
                return;
            case 2:
                addSeekBarSpot_FFH4X(str2, i, i2, interfaceInt);
                return;
            case 3:
                addSeekBarSpot_acecheats(str2, i, i2, interfaceInt);
                return;
            case 4:
                addSeekBarSpot_DarkTeam(str2, i, i2, interfaceInt);
                return;
            case 5:
                addSeekBarSpot_GodsTeam(str2, i, i2, interfaceInt);
                return;
            default:
                return;
        }
    }

    private void addSwitch(String str2, InterfaceBool interfaceBool) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                addSwitch_PSTeam(str2, interfaceBool);
                return;
            case 1:
                addSwitch_Sakura(str2, interfaceBool);
                return;
            case 2:
                addSwitch_FFH4X(str2, interfaceBool);
                return;
            case 3:
                addSwitch_acecheats(str2, interfaceBool);
                return;
            case 4:
                addSwitch_DarkTeam(str2, interfaceBool);
                return;
            case 5:
                addSwitch_GodsTeam(str2, interfaceBool);
                return;
            default:
                return;
        }
    }

    public static int dp(int i, Context context) {
        selectedMenu = MainActivity.getSelectedMenuId(context);
        switch (selectedMenu) {
            case 0:
                return dp_PSTeam(i, context);
            case 1:
                return dp_Sakura(i, context);
            case 2:
                return dp_FFH4X(i, context);
            case 3:
                return dp_acecheats(i, context);
            case 4:
                return dp_DarkTeam(i, context);
            case 5:
                return dp_GodsTeam(i, context);
            default:
                throw new RuntimeException("unknown menu");
        }
    }

    private void initMenuButton(View view, View view2) {
        selectedMenu = MainActivity.getSelectedMenuId(this);
        switch (selectedMenu) {
            case 0:
                initMenuButton_PSTeam(view, view2);
                return;
            case 1:
                initMenuButton_Sakura(view, view2);
                return;
            case 2:
            default:
                return;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        ADRTLogCatReader.onContext(this, "com.aide.ui.crustacean");
        super.onCreate();
        selectedMenu = MainActivity.getSelectedMenuId(this);
        if (selectedMenu == 2) {
            TITLE = "<font face=>PK Modder<font>";
        } else if (selectedMenu == 5) {
            TITLE = "GodsTeam Safe";
        } else if (selectedMenu == 4) {
            TITLE = "DarkTeam Plus";
        } else if (selectedMenu == 3) {
            TITLE = "<font face=>acecheats New Mods V9<font>";
        } else {
            TITLE = "<font face=>PK<font>";
        }
        switch (selectedMenu) {
            case 1:
                onCreate_Sakura();
                return;
            case 2:
                onCreate_FFH4X();
                return;
            case 3:
                onCreate_acecheats();
                return;
            case 4:
                onCreate_DarkTeam();
                return;
            case 5:
                onCreate_GodsTeam();
                return;
            default:
                onCreate_PSTeam();
                return;
        }
    }
}
