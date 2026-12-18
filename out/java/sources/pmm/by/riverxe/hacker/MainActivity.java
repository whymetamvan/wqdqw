package pmm.by.riverxe.hacker;

import adrt.ADRTLogCatReader;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.MetricAffectingSpan;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes.dex */
public class MainActivity extends Activity {
    public static final String KEY_MENU;
    public static final int MENU_DarkTeam = 4;
    public static final int MENU_FFH4X = 2;
    public static final int MENU_GodsTeam = 5;
    public static final int MENU_PSTEAM = 0;
    public static final int MENU_SAKURA = 1;
    public static final int MENU_acecheats = 3;
    public static final String PREFS_NAME;
    private static int selectedMenu;
    private View fullscreenView;
    private WindowManager windowManager;
    private boolean dialogShown = false;
    private boolean permissionGuideShown = false;
    private boolean permissionGuideAcknowledged = false;
    private boolean backgroundGuideShown = false;
    private boolean backgroundGuideAcknowledged = false;
    private boolean opened = false;

    static /* synthetic */ String access$1000009() {
        return getNativeString010();
    }

    static /* synthetic */ String access$1000010() {
        return getNativeString011();
    }

    static /* synthetic */ String access$1000018() {
        return getNativeString019();
    }

    static /* synthetic */ String access$1000059() {
        return getNativeString070();
    }

    static /* synthetic */ String access$1000060() {
        return getNativeString071();
    }

    static /* synthetic */ String access$1000061() {
        return getNativeString072();
    }

    static /* synthetic */ String access$1000062() {
        return getNativeString073();
    }

    static /* synthetic */ String access$1000063() {
        return getNativeString074();
    }

    static /* synthetic */ String access$1000064() {
        return getNativeString075();
    }

    static /* synthetic */ String access$1000065() {
        return getNativeString076();
    }

    static /* synthetic */ String access$1000066() {
        return getNativeString077();
    }

    static /* synthetic */ String access$1000091() {
        return getNativeString113();
    }

    static /* synthetic */ String access$1000092() {
        return getNativeString114();
    }

    static /* synthetic */ String access$1000093() {
        return getNativeString115();
    }

    static /* synthetic */ String access$1000094() {
        return getNativeString116();
    }

    static /* synthetic */ String access$1000095() {
        return getNativeString117();
    }

    static /* synthetic */ String access$1000096() {
        return getNativeString118();
    }

    static /* synthetic */ String access$1000097() {
        return getNativeString119();
    }

    static /* synthetic */ String access$1000098() {
        return getNativeString120();
    }

    static /* synthetic */ String access$1000120() {
        return getNativeString157();
    }

    static /* synthetic */ String access$1000121() {
        return getNativeString158();
    }

    static /* synthetic */ String access$1000122() {
        return getNativeString159();
    }

    static /* synthetic */ String access$1000123() {
        return getNativeString160();
    }

    static /* synthetic */ String access$1000124() {
        return getNativeString161();
    }

    static /* synthetic */ String access$1000125() {
        return getNativeString162();
    }

    static /* synthetic */ String access$1000126() {
        return getNativeString163();
    }

    static /* synthetic */ String access$1000127() {
        return getNativeString164();
    }

    static /* synthetic */ String access$1000148() {
        return getNativeString198();
    }

    static /* synthetic */ String access$1000149() {
        return getNativeString199();
    }

    static /* synthetic */ String access$1000150() {
        return getNativeString200();
    }

    static /* synthetic */ String access$1000151() {
        return getNativeString201();
    }

    static /* synthetic */ String access$1000152() {
        return getNativeString202();
    }

    static /* synthetic */ String access$1000153() {
        return getNativeString203();
    }

    static /* synthetic */ String access$1000154() {
        return getNativeString204();
    }

    static /* synthetic */ String access$1000155() {
        return getNativeString205();
    }

    static /* synthetic */ String access$1000169() {
        return getNativeString220();
    }

    static /* synthetic */ String access$1000171() {
        return getNativeString222();
    }

    static /* synthetic */ String access$1000172() {
        return getNativeString223();
    }

    static /* synthetic */ String access$1000173() {
        return getNativeString224();
    }

    static /* synthetic */ String access$1000174() {
        return getNativeString225();
    }

    static /* synthetic */ String access$1000180() {
        return getNativeString231();
    }

    static /* synthetic */ String access$1000181() {
        return getNativeString232();
    }

    private static native String getNativeString001();

    private static native String getNativeString002();

    private static native String getNativeString003();

    private static native String getNativeString004();

    private static native String getNativeString005();

    private static native String getNativeString006();

    private static native String getNativeString007();

    private static native String getNativeString008();

    private static native String getNativeString009();

    private static native String getNativeString010();

    private static native String getNativeString011();

    private static native String getNativeString012();

    private static native String getNativeString013();

    private static native String getNativeString014();

    private static native String getNativeString015();

    private static native String getNativeString016();

    private static native String getNativeString017();

    private static native String getNativeString018();

    private static native String getNativeString019();

    private static native String getNativeString020();

    private static native String getNativeString021();

    private static native String getNativeString022();

    private static native String getNativeString023();

    private static native String getNativeString024();

    private static native String getNativeString025();

    private static native String getNativeString026();

    private static native String getNativeString027();

    private static native String getNativeString028();

    private static native String getNativeString029();

    private static native String getNativeString030();

    private static native String getNativeString031();

    private static native String getNativeString032();

    private static native String getNativeString033();

    private static native String getNativeString034();

    private static native String getNativeString035();

    private static native String getNativeString036();

    private static native String getNativeString037();

    private static native String getNativeString038();

    private static native String getNativeString039();

    private static native String getNativeString040();

    private static native String getNativeString041();

    private static native String getNativeString042();

    private static native String getNativeString044();

    private static native String getNativeString046();

    private static native String getNativeString047();

    private static native String getNativeString049();

    private static native String getNativeString050();

    private static native String getNativeString052();

    private static native String getNativeString054();

    private static native String getNativeString055();

    private static native String getNativeString057();

    private static native String getNativeString059();

    private static native String getNativeString061();

    private static native String getNativeString062();

    private static native String getNativeString063();

    private static native String getNativeString064();

    private static native String getNativeString065();

    private static native String getNativeString066();

    private static native String getNativeString067();

    private static native String getNativeString070();

    private static native String getNativeString071();

    private static native String getNativeString072();

    private static native String getNativeString073();

    private static native String getNativeString074();

    private static native String getNativeString075();

    private static native String getNativeString076();

    private static native String getNativeString077();

    private static native String getNativeString078();

    private static native String getNativeString079();

    private static native String getNativeString080();

    private static native String getNativeString081();

    private static native String getNativeString082();

    private static native String getNativeString083();

    private static native String getNativeString084();

    private static native String getNativeString087();

    private static native String getNativeString089();

    private static native String getNativeString090();

    private static native String getNativeString092();

    private static native String getNativeString093();

    private static native String getNativeString095();

    private static native String getNativeString097();

    private static native String getNativeString098();

    private static native String getNativeString100();

    private static native String getNativeString102();

    private static native String getNativeString104();

    private static native String getNativeString105();

    private static native String getNativeString106();

    private static native String getNativeString107();

    private static native String getNativeString108();

    private static native String getNativeString109();

    private static native String getNativeString110();

    private static native String getNativeString113();

    private static native String getNativeString114();

    private static native String getNativeString115();

    private static native String getNativeString116();

    private static native String getNativeString117();

    private static native String getNativeString118();

    private static native String getNativeString119();

    private static native String getNativeString120();

    private static native String getNativeString121();

    private static native String getNativeString122();

    private static native String getNativeString123();

    private static native String getNativeString124();

    private static native String getNativeString125();

    private static native String getNativeString126();

    private static native String getNativeString127();

    private static native String getNativeString130();

    private static native String getNativeString131();

    private static native String getNativeString134();

    private static native String getNativeString135();

    private static native String getNativeString141();

    private static native String getNativeString142();

    private static native String getNativeString147();

    private static native String getNativeString149();

    private static native String getNativeString151();

    private static native String getNativeString152();

    private static native String getNativeString153();

    private static native String getNativeString154();

    private static native String getNativeString155();

    private static native String getNativeString156();

    private static native String getNativeString157();

    private static native String getNativeString158();

    private static native String getNativeString159();

    private static native String getNativeString160();

    private static native String getNativeString161();

    private static native String getNativeString162();

    private static native String getNativeString163();

    private static native String getNativeString164();

    private static native String getNativeString165();

    private static native String getNativeString166();

    private static native String getNativeString167();

    private static native String getNativeString168();

    private static native String getNativeString169();

    private static native String getNativeString170();

    private static native String getNativeString171();

    private static native String getNativeString173();

