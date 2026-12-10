package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.p346my.target.nativeads.constants.NativeAdColor;
import com.p346my.target.nativeads.views.MediaAdView;

/* JADX INFO: renamed from: com.my.target.pa */
/* JADX INFO: loaded from: classes3.dex */
public class C17979pa extends RelativeLayout {

    /* JADX INFO: renamed from: g */
    public static final int f128818g = C17881ka.m117173c();

    /* JADX INFO: renamed from: h */
    public static final int f128819h = C17881ka.m117173c();

    /* JADX INFO: renamed from: a */
    public final ViewOnTouchListenerC17871k0 f128820a;

    /* JADX INFO: renamed from: b */
    public final Button f128821b;

    /* JADX INFO: renamed from: c */
    public final C17888l0 f128822c;

    /* JADX INFO: renamed from: d */
    public final C18037t1 f128823d;

    /* JADX INFO: renamed from: e */
    public final C17881ka f128824e;

    /* JADX INFO: renamed from: f */
    public final boolean f128825f;

    public C17979pa(Context context, C17881ka c17881ka, boolean z2) {
        super(context);
        this.f128824e = c17881ka;
        this.f128825f = z2;
        C18037t1 c18037t1 = new C18037t1(context, c17881ka, z2);
        this.f128823d = c18037t1;
        C17881ka.m117172b(c18037t1, "footer_layout");
        ViewOnTouchListenerC17871k0 viewOnTouchListenerC17871k0 = new ViewOnTouchListenerC17871k0(context, c17881ka, z2);
        this.f128820a = viewOnTouchListenerC17871k0;
        C17881ka.m117172b(viewOnTouchListenerC17871k0, "body_layout");
        Button button = new Button(context);
        this.f128821b = button;
        C17881ka.m117172b(button, "cta_button");
        C17888l0 c17888l0 = new C17888l0(context);
        this.f128822c = c17888l0;
        C17881ka.m117172b(c17888l0, "age_bordering");
    }

    /* JADX INFO: renamed from: a */
    public void m117606a(int i3, int i4, boolean z2) {
        Button button;
        float f3;
        int iMax = Math.max(i4, i3) / 8;
        this.f128820a.m117098a(z2);
        this.f128823d.m117949a();
        View view = new View(getContext());
        view.setBackgroundColor(-5592406);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, 1));
        C18037t1 c18037t1 = this.f128823d;
        int i5 = f128818g;
        c18037t1.setId(i5);
        this.f128823d.m117950a(iMax, z2);
        this.f128821b.setPadding(this.f128824e.m117183b(15), 0, this.f128824e.m117183b(15), 0);
        this.f128821b.setMinimumWidth(this.f128824e.m117183b(100));
        this.f128821b.setTransformationMethod(null);
        this.f128821b.setSingleLine();
        this.f128821b.setEllipsize(TextUtils.TruncateAt.END);
        this.f128822c.m117202a(1, -7829368);
        this.f128822c.setPadding(this.f128824e.m117183b(2), 0, 0, 0);
        this.f128822c.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.f128822c.setMaxEms(5);
        this.f128822c.m117203a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f128824e.m117183b(3));
        this.f128822c.setBackgroundColor(1711276032);
        ViewOnTouchListenerC17871k0 viewOnTouchListenerC17871k0 = this.f128820a;
        int i6 = f128819h;
        viewOnTouchListenerC17871k0.setId(i6);
        if (z2) {
            this.f128820a.setPadding(this.f128824e.m117183b(4), this.f128824e.m117183b(4), this.f128824e.m117183b(4), this.f128824e.m117183b(4));
        } else {
            this.f128820a.setPadding(this.f128824e.m117183b(16), this.f128824e.m117183b(16), this.f128824e.m117183b(16), this.f128824e.m117183b(16));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(2, i5);
        this.f128820a.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        C17881ka c17881ka = this.f128824e;
        layoutParams2.setMargins(this.f128824e.m117183b(16), z2 ? c17881ka.m117183b(8) : c17881ka.m117183b(16), this.f128824e.m117183b(16), this.f128824e.m117183b(4));
        layoutParams2.addRule(21, -1);
        this.f128822c.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, this.f128825f ? this.f128824e.m117183b(64) : this.f128824e.m117183b(52));
        layoutParams3.addRule(14, -1);
        layoutParams3.addRule(8, i6);
        int i7 = -this.f128824e.m117183b(52);
        layoutParams3.bottomMargin = z2 ? (int) (((double) i7) / 1.5d) : i7 / 2;
        this.f128821b.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, iMax);
        layoutParams4.addRule(12, -1);
        this.f128823d.setLayoutParams(layoutParams4);
        addView(this.f128820a);
        addView(view);
        addView(this.f128822c);
        addView(this.f128823d);
        addView(this.f128821b);
        setClickable(true);
        if (this.f128825f) {
            button = this.f128821b;
            f3 = 32.0f;
        } else {
            button = this.f128821b;
            f3 = 22.0f;
        }
        button.setTextSize(2, f3);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117607a(InterfaceC18026s7 interfaceC18026s7, View view) {
        interfaceC18026s7.onBannerClick(view, view == this.f128821b ? 2 : 1);
    }

    /* JADX INFO: renamed from: a */
    public void m117608a(final C18100x0 c18100x0, final InterfaceC18026s7 interfaceC18026s7) {
        Button button;
        boolean z2;
        final View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.my.target.de
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128010b.m117607a(interfaceC18026s7, view);
            }
        };
        this.f128820a.m117097a(c18100x0, onClickListener);
        if (c18100x0.f129443m) {
            this.f128821b.setOnClickListener(onClickListener);
            return;
        }
        if (c18100x0.f129437g) {
            this.f128821b.setOnClickListener(onClickListener);
            button = this.f128821b;
            z2 = true;
        } else {
            this.f128821b.setOnClickListener(null);
            button = this.f128821b;
            z2 = false;
        }
        button.setEnabled(z2);
        this.f128822c.setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.ee
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f128079b.m117609a(c18100x0, onClickListener, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m117609a(C18100x0 c18100x0, View.OnClickListener onClickListener, View view, MotionEvent motionEvent) {
        if (!c18100x0.f129438h) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f128820a.setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            this.f128820a.setBackgroundColor(-1);
            onClickListener.onClick(view);
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    public void setBanner(@NonNull C17720b4 c17720b4) {
        this.f128820a.setBanner(c17720b4);
        this.f128821b.setText(c17720b4.getCtaText());
        this.f128823d.setBackgroundColor(-39322);
        if (TextUtils.isEmpty(c17720b4.getAgeRestrictions())) {
            this.f128822c.setVisibility(8);
        } else {
            this.f128822c.setText(c17720b4.getAgeRestrictions());
        }
        C17881ka.m117171b(this.f128821b, -16733198, -16746839, this.f128824e.m117183b(2));
        this.f128821b.setTextColor(-1);
    }
}
