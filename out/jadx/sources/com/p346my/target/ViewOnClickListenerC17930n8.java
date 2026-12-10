package com.p346my.target;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.n8 */
/* JADX INFO: loaded from: classes13.dex */
public class ViewOnClickListenerC17930n8 extends ViewGroup implements InterfaceC17913m8, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final C17995q9 f128615a;

    /* JADX INFO: renamed from: b */
    public final C17978p9 f128616b;

    /* JADX INFO: renamed from: c */
    public final TextView f128617c;

    /* JADX INFO: renamed from: d */
    public final TextView f128618d;

    /* JADX INFO: renamed from: e */
    public final TextView f128619e;

    /* JADX INFO: renamed from: f */
    public final TextView f128620f;

    /* JADX INFO: renamed from: g */
    public final TextView f128621g;

    /* JADX INFO: renamed from: h */
    public final Button f128622h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC17913m8.a f128623i;

    /* JADX INFO: renamed from: j */
    public final int f128624j;

    /* JADX INFO: renamed from: k */
    public final int f128625k;

    /* JADX INFO: renamed from: l */
    public final int f128626l;

    /* JADX INFO: renamed from: m */
    public final int f128627m;

    /* JADX INFO: renamed from: n */
    public final int f128628n;

    /* JADX INFO: renamed from: o */
    public final int f128629o;

    /* JADX INFO: renamed from: p */
    public final int f128630p;

    /* JADX INFO: renamed from: q */
    public final C17778e9 f128631q;

    /* JADX INFO: renamed from: r */
    public final int f128632r;

    /* JADX INFO: renamed from: s */
    public final int f128633s;

    /* JADX INFO: renamed from: t */
    public final int f128634t;

    /* JADX INFO: renamed from: u */
    public b f128635u;

    /* JADX INFO: renamed from: v */
    public boolean f128636v;

    /* JADX INFO: renamed from: com.my.target.n8$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f128637a;

        static {
            int[] iArr = new int[b.values().length];
            f128637a = iArr;
            try {
                iArr[b.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f128637a[b.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f128637a[b.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.n8$b */
    /* JADX INFO: loaded from: classes8.dex */
    public enum b {
        PORTRAIT,
        LANDSCAPE,
        SQUARE
    }

    public ViewOnClickListenerC17930n8(C17778e9 c17778e9, Context context, InterfaceC17913m8.a aVar) {
        super(context);
        this.f128635u = b.PORTRAIT;
        this.f128623i = aVar;
        this.f128631q = c17778e9;
        this.f128624j = c17778e9.m116726a(C17778e9.f128029F);
        this.f128625k = c17778e9.m116726a(C17778e9.f128030G);
        this.f128634t = c17778e9.m116726a(C17778e9.f128031H);
        this.f128626l = c17778e9.m116726a(C17778e9.f128032I);
        this.f128627m = c17778e9.m116726a(C17778e9.f128061o);
        this.f128628n = c17778e9.m116726a(C17778e9.f128060n);
        int iM116726a = c17778e9.m116726a(C17778e9.f128037N);
        this.f128632r = iM116726a;
        int iM116726a2 = c17778e9.m116726a(C17778e9.f128044U);
        this.f128629o = iM116726a2;
        this.f128630p = c17778e9.m116726a(C17778e9.f128043T);
        this.f128633s = C17881ka.m117156a(iM116726a, context);
        C17995q9 c17995q9 = new C17995q9(context);
        this.f128615a = c17995q9;
        C17978p9 c17978p9 = new C17978p9(context);
        this.f128616b = c17978p9;
        TextView textView = new TextView(context);
        this.f128617c = textView;
        textView.setMaxLines(1);
        textView.setTextSize(1, c17778e9.m116726a(C17778e9.f128033J));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        TextView textView2 = new TextView(context);
        this.f128618d = textView2;
        textView2.setTextSize(1, c17778e9.m116726a(C17778e9.f128035L));
        textView2.setMaxLines(c17778e9.m116726a(C17778e9.f128036M));
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        TextView textView3 = new TextView(context);
        this.f128619e = textView3;
        float f3 = iM116726a;
        textView3.setTextSize(1, f3);
        textView3.setEllipsize(truncateAt);
        textView3.setLines(1);
        textView3.setIncludeFontPadding(false);
        TextView textView4 = new TextView(context);
        this.f128620f = textView4;
        textView4.setTextSize(1, f3);
        textView4.setIncludeFontPadding(false);
        Button button = new Button(context);
        this.f128622h = button;
        button.setLines(1);
        button.setTextSize(1, c17778e9.m116726a(C17778e9.f128069w));
        button.setEllipsize(truncateAt);
        button.setMinimumWidth(iM116726a2);
        button.setIncludeFontPadding(false);
        int iM116726a3 = c17778e9.m116726a(C17778e9.f128070x);
        int i3 = iM116726a3 * 2;
        button.setPadding(i3, iM116726a3, i3, iM116726a3);
        TextView textView5 = new TextView(context);
        this.f128621g = textView5;
        textView5.setPadding(c17778e9.m116726a(C17778e9.f128071y), 0, 0, 0);
        textView5.setTextColor(-1);
        textView5.setMaxLines(c17778e9.m116726a(C17778e9.f128025B));
        textView5.setIncludeFontPadding(false);
        textView5.setTextSize(1, c17778e9.m116726a(C17778e9.f128026C));
        C17881ka.m117165a(c17995q9, "panel_icon");
        C17881ka.m117165a(textView, "panel_title");
        C17881ka.m117165a(textView2, "panel_description");
        C17881ka.m117165a(textView3, "panel_domain");
        C17881ka.m117165a(textView4, "panel_rating");
        C17881ka.m117165a(button, "panel_cta");
        C17881ka.m117165a(textView5, "age_bordering");
        addView(c17995q9);
        addView(c17978p9);
        addView(textView);
        addView(textView2);
        addView(textView3);
        addView(textView4);
        addView(button);
        addView(textView5);
    }

    private void setClickArea(@NonNull C18100x0 c18100x0) {
        View view;
        if (c18100x0.f129443m) {
            setOnClickListener(this);
            view = this.f128622h;
        } else {
            if (c18100x0.f129437g) {
                this.f128622h.setOnClickListener(this);
            } else {
                this.f128622h.setEnabled(false);
            }
            if (c18100x0.f129442l) {
                setOnClickListener(this);
            } else {
                setOnClickListener(null);
            }
            if (c18100x0.f129431a) {
                this.f128617c.setOnClickListener(this);
            } else {
                this.f128617c.setOnClickListener(null);
            }
            if (c18100x0.f129433c) {
                this.f128615a.setOnClickListener(this);
            } else {
                this.f128615a.setOnClickListener(null);
            }
            if (c18100x0.f129432b) {
                this.f128618d.setOnClickListener(this);
            } else {
                this.f128618d.setOnClickListener(null);
            }
            if (c18100x0.f129435e) {
                this.f128620f.setOnClickListener(this);
                this.f128616b.setOnClickListener(this);
            } else {
                this.f128620f.setOnClickListener(null);
                this.f128616b.setOnClickListener(null);
            }
            if (c18100x0.f129440j) {
                this.f128619e.setOnClickListener(this);
            } else {
                this.f128619e.setOnClickListener(null);
            }
            if (!c18100x0.f129438h) {
                this.f128621g.setOnClickListener(null);
                return;
            }
            view = this.f128621g;
        }
        view.setOnClickListener(this);
    }

    @Override // com.p346my.target.InterfaceC17913m8
    /* JADX INFO: renamed from: a */
    public View mo117345a() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m117416a(int i3, int i4) {
        this.f128617c.setGravity(1);
        this.f128618d.setGravity(1);
        this.f128618d.setVisibility(0);
        this.f128622h.setVisibility(0);
        this.f128621g.setVisibility(8);
        this.f128617c.setTypeface(Typeface.defaultFromStyle(0));
        this.f128617c.setTextSize(1, this.f128631q.m116726a(C17778e9.f128034K));
        this.f128622h.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f128630p, 1073741824));
        C17881ka.m117162a(this.f128617c, i4, i4, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f128618d, i4, i4, Integer.MIN_VALUE);
        setMeasuredDimension(i3, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m117417a(int i3, int i4, int i5) {
        C17995q9 c17995q9 = this.f128615a;
        int i6 = this.f128625k;
        C17881ka.m117176c(c17995q9, i6, i6);
        int right = this.f128615a.getRight() + (this.f128625k / 2);
        int iM117158a = C17881ka.m117158a(this.f128620f.getMeasuredHeight(), i5, i4);
        int iM117158a2 = C17881ka.m117158a(i3 + this.f128625k, this.f128615a.getTop());
        if (this.f128615a.getMeasuredHeight() > 0) {
            iM117158a2 += (((this.f128615a.getMeasuredHeight() - this.f128617c.getMeasuredHeight()) - this.f128626l) - iM117158a) / 2;
        }
        TextView textView = this.f128617c;
        textView.layout(right, iM117158a2, textView.getMeasuredWidth() + right, this.f128617c.getMeasuredHeight() + iM117158a2);
        C17881ka.m117160a(this.f128617c.getBottom() + this.f128626l, right, this.f128617c.getBottom() + this.f128626l + iM117158a, this.f128625k / 4, this.f128616b, this.f128620f, this.f128619e);
        C17881ka.m117181e(this.f128621g, this.f128617c.getBottom(), this.f128617c.getRight() + this.f128626l);
    }

    /* JADX INFO: renamed from: a */
    public final void m117418a(int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int measuredHeight = this.f128615a.getMeasuredHeight();
        if (measuredHeight > 0) {
            i7 = measuredHeight;
            i8 = 1;
        } else {
            i7 = 0;
            i8 = 0;
        }
        int measuredHeight2 = this.f128617c.getMeasuredHeight();
        if (measuredHeight2 > 0) {
            i8++;
            i7 += measuredHeight2;
        }
        int measuredHeight3 = this.f128618d.getMeasuredHeight();
        if (measuredHeight3 > 0) {
            i8++;
            i7 += measuredHeight3;
        }
        int iMax = Math.max(this.f128616b.getMeasuredHeight(), this.f128619e.getMeasuredHeight());
        if (iMax > 0) {
            i8++;
            i7 += iMax;
        }
        int measuredHeight4 = this.f128622h.getMeasuredHeight();
        if (measuredHeight4 > 0) {
            i8++;
            i7 += measuredHeight4;
        }
        int i9 = (i6 - i4) - i7;
        int iM117155a = C17881ka.m117155a(this.f128626l, this.f128625k, i9 / i8);
        int i10 = (i9 - (i8 * iM117155a)) / 2;
        int i11 = i5 - i3;
        C17881ka.m117163a(this.f128615a, 0, i10, i11, measuredHeight + i10);
        int iM117158a = C17881ka.m117158a(i10, this.f128615a.getBottom() + iM117155a);
        C17881ka.m117163a(this.f128617c, 0, iM117158a, i11, measuredHeight2 + iM117158a);
        int iM117158a2 = C17881ka.m117158a(iM117158a, this.f128617c.getBottom() + iM117155a);
        C17881ka.m117163a(this.f128618d, 0, iM117158a2, i11, measuredHeight3 + iM117158a2);
        int iM117158a3 = C17881ka.m117158a(iM117158a2, this.f128618d.getBottom() + iM117155a);
        int measuredWidth = ((i11 - this.f128620f.getMeasuredWidth()) - this.f128616b.getMeasuredWidth()) - this.f128619e.getMeasuredWidth();
        int i12 = this.f128626l;
        C17881ka.m117160a(iM117158a3, (measuredWidth - (i12 * 2)) / 2, iMax + iM117158a3, i12, this.f128616b, this.f128620f, this.f128619e);
        int iM117158a4 = C17881ka.m117158a(iM117158a3, this.f128619e.getBottom(), this.f128616b.getBottom()) + iM117155a;
        C17881ka.m117163a(this.f128622h, 0, iM117158a4, i11, measuredHeight4 + iM117158a4);
    }

    /* JADX INFO: renamed from: a */
    public final void m117419a(int i3, int i4, int i5, int i6, int i7, int i8) {
        C17995q9 c17995q9 = this.f128615a;
        int i9 = i6 - i4;
        int i10 = this.f128634t;
        C17881ka.m117181e(c17995q9, i9 - i10, i10);
        Button button = this.f128622h;
        int i11 = this.f128634t;
        C17881ka.m117178d(button, i9 - i11, (i5 - i3) - i11);
        int right = this.f128615a.getRight() + this.f128625k;
        int iM117158a = C17881ka.m117158a(this.f128620f.getMeasuredHeight(), i8, i7);
        int iM117158a2 = C17881ka.m117158a(this.f128615a.getTop(), this.f128626l) + ((((this.f128615a.getMeasuredHeight() - this.f128617c.getMeasuredHeight()) - this.f128626l) - iM117158a) / 2);
        TextView textView = this.f128617c;
        textView.layout(right, iM117158a2, textView.getMeasuredWidth() + right, this.f128617c.getMeasuredHeight() + iM117158a2);
        C17881ka.m117160a(this.f128617c.getBottom() + this.f128626l, right, this.f128617c.getBottom() + this.f128626l + iM117158a, this.f128625k / 4, this.f128616b, this.f128620f, this.f128619e);
        C17881ka.m117181e(this.f128621g, this.f128617c.getBottom(), this.f128617c.getRight() + (this.f128625k / 2));
    }

    /* JADX INFO: renamed from: b */
    public final void m117420b(int i3, int i4, int i5) {
        this.f128617c.setGravity(8388611);
        this.f128618d.setVisibility(8);
        this.f128622h.setVisibility(0);
        this.f128617c.setTextSize(this.f128631q.m116726a(C17778e9.f128034K));
        this.f128621g.setVisibility(0);
        TextView textView = this.f128617c;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f128617c.setTextSize(1, this.f128631q.m116726a(C17778e9.f128033J));
        this.f128622h.measure(View.MeasureSpec.makeMeasureSpec(i4 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f128630p, 1073741824));
        C17881ka.m117162a(this.f128621g, i4, i5, Integer.MIN_VALUE);
        int measuredWidth = i4 - ((((this.f128615a.getMeasuredWidth() + this.f128622h.getMeasuredWidth()) + (this.f128625k * 2)) + this.f128621g.getMeasuredWidth()) + this.f128626l);
        C17881ka.m117162a(this.f128617c, measuredWidth, i5, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f128619e, measuredWidth, i5, Integer.MIN_VALUE);
        int measuredHeight = this.f128622h.getMeasuredHeight() + (this.f128634t * 2);
        if (this.f128636v) {
            measuredHeight += this.f128628n;
        }
        setMeasuredDimension(i3, measuredHeight);
    }

    /* JADX INFO: renamed from: c */
    public final void m117421c(int i3, int i4, int i5) {
        this.f128617c.setGravity(8388611);
        this.f128618d.setVisibility(8);
        this.f128622h.setVisibility(8);
        this.f128621g.setVisibility(0);
        TextView textView = this.f128617c;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f128617c.setTextSize(1, this.f128631q.m116726a(C17778e9.f128033J));
        C17881ka.m117162a(this.f128621g, i4, i5, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f128617c, ((i4 - this.f128615a.getMeasuredWidth()) - (this.f128625k * 2)) - this.f128621g.getMeasuredWidth(), this.f128615a.getMeasuredHeight() - (this.f128626l * 2), Integer.MIN_VALUE);
        setMeasuredDimension(i3, C17881ka.m117158a(this.f128615a.getMeasuredHeight() + (this.f128625k * 2), this.f128617c.getMeasuredHeight() + C17881ka.m117158a(this.f128632r, this.f128619e.getMeasuredHeight()) + this.f128625k));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f128623i.mo117346a(null, 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredHeight = this.f128619e.getMeasuredHeight();
        int measuredHeight2 = this.f128616b.getMeasuredHeight();
        int i7 = a.f128637a[this.f128635u.ordinal()];
        if (i7 == 1) {
            m117418a(i3, i4, i5, i6);
        } else if (i7 != 3) {
            m117417a(i4, measuredHeight, measuredHeight2);
        } else {
            m117419a(i3, i4, i5, i6, measuredHeight, measuredHeight2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        b bVar;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int i5 = this.f128625k * 2;
        int i6 = size - i5;
        int i7 = size2 - i5;
        if (i6 == i7) {
            bVar = b.SQUARE;
        } else {
            bVar = i6 > i7 ? b.LANDSCAPE : b.PORTRAIT;
        }
        this.f128635u = bVar;
        C17995q9 c17995q9 = this.f128615a;
        int i8 = this.f128624j;
        C17881ka.m117162a(c17995q9, i8, i8, 1073741824);
        if (this.f128620f.getVisibility() != 8) {
            C17881ka.m117162a(this.f128620f, (i6 - this.f128615a.getMeasuredWidth()) - this.f128626l, i7, Integer.MIN_VALUE);
            C17978p9 c17978p9 = this.f128616b;
            int i9 = this.f128633s;
            C17881ka.m117162a(c17978p9, i9, i9, 1073741824);
        }
        if (this.f128619e.getVisibility() != 8) {
            C17881ka.m117162a(this.f128619e, (i6 - this.f128615a.getMeasuredWidth()) - (this.f128625k * 2), i7, Integer.MIN_VALUE);
        }
        b bVar2 = this.f128635u;
        if (bVar2 == b.SQUARE) {
            int i10 = this.f128634t * 2;
            m117416a(size - i10, i6 - i10);
        } else if (bVar2 == b.LANDSCAPE) {
            m117420b(size, i6, i7);
        } else {
            m117421c(size, i6, i7);
        }
    }

    @Override // com.p346my.target.InterfaceC17913m8
    public void setBanner(@NonNull C17720b4 c17720b4) {
        C18010r8 promoStyleSettings = c17720b4.getPromoStyleSettings();
        int iM117786j = promoStyleSettings.m117786j();
        this.f128617c.setTextColor(promoStyleSettings.m117787k());
        this.f128618d.setTextColor(iM117786j);
        this.f128619e.setTextColor(iM117786j);
        this.f128620f.setTextColor(iM117786j);
        this.f128616b.setColor(iM117786j);
        this.f128636v = c17720b4.getVideoBanner() != null;
        this.f128615a.setImageData(c17720b4.getIcon());
        this.f128617c.setText(c17720b4.getTitle());
        this.f128618d.setText(c17720b4.getDescription());
        if (c17720b4.getNavigationType().equals("store")) {
            this.f128619e.setVisibility(8);
            if (c17720b4.getRating() > 0.0f) {
                this.f128620f.setVisibility(0);
                String strValueOf = String.valueOf(c17720b4.getRating());
                if (strValueOf.length() > 3) {
                    strValueOf = strValueOf.substring(0, 3);
                }
                this.f128620f.setText(strValueOf);
            } else {
                this.f128620f.setVisibility(8);
            }
        } else {
            this.f128620f.setVisibility(8);
            this.f128619e.setVisibility(0);
            this.f128619e.setText(c17720b4.getDomain());
            this.f128619e.setTextColor(promoStyleSettings.m117780g());
        }
        this.f128622h.setText(c17720b4.getCtaText());
        C17881ka.m117171b(this.f128622h, promoStyleSettings.m117774d(), promoStyleSettings.m117778f(), this.f128627m);
        this.f128622h.setTextColor(promoStyleSettings.m117786j());
        setClickArea(c17720b4.getClickArea());
        this.f128621g.setText(c17720b4.getAgeRestrictions());
    }
}