    private static native String getNativeString174();

    private static native String getNativeString178();

    private static native String getNativeString179();

    private static native String getNativeString184();

    private static native String getNativeString186();

    private static native String getNativeString187();

    private static native String getNativeString188();

    private static native String getNativeString189();

    private static native String getNativeString190();

    private static native String getNativeString191();

    private static native String getNativeString192();

    private static native String getNativeString195();

    private static native String getNativeString198();

    private static native String getNativeString199();

    private static native String getNativeString200();

    private static native String getNativeString201();

    private static native String getNativeString202();

    private static native String getNativeString203();

    private static native String getNativeString204();

    private static native String getNativeString205();

    private static native String getNativeString206();

    private static native String getNativeString207();

    private static native String getNativeString208();

    private static native String getNativeString209();

    private static native String getNativeString210();

    private static native String getNativeString211();

    private static native String getNativeString212();

    private static native String getNativeString214();

    private static native String getNativeString215();

    private static native String getNativeString216();

    private static native String getNativeString217();

    private static native String getNativeString218();

    private static native String getNativeString219();

    private static native String getNativeString220();

    private static native String getNativeString221();

    private static native String getNativeString222();

    private static native String getNativeString223();

    private static native String getNativeString224();

    private static native String getNativeString225();

    private static native String getNativeString226();

    private static native String getNativeString227();

    private static native String getNativeString228();

    private static native String getNativeString229();

    private static native String getNativeString230();

    private static native String getNativeString231();

    private static native String getNativeString232();

    private static native String getNativeString233();

    private static native String getNativeString234();

    private static native String getNativeString235();

    public native String icon4();

    public native String icon7();

    static {
        System.loadLibrary("RIVERXE");
        PREFS_NAME = getNativeString001();
        KEY_MENU = getNativeString002();
        selectedMenu = 0;
    }

    public static int getSelectedMenuId(Context context) {
        if (context != null) {
            try {
                selectedMenu = context.getSharedPreferences(PREFS_NAME, 0).getInt(KEY_MENU, selectedMenu);
            } catch (Exception e) {
            }
        }
        return selectedMenu;
    }

