package pmm.by.riverxe.hacker;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Base64;
import android.util.TypedValue;

/* loaded from: classes.dex */
public class RIVERXE {
    public static native void AAAAAAAAA();

    public static native void BBBBBBBB();

    public static native void CCCCCCCC();

    public static native void DDDDDDDD();

    public static native void EEEEEEEE();

    public static native void FFFFFFFF();

    public static native void GGGGGGGG();

    public static native void HHHHHHHH();

    public static native void IIIIIIIIII();

    public static native void JJJJJJJJ();

    public static native void LLLLLLLL(float f);

    public static native void LMCLMCLMCLMC();

    public static native String MADAME();

    public static native void MMMMMMMM(int i);

    public static native void MUMUMUMUMU();

    public static native void NNNNNNNN(int i);

    public static native String PATOLINOBR();

    public static native void PPPPPPPP();

    public static native void QQQQQQQ();

    public static native void RRRRRRR();

    public static native String SCRIPT();

    public static native void SPSPSPSPSP();

    public static native void YYYYYYYYYYY();

    public static native void ZZZZZZZZZ();

    public static native String colourP();

    public static GradientDrawable Fucking(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(6, Color.parseColor(colourP()));
        gradientDrawable.setColor(Color.parseColor(colourP()));
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()));
        gradientDrawable.setSize((int) TypedValue.applyDimension(1, 120, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60, context.getResources().getDisplayMetrics()));
        return gradientDrawable;
    }

    public static GradientDrawable nosize(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(3, Color.parseColor(colourP()));
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()));
        return gradientDrawable;
    }

    public static StateListDrawable Fuckddk(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, Fucking(context));
        stateListDrawable.addState(new int[]{android.R.attr.state_focused}, Fucking(context));
        stateListDrawable.addState(new int[]{-16842908, -16842919}, Fuckass(context));
        return stateListDrawable;
    }

    public static GradientDrawable Fuckass(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(4, Color.parseColor(colourP()));
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()));
        gradientDrawable.setSize((int) TypedValue.applyDimension(1, 120, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60, context.getResources().getDisplayMetrics()));
        return gradientDrawable;
    }

    public static Drawable Fuckmmp(Context context, String str) {
        byte[] decode = Base64.decode(str, 0);
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
    }
}
