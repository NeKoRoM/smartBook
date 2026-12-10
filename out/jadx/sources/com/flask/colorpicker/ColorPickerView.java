package com.flask.colorpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.flask.colorpicker.builder.ColorWheelRendererBuilder;
import com.flask.colorpicker.builder.PaintBuilder;
import com.flask.colorpicker.renderer.ColorWheelRenderOption;
import com.flask.colorpicker.renderer.ColorWheelRenderer;
import com.flask.colorpicker.slider.AlphaSlider;
import com.flask.colorpicker.slider.LightnessSlider;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class ColorPickerView extends View {

    /* JADX INFO: renamed from: A */
    private ColorWheelRenderer f72474A;

    /* JADX INFO: renamed from: B */
    private int f72475B;

    /* JADX INFO: renamed from: C */
    private int f72476C;

    /* JADX INFO: renamed from: b */
    private Bitmap f72477b;

    /* JADX INFO: renamed from: c */
    private Canvas f72478c;

    /* JADX INFO: renamed from: d */
    private Bitmap f72479d;

    /* JADX INFO: renamed from: f */
    private Canvas f72480f;

    /* JADX INFO: renamed from: g */
    private boolean f72481g;

    /* JADX INFO: renamed from: h */
    private int f72482h;

    /* JADX INFO: renamed from: i */
    private float f72483i;

    /* JADX INFO: renamed from: j */
    private float f72484j;

    /* JADX INFO: renamed from: k */
    private int f72485k;

    /* JADX INFO: renamed from: l */
    private Integer[] f72486l;

    /* JADX INFO: renamed from: m */
    private int f72487m;

    /* JADX INFO: renamed from: n */
    private Integer f72488n;

    /* JADX INFO: renamed from: o */
    private Integer f72489o;

    /* JADX INFO: renamed from: p */
    private Paint f72490p;

    /* JADX INFO: renamed from: q */
    private Paint f72491q;

    /* JADX INFO: renamed from: r */
    private Paint f72492r;

    /* JADX INFO: renamed from: s */
    private ColorCircle f72493s;

    /* JADX INFO: renamed from: t */
    private ArrayList f72494t;

    /* JADX INFO: renamed from: u */
    private ArrayList f72495u;

    /* JADX INFO: renamed from: v */
    private LightnessSlider f72496v;

    /* JADX INFO: renamed from: w */
    private AlphaSlider f72497w;

    /* JADX INFO: renamed from: x */
    private EditText f72498x;

    /* JADX INFO: renamed from: y */
    private TextWatcher f72499y;

    /* JADX INFO: renamed from: z */
    private LinearLayout f72500z;

    /* JADX INFO: loaded from: classes12.dex */
    public enum WHEEL_TYPE {
        FLOWER,
        CIRCLE;

        /* JADX INFO: renamed from: a */
        public static WHEEL_TYPE m66512a(int i3) {
            if (i3 != 0 && i3 == 1) {
                return CIRCLE;
            }
            return FLOWER;
        }
    }

    public ColorPickerView(Context context) {
        super(context);
        this.f72482h = 8;
        this.f72483i = 1.0f;
        this.f72484j = 1.0f;
        this.f72485k = 0;
        this.f72486l = new Integer[]{null, null, null, null, null};
        this.f72487m = 0;
        this.f72490p = PaintBuilder.m66542c().m66544b(0).m66543a();
        this.f72491q = PaintBuilder.m66542c().m66544b(0).m66543a();
        this.f72492r = PaintBuilder.m66542c().m66543a();
        this.f72494t = new ArrayList();
        this.f72495u = new ArrayList();
        this.f72499y = new TextWatcher() { // from class: com.flask.colorpicker.ColorPickerView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                try {
                    ColorPickerView.this.m66508h(Color.parseColor(charSequence.toString()), false);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        };
        m66503g(context, null);
    }

    public ColorPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72482h = 8;
        this.f72483i = 1.0f;
        this.f72484j = 1.0f;
        this.f72485k = 0;
        this.f72486l = new Integer[]{null, null, null, null, null};
        this.f72487m = 0;
        this.f72490p = PaintBuilder.m66542c().m66544b(0).m66543a();
        this.f72491q = PaintBuilder.m66542c().m66544b(0).m66543a();
        this.f72492r = PaintBuilder.m66542c().m66543a();
        this.f72494t = new ArrayList();
        this.f72495u = new ArrayList();
        this.f72499y = new TextWatcher() { // from class: com.flask.colorpicker.ColorPickerView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                try {
                    ColorPickerView.this.m66508h(Color.parseColor(charSequence.toString()), false);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        };
        m66503g(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    private void m66500d() {
        Canvas canvas = this.f72478c;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        this.f72480f.drawColor(0, mode);
        if (this.f72474A == null) {
            return;
        }
        float width = this.f72478c.getWidth() / 2.0f;
        int i3 = this.f72482h;
        float f3 = (width - 1.5374999f) - (width / i3);
        ColorWheelRenderOption colorWheelRenderOptionMo66549a = this.f72474A.mo66549a();
        colorWheelRenderOptionMo66549a.f72591a = this.f72482h;
        colorWheelRenderOptionMo66549a.f72592b = f3;
        colorWheelRenderOptionMo66549a.f72593c = (f3 / (i3 - 1)) / 2.0f;
        colorWheelRenderOptionMo66549a.f72594d = 1.5374999f;
        colorWheelRenderOptionMo66549a.f72595e = this.f72484j;
        colorWheelRenderOptionMo66549a.f72596f = this.f72483i;
        colorWheelRenderOptionMo66549a.f72597g = this.f72478c;
        this.f72474A.mo66550b(colorWheelRenderOptionMo66549a);
        this.f72474A.mo66554d();
    }

    /* JADX INFO: renamed from: e */
    private ColorCircle m66501e(int i3) {
        float[] fArr = new float[3];
        Color.colorToHSV(i3, fArr);
        char c3 = 1;
        char c4 = 0;
        double dCos = ((double) fArr[1]) * Math.cos((((double) fArr[0]) * 3.141592653589793d) / 180.0d);
        double dSin = ((double) fArr[1]) * Math.sin((((double) fArr[0]) * 3.141592653589793d) / 180.0d);
        ColorCircle colorCircle = null;
        double d3 = Double.MAX_VALUE;
        for (ColorCircle colorCircle2 : this.f72474A.mo66551c()) {
            float[] fArrM66491b = colorCircle2.m66491b();
            double d4 = dSin;
            double dCos2 = ((double) fArrM66491b[c3]) * Math.cos((((double) fArrM66491b[c4]) * 3.141592653589793d) / 180.0d);
            double d5 = dCos - dCos2;
            double dSin2 = d4 - (((double) fArrM66491b[1]) * Math.sin((((double) fArrM66491b[0]) * 3.141592653589793d) / 180.0d));
            double d6 = (d5 * d5) + (dSin2 * dSin2);
            if (d6 < d3) {
                d3 = d6;
                colorCircle = colorCircle2;
            }
            dSin = d4;
            c3 = 1;
            c4 = 0;
        }
        return colorCircle;
    }

    /* JADX INFO: renamed from: f */
    private ColorCircle m66502f(float f3, float f4) {
        ColorCircle colorCircle = null;
        double d3 = Double.MAX_VALUE;
        for (ColorCircle colorCircle2 : this.f72474A.mo66551c()) {
            double dM66496g = colorCircle2.m66496g(f3, f4);
            if (d3 > dM66496g) {
                colorCircle = colorCircle2;
                d3 = dM66496g;
            }
        }
        return colorCircle;
    }

    /* JADX INFO: renamed from: g */
    private void m66503g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f72559s);
        this.f72482h = typedArrayObtainStyledAttributes.getInt(R.styleable.f72561u, 10);
        this.f72488n = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.f72562v, -1));
        this.f72489o = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.f72564x, -1));
        ColorWheelRenderer colorWheelRendererM66539a = ColorWheelRendererBuilder.m66539a(WHEEL_TYPE.m66512a(typedArrayObtainStyledAttributes.getInt(R.styleable.f72565y, 0)));
        this.f72475B = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f72560t, 0);
        this.f72476C = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f72563w, 0);
        setRenderer(colorWheelRendererM66539a);
        setDensity(this.f72482h);
        m66510j(this.f72488n.intValue(), true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: l */
    private void m66504l() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight < measuredWidth) {
            measuredWidth = measuredHeight;
        }
        if (measuredWidth <= 0) {
            return;
        }
        Bitmap bitmap = this.f72477b;
        if (bitmap == null || bitmap.getWidth() != measuredWidth) {
            this.f72477b = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.f72478c = new Canvas(this.f72477b);
            this.f72492r.setShader(PaintBuilder.m66541b(26));
        }
        Bitmap bitmap2 = this.f72479d;
        if (bitmap2 == null || bitmap2.getWidth() != measuredWidth) {
            this.f72479d = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.f72480f = new Canvas(this.f72479d);
        }
        m66500d();
        invalidate();
    }

    private void setColorPreviewColor(int i3) {
        Integer[] numArr;
        int i4;
        LinearLayout linearLayout = this.f72500z;
        if (linearLayout == null || (numArr = this.f72486l) == null || (i4 = this.f72487m) > numArr.length || numArr[i4] == null || linearLayout.getChildCount() == 0 || this.f72500z.getVisibility() != 0) {
            return;
        }
        View childAt = this.f72500z.getChildAt(this.f72487m);
        if (childAt instanceof LinearLayout) {
            ((ImageView) ((LinearLayout) childAt).findViewById(R.id.f72512b)).setImageDrawable(new ColorCircleDrawable(i3));
        }
    }

    private void setColorText(int i3) {
        EditText editText = this.f72498x;
        if (editText == null) {
            return;
        }
        editText.setText(Utils.m66519e(i3, this.f72497w != null));
    }

    private void setColorToSliders(int i3) {
        LightnessSlider lightnessSlider = this.f72496v;
        if (lightnessSlider != null) {
            lightnessSlider.setColor(i3);
        }
        AlphaSlider alphaSlider = this.f72497w;
        if (alphaSlider != null) {
            alphaSlider.setColor(i3);
        }
    }

    private void setHighlightedColor(int i3) {
        int childCount = this.f72500z.getChildCount();
        if (childCount == 0 || this.f72500z.getVisibility() != 0) {
            return;
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.f72500z.getChildAt(i4);
            if (childAt instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) childAt;
                if (i4 == i3) {
                    linearLayout.setBackgroundColor(-1);
                } else {
                    linearLayout.setBackgroundColor(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m66505a(OnColorChangedListener onColorChangedListener) {
        this.f72494t.add(onColorChangedListener);
    }

    /* JADX INFO: renamed from: b */
    public void m66506b(OnColorSelectedListener onColorSelectedListener) {
        this.f72495u.add(onColorSelectedListener);
    }

    /* JADX INFO: renamed from: c */
    protected void m66507c(int i3, int i4) {
        ArrayList arrayList = this.f72494t;
        if (arrayList == null || i3 == i4) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((OnColorChangedListener) it.next()).mo66513a(i4);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public Integer[] getAllColors() {
        return this.f72486l;
    }

    public int getSelectedColor() {
        ColorCircle colorCircle = this.f72493s;
        return Utils.m66515a(this.f72484j, colorCircle != null ? Utils.m66517c(colorCircle.m66490a(), this.f72483i) : 0);
    }

    /* JADX INFO: renamed from: h */
    public void m66508h(int i3, boolean z2) {
        m66510j(i3, z2);
        m66504l();
        invalidate();
    }

    /* JADX INFO: renamed from: i */
    public void m66509i(LinearLayout linearLayout, Integer num) {
        if (linearLayout == null) {
            return;
        }
        this.f72500z = linearLayout;
        if (num == null) {
            num = 0;
        }
        int childCount = linearLayout.getChildCount();
        if (childCount == 0 || linearLayout.getVisibility() != 0) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof LinearLayout) {
                LinearLayout linearLayout2 = (LinearLayout) childAt;
                if (i3 == num.intValue()) {
                    linearLayout2.setBackgroundColor(-1);
                }
                ImageView imageView = (ImageView) linearLayout2.findViewById(R.id.f72512b);
                imageView.setClickable(true);
                imageView.setTag(Integer.valueOf(i3));
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.flask.colorpicker.ColorPickerView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Object tag;
                        if (view == null || (tag = view.getTag()) == null || !(tag instanceof Integer)) {
                            return;
                        }
                        ColorPickerView.this.setSelectedColor(((Integer) tag).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m66510j(int i3, boolean z2) {
        float[] fArr = new float[3];
        Color.colorToHSV(i3, fArr);
        this.f72484j = Utils.m66518d(i3);
        this.f72483i = fArr[2];
        this.f72486l[this.f72487m] = Integer.valueOf(i3);
        this.f72488n = Integer.valueOf(i3);
        setColorPreviewColor(i3);
        setColorToSliders(i3);
        if (this.f72498x != null && z2) {
            setColorText(i3);
        }
        this.f72493s = m66501e(i3);
    }

    /* JADX INFO: renamed from: k */
    public void m66511k(Integer[] numArr, int i3) {
        this.f72486l = numArr;
        this.f72487m = i3;
        Integer num = numArr[i3];
        if (num == null) {
            num = -1;
        }
        m66510j(num.intValue(), true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        ColorCircle colorCircle;
        super.onDraw(canvas);
        canvas.drawColor(this.f72485k);
        float width = ((canvas.getWidth() / 1.025f) / this.f72482h) / 2.0f;
        if (this.f72477b == null || (colorCircle = this.f72493s) == null) {
            return;
        }
        this.f72490p.setColor(Color.HSVToColor(colorCircle.m66492c(this.f72483i)));
        this.f72490p.setAlpha((int) (this.f72484j * 255.0f));
        float f3 = 4.0f + width;
        this.f72480f.drawCircle(this.f72493s.m66493d(), this.f72493s.m66494e(), f3, this.f72492r);
        this.f72480f.drawCircle(this.f72493s.m66493d(), this.f72493s.m66494e(), f3, this.f72490p);
        this.f72491q = PaintBuilder.m66542c().m66544b(-1).m66547e(Paint.Style.STROKE).m66546d(0.5f * width).m66548f(PorterDuff.Mode.CLEAR).m66543a();
        if (this.f72481g) {
            this.f72478c.drawCircle(this.f72493s.m66493d(), this.f72493s.m66494e(), (this.f72491q.getStrokeWidth() / 2.0f) + width, this.f72491q);
        }
        canvas.drawBitmap(this.f72477b, 0.0f, 0.0f, (Paint) null);
        this.f72480f.drawCircle(this.f72493s.m66493d(), this.f72493s.m66494e(), width + (this.f72491q.getStrokeWidth() / 2.0f), this.f72491q);
        canvas.drawBitmap(this.f72479d, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (this.f72475B != 0) {
            setAlphaSlider((AlphaSlider) getRootView().findViewById(this.f72475B));
        }
        if (this.f72476C != 0) {
            setLightnessSlider((LightnessSlider) getRootView().findViewById(this.f72476C));
        }
        m66504l();
        this.f72493s = m66501e(this.f72488n.intValue());
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != 0) {
            i3 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i3) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        if (mode2 != 0) {
            i4 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i4) : 0;
        }
        if (i4 < i3) {
            i3 = i4;
        }
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m66504l();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            int selectedColor = getSelectedColor();
            this.f72493s = m66502f(motionEvent.getX(), motionEvent.getY());
            int selectedColor2 = getSelectedColor();
            m66507c(selectedColor, selectedColor2);
            this.f72488n = Integer.valueOf(selectedColor2);
            setColorToSliders(selectedColor2);
            m66504l();
            invalidate();
        } else if (action == 1) {
            int selectedColor3 = getSelectedColor();
            ArrayList arrayList = this.f72495u;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((OnColorSelectedListener) it.next()).mo66514a(selectedColor3);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            setColorToSliders(selectedColor3);
            setColorText(selectedColor3);
            setColorPreviewColor(selectedColor3);
            invalidate();
        } else if (action == 2) {
            int selectedColor4 = getSelectedColor();
            this.f72493s = m66502f(motionEvent.getX(), motionEvent.getY());
            int selectedColor5 = getSelectedColor();
            m66507c(selectedColor4, selectedColor5);
            this.f72488n = Integer.valueOf(selectedColor5);
            setColorToSliders(selectedColor5);
            m66504l();
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        m66504l();
        this.f72493s = m66501e(this.f72488n.intValue());
    }

    public void setAlphaSlider(AlphaSlider alphaSlider) {
        this.f72497w = alphaSlider;
        if (alphaSlider != null) {
            alphaSlider.setColorPicker(this);
            this.f72497w.setColor(getSelectedColor());
        }
    }

    public void setAlphaValue(float f3) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.f72484j = f3;
        Integer numValueOf = Integer.valueOf(Color.HSVToColor(Utils.m66516b(f3), this.f72493s.m66492c(this.f72483i)));
        this.f72488n = numValueOf;
        EditText editText = this.f72498x;
        if (editText != null) {
            editText.setText(Utils.m66519e(numValueOf.intValue(), this.f72497w != null));
        }
        LightnessSlider lightnessSlider = this.f72496v;
        if (lightnessSlider != null && (num = this.f72488n) != null) {
            lightnessSlider.setColor(num.intValue());
        }
        m66507c(selectedColor, this.f72488n.intValue());
        m66504l();
        invalidate();
    }

    public void setColorEdit(EditText editText) {
        this.f72498x = editText;
        if (editText != null) {
            editText.setVisibility(0);
            this.f72498x.addTextChangedListener(this.f72499y);
            setColorEditTextColor(this.f72489o.intValue());
        }
    }

    public void setColorEditTextColor(int i3) {
        this.f72489o = Integer.valueOf(i3);
        EditText editText = this.f72498x;
        if (editText != null) {
            editText.setTextColor(i3);
        }
    }

    public void setDensity(int i3) {
        this.f72482h = Math.max(2, i3);
        invalidate();
    }

    public void setLightness(float f3) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.f72483i = f3;
        if (this.f72493s != null) {
            Integer numValueOf = Integer.valueOf(Color.HSVToColor(Utils.m66516b(this.f72484j), this.f72493s.m66492c(f3)));
            this.f72488n = numValueOf;
            EditText editText = this.f72498x;
            if (editText != null) {
                editText.setText(Utils.m66519e(numValueOf.intValue(), this.f72497w != null));
            }
            AlphaSlider alphaSlider = this.f72497w;
            if (alphaSlider != null && (num = this.f72488n) != null) {
                alphaSlider.setColor(num.intValue());
            }
            m66507c(selectedColor, this.f72488n.intValue());
            m66504l();
            invalidate();
        }
    }

    public void setLightnessSlider(LightnessSlider lightnessSlider) {
        this.f72496v = lightnessSlider;
        if (lightnessSlider != null) {
            lightnessSlider.setColorPicker(this);
            this.f72496v.setColor(getSelectedColor());
        }
    }

    public void setRenderer(ColorWheelRenderer colorWheelRenderer) {
        this.f72474A = colorWheelRenderer;
        invalidate();
    }

    public void setSelectedColor(int i3) {
        Integer[] numArr = this.f72486l;
        if (numArr == null || numArr.length < i3) {
            return;
        }
        this.f72487m = i3;
        setHighlightedColor(i3);
        Integer num = this.f72486l[i3];
        if (num == null) {
            return;
        }
        m66508h(num.intValue(), true);
    }

    public void setShowBorder(boolean z2) {
        this.f72481g = z2;
    }
}