    private static int currentMenu() {
        return selectedMenu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSelectedMenu(int i) {
        selectedMenu = i;
        try {
            getSharedPreferences(PREFS_NAME, 0).edit().putInt(KEY_MENU, i).apply();
        } catch (Exception e) {
        }
    }

    private View makeMenuRow(String str, int i, int i2, int i3, int i4, Dialog dialog, int i5, int i6, float f) {
        FrameLayout frameLayout = new FrameLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (f * 0.135f));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (f * 0.022f);
        frameLayout.setLayoutParams(layoutParams);
        GlowBorderDrawable glowBorderDrawable = new GlowBorderDrawable();
        glowBorderDrawable.setColors(new int[]{i, i2});
        glowBorderDrawable.setCornerRadius(f * 0.04f);
        glowBorderDrawable.setStroke(Math.max(2, (int) (f * 1.0E-4f)), -1);
        frameLayout.setBackground(glowBorderDrawable);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        int i7 = (int) (f * 0.11f);
        int max = Math.max(2, (int) (f * 0.005f));
        ImageView imageView = new ImageView(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i7, i7);
        layoutParams2.gravity = 8388627;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) (f * 0.02f);
        imageView.setLayoutParams(layoutParams2);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setPadding(max, max, max, max);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-16382452);
        gradientDrawable.setStroke(Math.max(2, (int) (f * 0.004f)), i3);
        imageView.setBackground(gradientDrawable);
        imageView.setImageBitmap(menuIconBitmap(i6, i7 - (max * 2)));
        frameLayout.addView(imageView);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(0, f * 0.045f);
        textView.setGravity(17);
        textView.setShadowLayer(f * 0.01f, 0.0f, 0.0f, 1728053247);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(getNativeString003());
        textView2.setTextColor(i4);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setTextSize(0, f * 0.046f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388629);
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = (int) (f * 0.03f);
        textView2.setLayoutParams(layoutParams3);
        frameLayout.addView(textView2);
        frameLayout.setOnClickListener(new View.OnClickListener(this, i5, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000000
            private final MainActivity this$0;
            private final Dialog val$dialog;
            private final int val$menuId;

            {
                this.this$0 = this;
                this.val$menuId = i5;
                this.val$dialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.this$0.saveSelectedMenu(this.val$menuId);
                if (this.val$dialog != null) {
                    try {
                        this.val$dialog.dismiss();
                    } catch (Exception e) {
                    }
                }
                this.this$0.dismissHomePage();
                this.this$0.showAvisoDialog();
            }
        });
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissHomePage() {
        try {
            if (this.windowManager != null && this.fullscreenView != null) {
                this.windowManager.removeView(this.fullscreenView);
            }
        } catch (Exception e) {
        }
        this.fullscreenView = (View) null;
        this.dialogShown = false;
    }

    private Bitmap menuIconBitmap(int i, int i2) {
        String Icon9;
        if (i == 0) {
            Icon9 = Loader.Icon();
        } else if (i == 1) {
            Icon9 = Loader.Icon1();
        } else if (i == 2) {
            Icon9 = Loader.Icon5();
        } else if (i == 3) {
            Icon9 = Loader.Icon7();
        } else if (i == 4) {
            Icon9 = Loader.Icon8();
        } else {
            Icon9 = Loader.Icon9();
        }
        byte[] decode = Base64.decode(Icon9, 0);
        return circleCrop(BitmapFactory.decodeByteArray(decode, 0, decode.length), i2);
    }

    private Bitmap circleCrop(Bitmap bitmap, int i) {
        if (bitmap == null || i <= 0) {
            return bitmap;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(1);
            BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            float max = Math.max(i / bitmap.getWidth(), i / bitmap.getHeight());
            Matrix matrix = new Matrix();
            matrix.setScale(max, max);
            matrix.postTranslate((i - (bitmap.getWidth() * max)) / 2.0f, (i - (bitmap.getHeight() * max)) / 2.0f);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            canvas.drawCircle(i / 2.0f, i / 2.0f, i / 2.0f, paint);
            return createBitmap;
        } catch (Throwable th) {
            return bitmap;
        }
    }

    private Bitmap powerIcon(int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(i2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(i * 0.105f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawArc(new RectF(i * 0.09f, i * 0.11f, i * 0.91f, i * 0.93f), -55.0f, 290.0f, false, paint);
        canvas.drawLine(i * 0.5f, i * 0.04f, i * 0.5f, i * 0.46f, paint);
        return createBitmap;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        ADRTLogCatReader.onContext(this, "com.aide.ui.crustacean");
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-1);
        setContentView(frameLayout);
        showRequiredPermissionStep();
    }

    private void showRequiredPermissionStep() {
        if (!isFinishing()) {
            if (!(Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this))) {
                if (!this.permissionGuideShown) {
                    this.permissionGuideShown = true;
                    new AlertDialog.Builder(this).setTitle(getNativeString004()).setMessage(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(getNativeString005()).append(getNativeString006()).toString()).append(getNativeString007()).toString()).append(getNativeString008()).toString()).setCancelable(false).setPositiveButton(getNativeString009(), new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000001
                        private final MainActivity this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            this.this$0.permissionGuideAcknowledged = true;
                            try {
                                this.this$0.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(new StringBuffer().append(MainActivity.access$1000009()).append(this.this$0.getPackageName()).toString())));
                            } catch (Exception e) {
                                try {
                                    this.this$0.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(new StringBuffer().append(MainActivity.access$1000010()).append(this.this$0.getPackageName()).toString())));
                                } catch (Exception e2) {
                                }
                            }
                        }
                    }).setNegativeButton(getNativeString012(), new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000002
                        private final MainActivity this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            this.this$0.permissionGuideAcknowledged = false;
                        }
                    }).show();
                    return;
                }
                return;
            }
            this.permissionGuideAcknowledged = true;
            showBackgroundActivityGuide();
        }
    }

    private void showBackgroundActivityGuide() {
        if (!isFinishing() && !this.backgroundGuideShown && !this.backgroundGuideAcknowledged) {
            this.backgroundGuideShown = true;
            new AlertDialog.Builder(this).setTitle(getNativeString013()).setMessage(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(getNativeString014()).append(getNativeString015()).toString()).append(getNativeString016()).toString()).append(getNativeString017()).toString()).setCancelable(false).setPositiveButton(getNativeString018(), new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000003
                private final MainActivity this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    this.this$0.backgroundGuideAcknowledged = true;
                    try {
                        this.this$0.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(new StringBuffer().append(MainActivity.access$1000018()).append(this.this$0.getPackageName()).toString())));
                    } catch (Exception e) {
                        this.this$0.showHomeIfPermissionGranted();
                    }
                }
            }).setNegativeButton(getNativeString020(), new DialogInterface.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000004
                private final MainActivity this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    this.this$0.backgroundGuideAcknowledged = true;
                    this.this$0.showHomeIfPermissionGranted();
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHomeIfPermissionGranted() {
        String icon4;
        if (!(Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this)) || this.fullscreenView != null || isFinishing() || (icon4 = icon4()) == null || icon4.isEmpty()) {
            return;
        }
        showFullscreenImage(icon4);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.windowManager != null && this.fullscreenView != null) {
            this.windowManager.removeView(this.fullscreenView);
            this.fullscreenView = (View) null;
        }
        this.dialogShown = false;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.windowManager != null && this.fullscreenView != null) {
            this.windowManager.removeView(this.fullscreenView);
            this.fullscreenView = (View) null;
        }
        this.dialogShown = false;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.fullscreenView == null) {
            if (!(Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this))) {
                this.permissionGuideShown = false;
                showRequiredPermissionStep();
                return;
            }
            if (!this.backgroundGuideAcknowledged) {
                showBackgroundActivityGuide();
                return;
            }
            if (!this.dialogShown) {
                this.dialogShown = true;
                String icon4 = icon4();
                if (icon4 == null || icon4.isEmpty()) {
                    this.dialogShown = false;
                } else {
                    showFullscreenImage(icon4);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class SakuraView extends View {
        ArrayList<Dot> dots;
        Paint p;
        Random r;
        private final MainActivity this$0;

        public SakuraView(MainActivity mainActivity, Context context) {
            super(context);
            this.this$0 = mainActivity;
            this.p = new Paint(1);
            this.r = new Random();
            this.dots = new ArrayList<>();
            for (int i = 0; i < 100; i++) {
                this.dots.add(new Dot(this));
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            for (Dot dot : this.dots) {
                this.p.setColor(-1);
                canvas.drawCircle(dot.x, dot.y, dot.size, this.p);
                dot.y += dot.speed;
                dot.x = (float) (dot.x + (Math.sin(dot.wave) * dot.swing));
                dot.wave += 0.025f;
                if (dot.y > getHeight() + dot.size) {
                    dot.y = -dot.size;
                    dot.x = this.r.nextInt(Math.max(1, getWidth()));
                }
            }
            postInvalidateDelayed(16);
        }

        /* loaded from: classes.dex */
        class Dot {
            float size;
            float speed;
            float swing;
            private final SakuraView this$0;
            float wave;
            float x;
            float y;

            Dot(SakuraView sakuraView) {
                this.this$0 = sakuraView;
                this.x = this.this$0.r.nextInt(1080);
                this.y = this.this$0.r.nextInt(2200);
                this.size = 3 + (this.this$0.r.nextFloat() * 9);
                this.speed = 10 + (this.this$0.r.nextFloat() * 4);
                this.swing = 1.2f + (this.this$0.r.nextFloat() * 1.6f);
                this.wave = this.this$0.r.nextFloat() * 6.28f;
            }
        }
    }

    private void showFullscreenImage(String str) {
        Bitmap decodeByteArray;
        try {
            byte[] decode = Base64.decode(str, 0);
            decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (decodeByteArray != null) {
            this.windowManager = (WindowManager) getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.widthPixels;
            float f2 = displayMetrics.heightPixels;
            float f3 = f * 0.84f;
            ImageView imageView = new ImageView(this);
            imageView.setImageBitmap(decodeByteArray);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setFitsSystemWindows(false);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setPadding((int) (f * 0.03f), (int) (f2 * 0.01f), (int) (f * 0.03f), (int) (f2 * 0.01f));
            ScrollView scrollView = new ScrollView(this);
            scrollView.setFillViewport(false);
            scrollView.setVerticalScrollBarEnabled(false);
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(1);
            String[] strArr = {getNativeString021(), getNativeString022(), getNativeString023()};
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(1);
            linearLayout3.setGravity(17);
            linearLayout3.setPadding(0, (int) (f * 0.01f), 0, (int) (f * 0.025f));
            for (int i = 0; i < strArr.length; i++) {
                TextView textView = new TextView(this);
                textView.setText(strArr[i]);
                if (i == 0) {
                    textView.setTextSize(0, f3 * 0.048f);
                    textView.setTextColor(-2039568);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                } else {
                    textView.setTextSize(0, f3 * 0.038f);
                    textView.setTextColor(-2039568);
                }
                textView.setGravity(17);
                textView.setPadding(0, (int) (f * 0.008f), 0, 0);
                linearLayout3.addView(textView);
            }
            linearLayout2.addView(linearLayout3);
            linearLayout2.addView(makeLink_Home(getNativeString024(), getNativeString025(), f3));
            linearLayout2.addView(makeLink_Home(getNativeString026(), getNativeString027(), f3));
            linearLayout2.addView(makeLink_Home(getNativeString028(), getNativeString029(), f3));
            linearLayout2.addView(makeLink_Home(getNativeString030(), getNativeString031(), f3));
            linearLayout2.addView(makeLink_Home(getNativeString032(), getNativeString033(), f3));
            linearLayout2.addView(makeLink_Home(getNativeString234(), getNativeString235(), f3));
            scrollView.addView(linearLayout2);
            linearLayout.addView(scrollView);
            View view = new View(this);
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (f2 * 0.1f)));
            linearLayout.addView(view);
            TextView textView2 = new TextView(this);
            textView2.setText(getNativeString034());
            textView2.setTextSize(0, f3 * 0.062f);
            textView2.setTextColor(-1);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            textView2.setGravity(17);
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(17);
            linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout4.addView(textView2);
            linearLayout.addView(linearLayout4);
            TextView textView3 = new TextView(this);
            textView3.setText(getNativeString035());
            textView3.setTextColor(-4671288);
            textView3.setTextSize(0, f3 * 0.04f);
            textView3.setGravity(17);
            textView3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            textView3.setPadding(0, 0, 0, (int) (f3 * 0.04f));
            linearLayout.addView(textView3);
            linearLayout.addView(makeMenuRow(getNativeString036(), -14013910, -11908534, -8750470, -2039584, (Dialog) null, 0, 0, f3));
            linearLayout.addView(makeMenuRow(getNativeString037(), -14013910, -11908534, -8750470, -2039584, (Dialog) null, 1, 1, f3));
            linearLayout.addView(makeMenuRow(getNativeString038(), -14013910, -11908534, -8750470, -2039584, (Dialog) null, 2, 2, f3));
            linearLayout.addView(makeMenuRow(getNativeString039(), -14013910, -11908534, -8750470, -2039584, (Dialog) null, 3, 3, f3));
            linearLayout.addView(makeMenuRow(getNativeString226(), -14013910, -11908534, -8750470, -2039584, (Dialog) null, 4, 4, f3));
            ScrollView scrollView2 = new ScrollView(this);
            scrollView2.setFillViewport(true);
            scrollView2.addView(linearLayout);
            frameLayout.addView(scrollView2, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(new SakuraView(this, this), new FrameLayout.LayoutParams(-1, -1));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2002;
            }
            ((ViewGroup.LayoutParams) layoutParams).width = -1;
            ((ViewGroup.LayoutParams) layoutParams).height = -1;
            layoutParams.format = -2;
            layoutParams.flags = 776;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 3;
            }
            this.windowManager.addView(frameLayout, layoutParams);
            this.fullscreenView = frameLayout;
        }
    }

    private TextView makeLink_Home(String str, String str2, float f) {
        TextView textView = new TextView(this);
        String stringBuffer = new StringBuffer().append(new StringBuffer().append(str).append(getNativeString040()).toString()).append(str2).toString();
        int length = str.length();
        textView.setTextSize(0, f * 0.038f);
        textView.setPadding(0, (int) (f * 0.012f), 0, (int) (f * 0.022f));
        textView.setGravity(1);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        Handler handler = new Handler();
        textView.post(new Runnable(this, handler, new AnonymousClass100000006(this, textView, handler, stringBuffer, new float[]{0.0f}, new int[]{-16777216, -1, -16777216}, new float[]{0.0f, 0.5f, 1.0f}, length, new float[]{0.0f}, new int[]{-7130134, -1292135, -13058568, -1, -14326805, -15681151}, new float[]{0.0f, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f}, str2)) { // from class: pmm.by.riverxe.hacker.MainActivity.100000007
            private final MainActivity this$0;
            private final Runnable val$glowRunnable;
            private final Handler val$handler;

            {
                this.this$0 = this;
                this.val$handler = handler;
                this.val$glowRunnable = r10;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.val$handler.post(this.val$glowRunnable);
            }
        });
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: pmm.by.riverxe.hacker.MainActivity$100000006, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass100000006 implements Runnable {
        private final MainActivity this$0;
        private final String val$fullText;
        private final Handler val$handler;
        private final int[] val$linkColors;
        private final float[] val$linkOffset;
        private final float[] val$linkStops;
        private final int[] val$titleColors;
        private final int val$titleLen;
        private final float[] val$titleOffset;
        private final float[] val$titleStops;
        private final TextView val$tv;
        private final String val$url;

        AnonymousClass100000006(MainActivity mainActivity, TextView textView, Handler handler, String str, float[] fArr, int[] iArr, float[] fArr2, int i, float[] fArr3, int[] iArr2, float[] fArr4, String str2) {
            this.this$0 = mainActivity;
            this.val$tv = textView;
            this.val$handler = handler;
            this.val$fullText = str;
            this.val$titleOffset = fArr;
            this.val$titleColors = iArr;
            this.val$titleStops = fArr2;
            this.val$titleLen = i;
            this.val$linkOffset = fArr3;
            this.val$linkColors = iArr2;
            this.val$linkStops = fArr4;
            this.val$url = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.val$tv.getWidth() <= 0) {
                this.val$handler.postDelayed(this, 100);
                return;
            }
            SpannableString spannableString = new SpannableString(this.val$fullText);
            spannableString.setSpan(new CustomShaderSpan(new LinearGradient((-this.val$tv.getWidth()) + this.val$titleOffset[0], 0, this.val$tv.getWidth() + this.val$titleOffset[0], 0, this.val$titleColors, this.val$titleStops, Shader.TileMode.CLAMP)), 0, this.val$titleLen, 33);
            spannableString.setSpan(new CustomShaderSpan(new LinearGradient((-this.val$tv.getWidth()) + this.val$linkOffset[0], 0, this.val$tv.getWidth() + this.val$linkOffset[0], 0, this.val$linkColors, this.val$linkStops, Shader.TileMode.CLAMP)), this.val$titleLen + 1, this.val$fullText.length(), 33);
            spannableString.setSpan(new ClickableSpan(this, this.val$url) { // from class: pmm.by.riverxe.hacker.MainActivity.100000006.100000005
                private final AnonymousClass100000006 this$0;
                private final String val$url;

                {
                    this.this$0 = this;
                    this.val$url = r8;
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(this.val$url));
                    this.this$0.this$0.startActivity(intent);
                }
            }, this.val$titleLen + 1, this.val$fullText.length(), 33);
            this.val$tv.setText(spannableString);
            float[] fArr = this.val$titleOffset;
            fArr[0] = fArr[0] + (this.val$tv.getWidth() * 0.01f);
            float[] fArr2 = this.val$linkOffset;
            fArr2[0] = fArr2[0] + (this.val$tv.getWidth() * 0.05f);
            if (this.val$titleOffset[0] > this.val$tv.getWidth() * 2.0f) {
                this.val$titleOffset[0] = 0.0f;
            }
            if (this.val$linkOffset[0] > this.val$tv.getWidth() * 3.0f) {
                this.val$linkOffset[0] = 0.0f;
            }
            this.val$tv.invalidate();
            this.val$handler.postDelayed(this, 15);
        }
    }

    /* loaded from: classes.dex */
    static class CustomShaderSpan extends MetricAffectingSpan {
        private final LinearGradient shader;

        CustomShaderSpan(LinearGradient linearGradient) {
            this.shader = linearGradient;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.shader);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.setShader(this.shader);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class GlowBorderDrawable extends GradientDrawable {
        private float cornerRadius = 24.0f;
        private final int[] glowColors = {16777215, -1, -15374912};
        private final float[] stops = {0.0f, 0.5f, 1.0f};
        private float offset = 0.0f;
        private final Handler handler = new Handler();
        private final Runnable runnable = new Runnable(this) { // from class: pmm.by.riverxe.hacker.MainActivity.GlowBorderDrawable.100000008
            private final GlowBorderDrawable this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.offset += 0.01f;
                if (this.this$0.offset > 100.0f) {
                    this.this$0.offset = 0.0f;
                }
                this.this$0.invalidateSelf();
                this.this$0.handler.postDelayed(this, 40);
            }
        };

        @Override // android.graphics.drawable.GradientDrawable
        public void setCornerRadius(float f) {
            super.setCornerRadius(f);
            this.cornerRadius = f;
        }

        GlowBorderDrawable() {
            setStroke(6, 0);
            setCornerRadius(24.0f);
            this.handler.post(this.runnable);
        }

        @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            if (bounds.width() <= 0 || bounds.height() <= 0) {
                super.draw(canvas);
                return;
            }
            SweepGradient sweepGradient = new SweepGradient(bounds.centerX(), bounds.centerY(), this.glowColors, this.stops);
            Matrix matrix = new Matrix();
            matrix.setRotate(this.offset * 360, bounds.centerX(), bounds.centerY());
            sweepGradient.setLocalMatrix(matrix);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(6.0f);
            paint.setShader(sweepGradient);
            paint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
            super.draw(canvas);
            canvas.drawRoundRect(bounds.left + 4.0f, bounds.top + 4.0f, bounds.right - 4.0f, bounds.bottom - 4.0f, this.cornerRadius, this.cornerRadius, paint);
        }
    }

    private void openYoutube() {
        if (!this.opened) {
            this.opened = true;
            String nativeString041 = getNativeString041();
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(nativeString041));
                intent.setPackage(getNativeString042());
                startActivity(intent);
            } catch (Exception e) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(nativeString041)));
            }
        }
    }

    private void addSpace(LinearLayout linearLayout, int i) {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        linearLayout.addView(view);
    }

    private void showLoginDialog_PSTeam() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#2b2b2b"));
        linearLayout.setBackground(gradientDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 190));
        TextView textView = new TextView(this);
        textView.setText(getNativeString044());
        textView.setTextColor(Color.parseColor("#FF08BBFF"));
        textView.setTextSize(0, 50);
        textView.setTypeface(Typeface.create(getNativeString046(), 0));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        TextView textView2 = new TextView(this);
        textView2.setText(getNativeString047());
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setTextSize(0, 40);
        textView2.setTypeface((Typeface) null, 1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FF08BBFF"));
        gradientDrawable2.setCornerRadius(0);
        textView2.setBackground(gradientDrawable2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(80, 80);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        relativeLayout.addView(textView2, layoutParams2);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000009
            private final MainActivity this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                System.exit(0);
            }
        });
        linearLayout.addView(relativeLayout);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(40, 20, 40, 40);
        EditText editText = new EditText(this);
        editText.setHint(getNativeString049());
        editText.setText(getNativeString050());
        editText.setTextColor(-1);
        editText.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText.setBackground((Drawable) null);
        editText.setTypeface(Typeface.createFromAsset(getAssets(), getNativeString052()));
        editText.setTextSize(0, 35);
        linearLayout2.addView(editText);
        editText.setPadding(0, 16, 0, 6);
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#121212"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout2.addView(view);
        addSpace(linearLayout2, 60);
        EditText editText2 = new EditText(this);
        editText2.setHint(getNativeString054());
        editText2.setText(getNativeString055());
        editText2.setTextColor(-1);
        editText2.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText2.setBackground((Drawable) null);
        editText2.setInputType(1);
        editText2.setTypeface(Typeface.createFromAsset(getAssets(), getNativeString057()));
        editText2.setTextSize(0, 35);
        linearLayout2.addView(editText2);
        editText2.setPadding(0, 16, 0, 6);
        View view2 = new View(this);
        view2.setBackgroundColor(Color.parseColor("#121212"));
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout2.addView(view2);
        addSpace(linearLayout2, 20);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        CheckBox checkBox = new CheckBox(this);
        checkBox.setScaleX(0.9f);
        checkBox.setScaleY(0.9f);
        checkBox.setButtonTintList(ColorStateList.valueOf(-16777216));
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString059());
        textView3.setTextColor(Color.parseColor("#FF08BBFF"));
        textView3.setTextSize(0, 30);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = 0;
        linearLayout3.addView(checkBox);
        linearLayout3.addView(textView3, layoutParams3);
        linearLayout2.addView(linearLayout3);
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString061(), 0);
        if (sharedPreferences.getBoolean(getNativeString062(), false)) {
            editText.setText(sharedPreferences.getString(getNativeString063(), getNativeString064()));
            editText2.setText(sharedPreferences.getString(getNativeString065(), getNativeString066()));
            checkBox.setChecked(true);
        }
        addSpace(linearLayout2, 40);
        Button button = new Button(this);
        button.setText(getNativeString067());
        button.setTextColor(Color.parseColor("#FF08BBFF"));
        button.setAllCaps(false);
        button.setTextSize(0, 22);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setStroke(3, Color.parseColor("#FF08BBFF"));
        gradientDrawable3.setCornerRadius(8);
        gradientDrawable3.setColor(0);
        button.setBackground(gradientDrawable3);
        button.setMinWidth(0);
        button.setMinHeight(0);
        button.setPadding(20, 0, 20, 0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(180, 80);
        layoutParams4.gravity = 8388613;
        linearLayout2.addView(button, layoutParams4);
        linearLayout.addView(linearLayout2);
        button.setOnClickListener(new View.OnClickListener(this, editText, editText2, checkBox) { // from class: pmm.by.riverxe.hacker.MainActivity.100000010
            private final MainActivity this$0;
            private final EditText val$pass;
            private final CheckBox val$remember;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$remember = checkBox;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (this.val$user.getText().toString().equals(MainActivity.access$1000059()) && this.val$pass.getText().toString().equals(MainActivity.access$1000060())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000061(), 0).show();
                    this.this$0.showUserInfoDialog_PSTeam(this.val$user.getText().toString());
                    SharedPreferences.Editor edit = this.this$0.getSharedPreferences(MainActivity.access$1000062(), 0).edit();
                    if (this.val$remember.isChecked()) {
                        edit.putString(MainActivity.access$1000063(), this.val$user.getText().toString());
                        edit.putString(MainActivity.access$1000064(), this.val$pass.getText().toString());
                        edit.putBoolean(MainActivity.access$1000065(), true);
                    } else {
                        edit.clear();
                    }
                    edit.apply();
                    return;
                }
                Toast.makeText(this.this$0, MainActivity.access$1000066(), 0).show();
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setLayout((int) (r32.widthPixels * 0.9d), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_PSTeam(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000011
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon = Loader.Icon();
            if (Icon != null && !Icon.isEmpty()) {
                byte[] decode = Base64.decode(Icon.replaceFirst(getNativeString078(), getNativeString079()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString080());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString081()).append(str).toString());
        textView2.setTextColor(-16777216);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString082());
        textView3.setTextColor(-16777216);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString083());
        textView4.setTextColor(-16777216);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString084());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000012
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    private void showLoginDialog_Sakura() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#2b2b2b"));
        linearLayout.setBackground(gradientDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 190));
        TextView textView = new TextView(this);
        textView.setText(getNativeString087());
        textView.setTextColor(Color.parseColor("#FF08BBFF"));
        textView.setTextSize(0, 50);
        textView.setTypeface(Typeface.create(getNativeString089(), 0));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        TextView textView2 = new TextView(this);
        textView2.setText(getNativeString090());
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setTextSize(0, 40);
        textView2.setTypeface((Typeface) null, 1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FF08BBFF"));
        gradientDrawable2.setCornerRadius(0);
        textView2.setBackground(gradientDrawable2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(80, 80);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        relativeLayout.addView(textView2, layoutParams2);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000013
            private final MainActivity this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                System.exit(0);
            }
        });
        linearLayout.addView(relativeLayout);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(40, 20, 40, 40);
        EditText editText = new EditText(this);
        editText.setHint(getNativeString092());
        editText.setText(getNativeString093());
        editText.setTextColor(-1);
        editText.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText.setBackground((Drawable) null);
        editText.setTypeface(Typeface.createFromAsset(getAssets(), getNativeString095()));
        editText.setTextSize(0, 35);
        linearLayout2.addView(editText);
        editText.setPadding(0, 16, 0, 6);
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#121212"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout2.addView(view);
        addSpace(linearLayout2, 60);
        EditText editText2 = new EditText(this);
        editText2.setHint(getNativeString097());
        editText2.setText(getNativeString098());
        editText2.setTextColor(-1);
        editText2.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText2.setBackground((Drawable) null);
        editText2.setInputType(1);
        editText2.setTypeface(Typeface.createFromAsset(getAssets(), getNativeString100()));
        editText2.setTextSize(0, 35);
        linearLayout2.addView(editText2);
        editText2.setPadding(0, 16, 0, 6);
        View view2 = new View(this);
        view2.setBackgroundColor(Color.parseColor("#121212"));
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout2.addView(view2);
        addSpace(linearLayout2, 20);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        CheckBox checkBox = new CheckBox(this);
        checkBox.setScaleX(0.9f);
        checkBox.setScaleY(0.9f);
        checkBox.setButtonTintList(ColorStateList.valueOf(-16777216));
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString102());
        textView3.setTextColor(Color.parseColor("#FF08BBFF"));
        textView3.setTextSize(0, 30);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = 0;
        linearLayout3.addView(checkBox);
        linearLayout3.addView(textView3, layoutParams3);
        linearLayout2.addView(linearLayout3);
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString104(), 0);
        if (sharedPreferences.getBoolean(getNativeString105(), false)) {
            editText.setText(sharedPreferences.getString(getNativeString106(), getNativeString107()));
            editText2.setText(sharedPreferences.getString(getNativeString108(), getNativeString109()));
            checkBox.setChecked(true);
        }
        addSpace(linearLayout2, 40);
        Button button = new Button(this);
        button.setText(getNativeString110());
        button.setTextColor(Color.parseColor("#FF08BBFF"));
        button.setAllCaps(false);
        button.setTextSize(0, 22);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setStroke(3, Color.parseColor("#FF08BBFF"));
        gradientDrawable3.setCornerRadius(8);
        gradientDrawable3.setColor(0);
        button.setBackground(gradientDrawable3);
        button.setMinWidth(0);
        button.setMinHeight(0);
        button.setPadding(20, 0, 20, 0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(180, 80);
        layoutParams4.gravity = 8388613;
        linearLayout2.addView(button, layoutParams4);
        linearLayout.addView(linearLayout2);
        button.setOnClickListener(new View.OnClickListener(this, editText, editText2, checkBox) { // from class: pmm.by.riverxe.hacker.MainActivity.100000014
            private final MainActivity this$0;
            private final EditText val$pass;
            private final CheckBox val$remember;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$remember = checkBox;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (this.val$user.getText().toString().equals(MainActivity.access$1000091()) && this.val$pass.getText().toString().equals(MainActivity.access$1000092())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000093(), 0).show();
                    this.this$0.showUserInfoDialog_Sakura(this.val$user.getText().toString());
                    SharedPreferences.Editor edit = this.this$0.getSharedPreferences(MainActivity.access$1000094(), 0).edit();
                    if (this.val$remember.isChecked()) {
                        edit.putString(MainActivity.access$1000095(), this.val$user.getText().toString());
                        edit.putString(MainActivity.access$1000096(), this.val$pass.getText().toString());
                        edit.putBoolean(MainActivity.access$1000097(), true);
                    } else {
                        edit.clear();
                    }
                    edit.apply();
                    return;
                }
                Toast.makeText(this.this$0, MainActivity.access$1000098(), 0).show();
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setLayout((int) (r32.widthPixels * 0.9d), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_Sakura(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000015
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon1 = Loader.Icon1();
            if (Icon1 != null && !Icon1.isEmpty()) {
                byte[] decode = Base64.decode(Icon1.replaceFirst(getNativeString121(), getNativeString122()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString123());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString124()).append(str).toString());
        textView2.setTextColor(-16777216);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString125());
        textView3.setTextColor(-16777216);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString126());
        textView4.setTextColor(-16777216);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString127());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000016
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    private int dp_acecheats(float f) {
        return (int) ((f * 1.25f) + 0.5f);
    }

    private void showLoginDialog_acecheats() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp_acecheats(4.8f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(dp_acecheats(12.8f));
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#2196F3"));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, dp_acecheats(8.0f)));
        TextView textView = new TextView(this);
        textView.setText(getNativeString130());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 50.0f);
        textView.setTypeface(Typeface.DEFAULT, 1);
        textView.setGravity(17);
        textView.setPadding(0, dp_acecheats(24), 0, 0);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, dp_acecheats(76.8f)));
        TextView textView2 = new TextView(this);
        textView2.setText(getNativeString131());
        textView2.setTextColor(Color.parseColor("#555555"));
        textView2.setTextSize(0, 28.0f);
        textView2.setGravity(17);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, dp_acecheats(67.2f)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp_acecheats(28.8f), dp_acecheats(4.8f), dp_acecheats(28.8f), dp_acecheats(24));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(dp_acecheats(8.0f));
        gradientDrawable2.setStroke(dp_acecheats(1.6f), Color.parseColor("#BDBDBD"));
        relativeLayout.setBackground(gradientDrawable2);
        EditText editText = new EditText(this);
        editText.setHint(getNativeString134());
        editText.setText(getNativeString135());
        editText.setTextColor(Color.parseColor("#333333"));
        editText.setHintTextColor(Color.parseColor("#999999"));
        editText.setTextSize(0, 32.0f);
        editText.setSingleLine(true);
        editText.setBackgroundColor(0);
        editText.setPadding(dp_acecheats(16), 0, dp_acecheats(112), 0);
        editText.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(editText);
        ImageView imageView = new ImageView(this);
        imageView.setBackgroundColor(Color.parseColor("#E2E2E2"));
        int dp_acecheats = dp_acecheats(86.4f);
        Bitmap createBitmap = Bitmap.createBitmap(dp_acecheats, dp_acecheats, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#000000"));
        canvas.drawCircle(dp_acecheats / 2.0f, dp_acecheats(24), dp_acecheats(9.6f), paint);
        Path path = new Path();
        path.moveTo(dp_acecheats(28.8f), dp_acecheats(68.8f));
        path.lineTo(dp_acecheats(28.8f), dp_acecheats(48));
        path.quadTo(dp_acecheats(28.8f), dp_acecheats(36.8f), dp_acecheats(43.2f), dp_acecheats(36.8f));
        path.quadTo(dp_acecheats(57.6f), dp_acecheats(36.8f), dp_acecheats(57.6f), dp_acecheats(48));
        path.lineTo(dp_acecheats(57.6f), dp_acecheats(68.8f));
        path.lineTo(dp_acecheats(28.8f), dp_acecheats(68.8f));
        path.close();
        canvas.drawPath(path, paint);
        imageView.setImageBitmap(createBitmap);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dp_acecheats(86.4f), -1);
        layoutParams.addRule(11);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        linearLayout2.addView(relativeLayout, new LinearLayout.LayoutParams(-1, dp_acecheats(83.2f)));
        linearLayout2.addView(new View(this), new LinearLayout.LayoutParams(1, dp_acecheats(12.8f)));
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setCornerRadius(dp_acecheats(8.0f));
        gradientDrawable3.setStroke(dp_acecheats(1.6f), Color.parseColor("#BDBDBD"));
        relativeLayout2.setBackground(gradientDrawable3);
        EditText editText2 = new EditText(this);
        editText2.setHint(getNativeString141());
        editText2.setText(getNativeString142());
        editText2.setTextColor(Color.parseColor("#333333"));
        editText2.setHintTextColor(Color.parseColor("#999999"));
        editText2.setTextSize(0, 32.0f);
        editText2.setSingleLine(true);
        editText2.setBackgroundColor(0);
        editText2.setInputType(129);
        editText2.setPadding(dp_acecheats(16), 0, dp_acecheats(112), 0);
        editText2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout2.addView(editText2);
        ImageView imageView2 = new ImageView(this);
        imageView2.setImageResource(android.R.drawable.ic_lock_lock);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setColorFilter(-16777216);
        imageView2.setBackgroundColor(Color.parseColor("#E2E2E2"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dp_acecheats(86.4f), -1);
        layoutParams2.addRule(11);
        imageView2.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView2);
        linearLayout2.addView(relativeLayout2, new LinearLayout.LayoutParams(-1, dp_acecheats(83.2f)));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, dp_acecheats(20.8f), 0, 0);
        CheckBox checkBox = new CheckBox(this);
        checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#2196F3")));
        checkBox.setScaleX(0.72f);
        checkBox.setScaleY(0.72f);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString147());
        textView3.setTextColor(Color.parseColor("#555555"));
        textView3.setTextSize(0, 28.0f);
        textView3.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.addView(checkBox, new LinearLayout.LayoutParams(dp_acecheats(60.8f), dp_acecheats(67.2f)));
        linearLayout3.addView(textView3, new LinearLayout.LayoutParams(-2, dp_acecheats(67.2f)));
        frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-2, dp_acecheats(67.2f), 51));
        Button button = new Button(this);
        button.setText(getNativeString149());
        button.setTextColor(-1);
        button.setTextSize(0, 28.0f);
        button.setTypeface(Typeface.DEFAULT, 1);
        button.setAllCaps(false);
        button.setGravity(17);
        button.setMinWidth(0);
        button.setMinHeight(0);
        button.setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(Color.parseColor("#2196F3"));
        gradientDrawable4.setCornerRadius(dp_acecheats(4.8f));
        button.setBackground(gradientDrawable4);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dp_acecheats(160), dp_acecheats(64), 53);
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = dp_acecheats(96);
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = 0;
        frameLayout.addView(button, layoutParams3);
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(-1, dp_acecheats(190)));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString151(), 0);
        if (sharedPreferences.getBoolean(getNativeString152(), false)) {
            editText.setText(sharedPreferences.getString(getNativeString153(), getNativeString154()));
            editText2.setText(sharedPreferences.getString(getNativeString155(), getNativeString156()));
            checkBox.setChecked(true);
        }
        button.setOnClickListener(new View.OnClickListener(this, editText, editText2, checkBox) { // from class: pmm.by.riverxe.hacker.MainActivity.100000017
            private final MainActivity this$0;
            private final EditText val$pass;
            private final CheckBox val$remember;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$remember = checkBox;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (this.val$user.getText().toString().equals(MainActivity.access$1000120()) && this.val$pass.getText().toString().equals(MainActivity.access$1000121())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000122(), 0).show();
                    this.this$0.showUserInfoDialog_acecheats(this.val$user.getText().toString());
                    SharedPreferences.Editor edit = this.this$0.getSharedPreferences(MainActivity.access$1000123(), 0).edit();
                    if (this.val$remember.isChecked()) {
                        edit.putString(MainActivity.access$1000124(), this.val$user.getText().toString());
                        edit.putString(MainActivity.access$1000125(), this.val$pass.getText().toString());
                        edit.putBoolean(MainActivity.access$1000126(), true);
                    } else {
                        edit.clear();
                    }
                    edit.apply();
                    return;
                }
                Toast.makeText(this.this$0, MainActivity.access$1000127(), 0).show();
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int max = Math.max(1, displayMetrics.widthPixels - (((int) (50.0f * displayMetrics.density)) * 2));
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            window.setLayout(max, -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_acecheats(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000018
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon7 = Loader.Icon7();
            if (Icon7 != null && !Icon7.isEmpty()) {
                byte[] decode = Base64.decode(Icon7.replaceFirst(getNativeString165(), getNativeString166()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString167());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString168()).append(str).toString());
        textView2.setTextColor(-16777216);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString169());
        textView3.setTextColor(-16777216);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString170());
        textView4.setTextColor(-16777216);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString171());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000019
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    private void showLoginDialog_GodsTeam() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp_acecheats(4.8f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(dp_acecheats(12.8f));
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#2196F3"));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, dp_acecheats(8.0f)));
        TextView textView = new TextView(this);
        textView.setText(getNativeString228());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 50.0f);
        textView.setTypeface(Typeface.DEFAULT, 1);
        textView.setGravity(17);
        textView.setPadding(0, dp_acecheats(24), 0, 0);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, dp_acecheats(76.8f)));
        TextView textView2 = new TextView(this);
        textView2.setText(getNativeString131());
        textView2.setTextColor(Color.parseColor("#555555"));
        textView2.setTextSize(0, 28.0f);
        textView2.setGravity(17);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, dp_acecheats(67.2f)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp_acecheats(28.8f), dp_acecheats(4.8f), dp_acecheats(28.8f), dp_acecheats(24));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(dp_acecheats(8.0f));
        gradientDrawable2.setStroke(dp_acecheats(1.6f), Color.parseColor("#BDBDBD"));
        relativeLayout.setBackground(gradientDrawable2);
        EditText editText = new EditText(this);
        editText.setHint(getNativeString134());
        editText.setText(getNativeString229());
        editText.setTextColor(Color.parseColor("#333333"));
        editText.setHintTextColor(Color.parseColor("#999999"));
        editText.setTextSize(0, 32.0f);
        editText.setSingleLine(true);
        editText.setBackgroundColor(0);
        editText.setPadding(dp_acecheats(16), 0, dp_acecheats(112), 0);
        editText.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(editText);
        ImageView imageView = new ImageView(this);
        imageView.setBackgroundColor(Color.parseColor("#E2E2E2"));
        int dp_acecheats = dp_acecheats(86.4f);
        Bitmap createBitmap = Bitmap.createBitmap(dp_acecheats, dp_acecheats, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#000000"));
        canvas.drawCircle(dp_acecheats / 2.0f, dp_acecheats(24), dp_acecheats(9.6f), paint);
        Path path = new Path();
        path.moveTo(dp_acecheats(28.8f), dp_acecheats(68.8f));
        path.lineTo(dp_acecheats(28.8f), dp_acecheats(48));
        path.quadTo(dp_acecheats(28.8f), dp_acecheats(36.8f), dp_acecheats(43.2f), dp_acecheats(36.8f));
        path.quadTo(dp_acecheats(57.6f), dp_acecheats(36.8f), dp_acecheats(57.6f), dp_acecheats(48));
        path.lineTo(dp_acecheats(57.6f), dp_acecheats(68.8f));
        path.lineTo(dp_acecheats(28.8f), dp_acecheats(68.8f));
        path.close();
        canvas.drawPath(path, paint);
        imageView.setImageBitmap(createBitmap);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dp_acecheats(86.4f), -1);
        layoutParams.addRule(11);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        linearLayout2.addView(relativeLayout, new LinearLayout.LayoutParams(-1, dp_acecheats(83.2f)));
        linearLayout2.addView(new View(this), new LinearLayout.LayoutParams(1, dp_acecheats(12.8f)));
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setCornerRadius(dp_acecheats(8.0f));
        gradientDrawable3.setStroke(dp_acecheats(1.6f), Color.parseColor("#BDBDBD"));
        relativeLayout2.setBackground(gradientDrawable3);
        EditText editText2 = new EditText(this);
        editText2.setHint(getNativeString141());
        editText2.setText(getNativeString142());
        editText2.setTextColor(Color.parseColor("#333333"));
        editText2.setHintTextColor(Color.parseColor("#999999"));
        editText2.setTextSize(0, 32.0f);
        editText2.setSingleLine(true);
        editText2.setBackgroundColor(0);
        editText2.setInputType(129);
        editText2.setPadding(dp_acecheats(16), 0, dp_acecheats(112), 0);
        editText2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout2.addView(editText2);
        ImageView imageView2 = new ImageView(this);
        imageView2.setImageResource(android.R.drawable.ic_lock_lock);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setColorFilter(-16777216);
        imageView2.setBackgroundColor(Color.parseColor("#E2E2E2"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dp_acecheats(86.4f), -1);
        layoutParams2.addRule(11);
        imageView2.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView2);
        linearLayout2.addView(relativeLayout2, new LinearLayout.LayoutParams(-1, dp_acecheats(83.2f)));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, dp_acecheats(20.8f), 0, 0);
        CheckBox checkBox = new CheckBox(this);
        checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#2196F3")));
        checkBox.setScaleX(0.72f);
        checkBox.setScaleY(0.72f);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString147());
        textView3.setTextColor(Color.parseColor("#555555"));
        textView3.setTextSize(0, 28.0f);
        textView3.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.addView(checkBox, new LinearLayout.LayoutParams(dp_acecheats(60.8f), dp_acecheats(67.2f)));
        linearLayout3.addView(textView3, new LinearLayout.LayoutParams(-2, dp_acecheats(67.2f)));
        frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-2, dp_acecheats(67.2f), 51));
        Button button = new Button(this);
        button.setText(getNativeString149());
        button.setTextColor(-1);
        button.setTextSize(0, 28.0f);
        button.setTypeface(Typeface.DEFAULT, 1);
        button.setAllCaps(false);
        button.setGravity(17);
        button.setMinWidth(0);
        button.setMinHeight(0);
        button.setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(Color.parseColor("#2196F3"));
        gradientDrawable4.setCornerRadius(dp_acecheats(4.8f));
        button.setBackground(gradientDrawable4);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dp_acecheats(160), dp_acecheats(64), 53);
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = dp_acecheats(96);
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = 0;
        frameLayout.addView(button, layoutParams3);
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(-1, dp_acecheats(190)));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString230(), 0);
        if (sharedPreferences.getBoolean(getNativeString152(), false)) {
            editText.setText(sharedPreferences.getString(getNativeString153(), getNativeString154()));
            editText2.setText(sharedPreferences.getString(getNativeString155(), getNativeString156()));
            checkBox.setChecked(true);
        }
        button.setOnClickListener(new View.OnClickListener(this, editText, editText2, checkBox) { // from class: pmm.by.riverxe.hacker.MainActivity.100000020
            private final MainActivity this$0;
            private final EditText val$pass;
            private final CheckBox val$remember;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$remember = checkBox;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (this.val$user.getText().toString().equals(MainActivity.access$1000180()) && this.val$pass.getText().toString().equals(MainActivity.access$1000121())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000122(), 0).show();
                    this.this$0.showUserInfoDialog_GodsTeam(this.val$user.getText().toString());
                    SharedPreferences.Editor edit = this.this$0.getSharedPreferences(MainActivity.access$1000181(), 0).edit();
                    if (this.val$remember.isChecked()) {
                        edit.putString(MainActivity.access$1000124(), this.val$user.getText().toString());
                        edit.putString(MainActivity.access$1000125(), this.val$pass.getText().toString());
                        edit.putBoolean(MainActivity.access$1000126(), true);
                    } else {
                        edit.clear();
                    }
                    edit.apply();
                    return;
                }
                Toast.makeText(this.this$0, MainActivity.access$1000127(), 0).show();
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int max = Math.max(1, displayMetrics.widthPixels - (((int) (50.0f * displayMetrics.density)) * 2));
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            window.setLayout(max, -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_GodsTeam(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000021
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon9 = Loader.Icon9();
            if (Icon9 != null && !Icon9.isEmpty()) {
                byte[] decode = Base64.decode(Icon9.replaceFirst(getNativeString165(), getNativeString166()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString233());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString168()).append(str).toString());
        textView2.setTextColor(-16777216);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString169());
        textView3.setTextColor(-16777216);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString170());
        textView4.setTextColor(-16777216);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString171());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000022
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    private void showLoginDialog_FFH4X() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        byte[] decode = Base64.decode(icon7(), 0);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-16777216);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(20, 15, 20, 15);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 170));
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(decodeByteArray);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setAdjustViewBounds(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 180);
        layoutParams.setMargins(0, 5, 0, 5);
        imageView.setLayoutParams(layoutParams);
        linearLayout2.addView(imageView);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackgroundColor(-1);
        linearLayout3.setPadding(30, 80, 30, 20);
        EditText editText = new EditText(this);
        editText.setHint(getNativeString173());
        editText.setText(getNativeString174());
        editText.setTextColor(Color.parseColor("#333333"));
        editText.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText.setBackground((Drawable) null);
        editText.setTextSize(0, 35);
        editText.setPadding(0, 8, 0, 6);
        linearLayout3.addView(editText);
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#333333"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout3.addView(view);
        addSpace(linearLayout3, 50);
        EditText editText2 = new EditText(this);
        editText2.setHint(getNativeString178());
        editText2.setText(getNativeString179());
        editText2.setTextColor(Color.parseColor("#333333"));
        editText2.setHintTextColor(Color.parseColor("#aaaaaa"));
        editText2.setBackground((Drawable) null);
        editText2.setInputType(129);
        editText2.setTextSize(0, 35);
        editText2.setPadding(0, 8, 0, 6);
        linearLayout3.addView(editText2);
        View view2 = new View(this);
        view2.setBackgroundColor(Color.parseColor("#333333"));
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 2));
        linearLayout3.addView(view2);
        addSpace(linearLayout3, 20);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        CheckBox checkBox = new CheckBox(this);
        checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#2196F3")));
        TextView textView = new TextView(this);
        textView.setText(getNativeString184());
        textView.setTextColor(Color.parseColor("#555555"));
        textView.setTextSize(0, 28);
        checkBox.setScaleX(0.8f);
        checkBox.setScaleY(0.8f);
        checkBox.setButtonTintList(ColorStateList.valueOf(-16777216));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        linearLayout4.addView(checkBox);
        linearLayout4.addView(textView, layoutParams2);
        linearLayout3.addView(linearLayout4);
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString186(), 0);
        if (sharedPreferences.getBoolean(getNativeString187(), false)) {
            editText.setText(sharedPreferences.getString(getNativeString188(), getNativeString189()));
            editText2.setText(sharedPreferences.getString(getNativeString190(), getNativeString191()));
            checkBox.setChecked(true);
        }
        addSpace(linearLayout3, 30);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(8388613);
        Button button = new Button(this);
        button.setText(getNativeString192());
        button.setTextColor(Color.parseColor("#333333"));
        button.setAllCaps(true);
        button.setTypeface((Typeface) null, 1);
        button.setTextSize(0, 28);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(0, 0);
        gradientDrawable.setColor(Color.parseColor("#E8E8E8"));
        gradientDrawable.setCornerRadius(10.0f);
        button.setBackground(gradientDrawable);
        button.setMinWidth(0);
        button.setMinHeight(0);
        button.setPadding(20, 0, 20, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, 80);
        layoutParams3.setMargins(0, 0, 16, 0);
        Button button2 = new Button(this);
        button2.setText(getNativeString195());
        button2.setTextColor(Color.parseColor("#333333"));
        button2.setAllCaps(true);
        button2.setTypeface((Typeface) null, 1);
        button2.setTextSize(0, 28);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(0, 0);
        gradientDrawable2.setColor(Color.parseColor("#E8E8E8"));
        gradientDrawable2.setCornerRadius(10.0f);
        button2.setBackground(gradientDrawable2);
        button2.setMinWidth(0);
        button2.setMinHeight(0);
        button2.setPadding(20, 0, 20, 0);
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, 80);
        linearLayout5.addView(button, layoutParams3);
        linearLayout5.addView(button2, layoutParams4);
        linearLayout3.addView(linearLayout5);
        linearLayout.addView(linearLayout3);
        button2.setOnClickListener(new View.OnClickListener(this, editText, editText2, checkBox) { // from class: pmm.by.riverxe.hacker.MainActivity.100000023
            private final MainActivity this$0;
            private final EditText val$pass;
            private final CheckBox val$remember;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$remember = checkBox;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (this.val$user.getText().toString().equals(MainActivity.access$1000148()) && this.val$pass.getText().toString().equals(MainActivity.access$1000149())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000150(), 0).show();
                    this.this$0.showUserInfoDialog_FFH4X(this.val$user.getText().toString());
                    SharedPreferences.Editor edit = this.this$0.getSharedPreferences(MainActivity.access$1000151(), 0).edit();
                    if (this.val$remember.isChecked()) {
                        edit.putString(MainActivity.access$1000152(), this.val$user.getText().toString());
                        edit.putString(MainActivity.access$1000153(), this.val$pass.getText().toString());
                        edit.putBoolean(MainActivity.access$1000154(), true);
                    } else {
                        edit.clear();
                    }
                    edit.apply();
                    return;
                }
                Toast.makeText(this.this$0, MainActivity.access$1000155(), 0).show();
            }
        });
        button.setOnClickListener(new View.OnClickListener(this) { // from class: pmm.by.riverxe.hacker.MainActivity.100000024
            private final MainActivity this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                System.exit(0);
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setLayout((int) (r34.widthPixels * 0.85d), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_FFH4X(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000025
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon5 = Loader.Icon5();
            if (Icon5 != null && !Icon5.isEmpty()) {
                byte[] decode = Base64.decode(Icon5.replaceFirst(getNativeString206(), getNativeString207()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString208());
        textView.setTextColor(-16777216);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString209()).append(str).toString());
        textView2.setTextColor(-16777216);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString210());
        textView3.setTextColor(-16777216);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString211());
        textView4.setTextColor(-16777216);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString212());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000026
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    private void showLoginDialog_DarkTeam() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(12);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClipToOutline(true);
        TextView textView = new TextView(this);
        textView.setText(getNativeString214());
        textView.setTextColor(-1);
        try {
            textView.setTypeface(Typeface.createFromAsset(getAssets(), getNativeString215()));
        } catch (Exception e) {
            textView.setTypeface(Typeface.create(getNativeString216(), 1));
        }
        textView.getPaint().setFakeBoldText(false);
        textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView.getPaint().setStrokeWidth(0.2f);
        textView.setTextSize(0, 64);
        textView.setGravity(17);
        textView.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-56320, -6815744}));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, 140));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(24, 20, 24, 50);
        EditText editText = new EditText(this);
        EditText editText2 = new EditText(this);
        SharedPreferences sharedPreferences = getSharedPreferences(getNativeString217(), 0);
        editText.setSingleLine(true);
        editText2.setSingleLine(true);
        editText.setHint(getNativeString218());
        editText2.setHint(getNativeString219());
        editText.setText(sharedPreferences.getString(getNativeString220(), getNativeString224()));
        editText2.setInputType(129);
        editText2.setText(getNativeString225());
        for (EditText editText3 : new EditText[]{editText, editText2}) {
            editText3.setTextColor(-1);
            editText3.setHintTextColor(-5592406);
            editText3.setTextSize(0, 42);
            editText3.setTypeface(Typeface.DEFAULT);
            editText3.setGravity(16);
            editText3.setPadding(0, 0, 0, 0);
            editText3.setBackgroundTintList((ColorStateList) null);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(-8947849);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(0);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable3, gradientDrawable2});
            layerDrawable.setLayerHeight(1, 2);
            layerDrawable.setLayerGravity(1, 80);
            editText3.setBackground(layerDrawable);
            linearLayout2.addView(editText3, new LinearLayout.LayoutParams(-1, 140));
        }
        Button button = new Button(this);
        button.setText(getNativeString221());
        button.setAllCaps(false);
        button.setTextSize(0, 34);
        button.setPadding(0, 0, 0, 0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        button.setTextColor(-52429);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(-16777216);
        gradientDrawable4.setCornerRadius(8);
        gradientDrawable4.setStroke(2, -3399134);
        button.setBackground(gradientDrawable4);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(200, 68);
        layoutParams.gravity = 8388613;
        layoutParams.gravity = 8388613;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 20;
        linearLayout2.addView(button, layoutParams);
        linearLayout.addView(linearLayout2);
        button.setOnClickListener(new View.OnClickListener(this, editText, editText2, sharedPreferences, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000027
            private final MainActivity this$0;
            private final Dialog val$dialog;
            private final EditText val$pass;
            private final SharedPreferences val$prefs;
            private final EditText val$user;

            {
                this.this$0 = this;
                this.val$user = editText;
                this.val$pass = editText2;
                this.val$prefs = sharedPreferences;
                this.val$dialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!this.val$user.getText().toString().equals(MainActivity.access$1000173()) || !this.val$pass.getText().toString().equals(MainActivity.access$1000174())) {
                    Toast.makeText(this.this$0, MainActivity.access$1000171(), 0).show();
                    return;
                }
                this.val$prefs.edit().putString(MainActivity.access$1000169(), this.val$user.getText().toString()).apply();
                Toast.makeText(this.this$0, MainActivity.access$1000172(), 0).show();
                this.val$dialog.dismiss();
                this.this$0.showUserInfoDialog_DarkTeam(this.val$user.getText().toString());
            }
        });
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            window.setLayout((int) (r22.widthPixels * 0.9d), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog_DarkTeam(String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(40, 30, 40, 30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(0);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000028
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            String Icon8 = Loader.Icon8();
            if (Icon8 != null && !Icon8.isEmpty()) {
                byte[] decode = Base64.decode(Icon8.replaceFirst(getNativeString206(), getNativeString207()), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                if (decodeByteArray != null) {
                    imageView.setImageBitmap(decodeByteArray);
                } else {
                    imageView.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(70, 70);
        layoutParams.setMargins(0, 0, 20, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TextView textView = new TextView(this);
        textView.setText(getNativeString214());
        textView.setTextColor(-1);
        textView.setTextSize(0, 30);
        textView.setTypeface((Typeface) null, 1);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        addSpace(linearLayout, 20);
        TextView textView2 = new TextView(this);
        textView2.setText(new StringBuffer().append(getNativeString209()).append(str).toString());
        textView2.setTextColor(-1);
        textView2.setTextSize(0, 26);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(getNativeString210());
        textView3.setTextColor(-1);
        textView3.setTextSize(0, 26);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(getNativeString211());
        textView4.setTextColor(-1);
        textView4.setTextSize(0, 26);
        linearLayout.addView(textView4);
        addSpace(linearLayout, 0);
        TextView textView5 = new TextView(this);
        textView5.setText(getNativeString212());
        textView5.setTextColor(Color.parseColor("#FF08BBFF"));
        textView5.setTextSize(0, 28);
        textView5.setGravity(17);
        textView5.setPadding(50, 25, 20, 25);
        textView5.setMinWidth(0);
        textView5.setMinHeight(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388613;
        textView5.setLayoutParams(layoutParams2);
        textView5.setClickable(true);
        textView5.setFocusable(true);
        textView5.setOnClickListener(new View.OnClickListener(this, dialog) { // from class: pmm.by.riverxe.hacker.MainActivity.100000029
            private final MainActivity this$0;
            private final Dialog val$infoDialog;

            {
                this.this$0 = this;
                this.val$infoDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$infoDialog.dismiss();
                try {
                    this.this$0.startService(new Intent(this.this$0, Class.forName("pmm.by.riverxe.hacker.Loader")));
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            }
        });
        linearLayout.addView(textView5);
        dialog.setContentView(linearLayout);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            window.setGravity(17);
            window.setLayout((int) (r24.widthPixels * 0.85d), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAvisoDialog() {
        switch (currentMenu()) {
            case 1:
                showLoginDialog_Sakura();
                return;
            case 2:
                showLoginDialog_FFH4X();
                return;
            case 3:
                showLoginDialog_acecheats();
                return;
            case 4:
                showLoginDialog_DarkTeam();
                return;
            case 5:
                showLoginDialog_GodsTeam();
                return;
            default:
                showLoginDialog_PSTeam();
                return;
        }
    }
}
