package com.p346my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.w0 */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnTouchListenerC18084w0 extends ViewGroup implements View.OnTouchListener, InterfaceC18088w4 {

    /* JADX INFO: renamed from: a */
    public final TextView f129374a;

    /* JADX INFO: renamed from: b */
    public final TextView f129375b;

    /* JADX INFO: renamed from: c */
    public final TextView f129376c;

    /* JADX INFO: renamed from: d */
    public final C17907m2 f129377d;

    /* JADX INFO: renamed from: e */
    public final C17881ka f129378e;

    /* JADX INFO: renamed from: f */
    public final C17995q9 f129379f;

    /* JADX INFO: renamed from: g */
    public final C18068v0 f129380g;

    /* JADX INFO: renamed from: h */
    public final HashMap f129381h;

    /* JADX INFO: renamed from: i */
    public final C17836i f129382i;

    /* JADX INFO: renamed from: j */
    public final Button f129383j;

    /* JADX INFO: renamed from: k */
    public final int f129384k;

    /* JADX INFO: renamed from: l */
    public final int f129385l;

    /* JADX INFO: renamed from: m */
    public final int f129386m;

    /* JADX INFO: renamed from: n */
    public final boolean f129387n;

    /* JADX INFO: renamed from: o */
    public final double f129388o;

    /* JADX INFO: renamed from: p */
    public InterfaceC18088w4.a f129389p;

    /* JADX INFO: renamed from: com.my.target.w0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC18088w4.a aVar = ViewOnTouchListenerC18084w0.this.f129389p;
            if (aVar != null) {
                aVar.mo117895c();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.w0$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo116915a(C18039t3 c18039t3, int i3);

        /* JADX INFO: renamed from: a */
        void mo116916a(List list);
    }

    public ViewOnTouchListenerC18084w0(Context context) {
        super(context);
        C17881ka.m117161a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
        boolean z2 = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        this.f129387n = z2;
        this.f129388o = z2 ? 0.5d : 0.7d;
        C17907m2 c17907m2 = new C17907m2(context);
        this.f129377d = c17907m2;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f129378e = c17881kaM117180e;
        TextView textView = new TextView(context);
        this.f129374a = textView;
        TextView textView2 = new TextView(context);
        this.f129375b = textView2;
        TextView textView3 = new TextView(context);
        this.f129376c = textView3;
        C17995q9 c17995q9 = new C17995q9(context);
        this.f129379f = c17995q9;
        Button button = new Button(context);
        this.f129383j = button;
        C18068v0 c18068v0 = new C18068v0(context);
        this.f129380g = c18068v0;
        c17907m2.setContentDescription(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        c17907m2.setVisibility(4);
        c17995q9.setContentDescription("icon");
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setLines(1);
        textView2.setEllipsize(truncateAt);
        textView3.setTextColor(-16777216);
        button.setPadding(c17881kaM117180e.m117183b(15), c17881kaM117180e.m117183b(10), c17881kaM117180e.m117183b(15), c17881kaM117180e.m117183b(10));
        button.setMinimumWidth(c17881kaM117180e.m117183b(100));
        button.setMaxEms(12);
        button.setTransformationMethod(null);
        button.setSingleLine();
        button.setTextSize(18.0f);
        button.setEllipsize(truncateAt);
        button.setElevation(c17881kaM117180e.m117183b(2));
        C17881ka.m117171b(button, -16733198, -16746839, c17881kaM117180e.m117183b(2));
        button.setTextColor(-1);
        c18068v0.setPadding(0, 0, 0, c17881kaM117180e.m117183b(8));
        c18068v0.setSideSlidesMargins(c17881kaM117180e.m117183b(10));
        if (z2) {
            int iM117183b = c17881kaM117180e.m117183b(18);
            this.f129385l = iM117183b;
            this.f129384k = iM117183b;
            textView.setTextSize(c17881kaM117180e.m117184d(24));
            textView3.setTextSize(c17881kaM117180e.m117184d(20));
            textView2.setTextSize(c17881kaM117180e.m117184d(20));
            this.f129386m = c17881kaM117180e.m117183b(96);
            textView.setTypeface(null, 1);
        } else {
            this.f129384k = c17881kaM117180e.m117183b(12);
            this.f129385l = c17881kaM117180e.m117183b(10);
            textView.setTextSize(22.0f);
            textView3.setTextSize(18.0f);
            textView2.setTextSize(18.0f);
            this.f129386m = c17881kaM117180e.m117183b(64);
        }
        C17836i c17836i = new C17836i(context);
        this.f129382i = c17836i;
        C17881ka.m117172b(this, "ad_view");
        C17881ka.m117172b(textView, "title_text");
        C17881ka.m117172b(textView3, "description_text");
        C17881ka.m117172b(c17995q9, "icon_image");
        C17881ka.m117172b(c17907m2, "close_button");
        C17881ka.m117172b(textView2, "category_text");
        addView(c18068v0);
        addView(c17995q9);
        addView(textView);
        addView(textView2);
        addView(c17836i);
        addView(textView3);
        addView(c17907m2);
        addView(button);
        this.f129381h = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private void m118127a(C17732c c17732c) {
        this.f129382i.setImageBitmap(c17732c.m116544c().getBitmap());
        this.f129382i.setOnClickListener(new a());
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118128a(View view) {
        InterfaceC18088w4.a aVar = this.f129389p;
        if (aVar != null) {
            aVar.mo117894a(1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m118129b(View view) {
        InterfaceC18088w4.a aVar = this.f129389p;
        if (aVar != null) {
            aVar.mo117894a(2);
        }
    }

    @Override // com.p346my.target.InterfaceC18088w4
    /* JADX INFO: renamed from: d */
    public void mo117011d() {
        this.f129377d.setVisibility(0);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getCloseButton() {
        return this.f129377d;
    }

    @NonNull
    public int[] getNumbersOfCurrentShowingCards() {
        int iFindFirstVisibleItemPosition = this.f129380g.getCardLayoutManager().findFirstVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.f129380g.getCardLayoutManager().findLastCompletelyVisibleItemPosition();
        int i3 = 0;
        if (iFindFirstVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
            return new int[0];
        }
        int i4 = (iFindLastCompletelyVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i4];
        while (i3 < i4) {
            iArr[i3] = iFindFirstVisibleItemPosition;
            i3++;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        C17907m2 c17907m2 = this.f129377d;
        c17907m2.layout(i5 - c17907m2.getMeasuredWidth(), i4, i5, this.f129377d.getMeasuredHeight() + i4);
        C17881ka.m117163a(this.f129382i, this.f129377d.getLeft() - this.f129382i.getMeasuredWidth(), this.f129377d.getTop(), this.f129377d.getLeft(), this.f129377d.getBottom());
        if (i9 > i8 || this.f129387n) {
            int bottom = this.f129377d.getBottom();
            int measuredHeight = this.f129380g.getMeasuredHeight() + Math.max(this.f129374a.getMeasuredHeight() + this.f129375b.getMeasuredHeight(), this.f129379f.getMeasuredHeight()) + this.f129376c.getMeasuredHeight();
            int i10 = this.f129385l;
            int i11 = measuredHeight + (i10 * 2);
            if (i11 < i9 && (i7 = (i9 - i11) / 2) > bottom) {
                bottom = i7;
            }
            C17995q9 c17995q9 = this.f129379f;
            c17995q9.layout(i10 + i3, bottom, c17995q9.getMeasuredWidth() + i3 + this.f129385l, i4 + this.f129379f.getMeasuredHeight() + bottom);
            this.f129374a.layout(this.f129379f.getRight(), bottom, this.f129379f.getRight() + this.f129374a.getMeasuredWidth(), this.f129374a.getMeasuredHeight() + bottom);
            this.f129375b.layout(this.f129379f.getRight(), this.f129374a.getBottom(), this.f129379f.getRight() + this.f129375b.getMeasuredWidth(), this.f129374a.getBottom() + this.f129375b.getMeasuredHeight());
            int iMax = Math.max(Math.max(this.f129379f.getBottom(), this.f129375b.getBottom()), this.f129374a.getBottom());
            TextView textView = this.f129376c;
            int i12 = this.f129385l + i3;
            textView.layout(i12, iMax, textView.getMeasuredWidth() + i12, this.f129376c.getMeasuredHeight() + iMax);
            int iMax2 = Math.max(iMax, this.f129376c.getBottom());
            int i13 = this.f129385l;
            int i14 = iMax2 + i13;
            C18068v0 c18068v0 = this.f129380g;
            c18068v0.layout(i3 + i13, i14, i5, c18068v0.getMeasuredHeight() + i14);
            this.f129380g.m118052a(!this.f129387n);
            return;
        }
        this.f129380g.m118052a(false);
        C17995q9 c17995q10 = this.f129379f;
        int i15 = this.f129385l;
        c17995q10.layout(i15, (i6 - i15) - c17995q10.getMeasuredHeight(), this.f129385l + this.f129379f.getMeasuredWidth(), i6 - this.f129385l);
        int iMax3 = ((Math.max(this.f129379f.getMeasuredHeight(), this.f129383j.getMeasuredHeight()) - this.f129374a.getMeasuredHeight()) - this.f129375b.getMeasuredHeight()) / 2;
        if (iMax3 < 0) {
            iMax3 = 0;
        }
        this.f129375b.layout(this.f129379f.getRight(), ((i6 - this.f129385l) - iMax3) - this.f129375b.getMeasuredHeight(), this.f129379f.getRight() + this.f129375b.getMeasuredWidth(), (i6 - this.f129385l) - iMax3);
        this.f129374a.layout(this.f129379f.getRight(), this.f129375b.getTop() - this.f129374a.getMeasuredHeight(), this.f129379f.getRight() + this.f129374a.getMeasuredWidth(), this.f129375b.getTop());
        int iMax4 = (Math.max(this.f129379f.getMeasuredHeight(), this.f129374a.getMeasuredHeight() + this.f129375b.getMeasuredHeight()) - this.f129383j.getMeasuredHeight()) / 2;
        if (iMax4 < 0) {
            iMax4 = 0;
        }
        Button button = this.f129383j;
        int measuredWidth = (i5 - this.f129385l) - button.getMeasuredWidth();
        int measuredHeight2 = ((i6 - this.f129385l) - iMax4) - this.f129383j.getMeasuredHeight();
        int i16 = this.f129385l;
        button.layout(measuredWidth, measuredHeight2, i5 - i16, (i6 - i16) - iMax4);
        C18068v0 c18068v1 = this.f129380g;
        int i17 = this.f129385l;
        c18068v1.layout(i17, i17, i5, c18068v1.getMeasuredHeight() + i17);
        this.f129376c.layout(0, 0, 0, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        C18068v0 c18068v0;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        this.f129377d.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        this.f129379f.measure(View.MeasureSpec.makeMeasureSpec(this.f129386m, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f129386m, Integer.MIN_VALUE));
        this.f129382i.measure(i3, i4);
        if (size2 > size || this.f129387n) {
            this.f129383j.setVisibility(8);
            int measuredHeight = this.f129377d.getMeasuredHeight();
            if (this.f129387n) {
                measuredHeight = this.f129385l;
            }
            this.f129374a.measure(View.MeasureSpec.makeMeasureSpec((size - (this.f129385l * 2)) - this.f129379f.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f129375b.measure(View.MeasureSpec.makeMeasureSpec((size - (this.f129385l * 2)) - this.f129379f.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f129376c.measure(View.MeasureSpec.makeMeasureSpec(size - (this.f129385l * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            int iMax = ((size2 - measuredHeight) - Math.max(this.f129374a.getMeasuredHeight() + this.f129375b.getMeasuredHeight(), this.f129379f.getMeasuredHeight() - (this.f129385l * 2))) - this.f129376c.getMeasuredHeight();
            int i5 = size - this.f129385l;
            if (size2 > size) {
                double d3 = iMax / size2;
                double d4 = this.f129388o;
                if (d3 > d4) {
                    iMax = (int) (((double) size2) * d4);
                }
            }
            if (this.f129387n) {
                c18068v0 = this.f129380g;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax - (this.f129385l * 2), Integer.MIN_VALUE);
            } else {
                c18068v0 = this.f129380g;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax - (this.f129385l * 2), 1073741824);
            }
            c18068v0.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        } else {
            this.f129383j.setVisibility(0);
            this.f129383j.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            int measuredWidth = this.f129383j.getMeasuredWidth();
            int i6 = (size / 2) - (this.f129385l * 2);
            if (measuredWidth > i6) {
                this.f129383j.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            }
            this.f129374a.measure(View.MeasureSpec.makeMeasureSpec((((size - this.f129379f.getMeasuredWidth()) - measuredWidth) - this.f129384k) - this.f129385l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f129375b.measure(View.MeasureSpec.makeMeasureSpec((((size - this.f129379f.getMeasuredWidth()) - measuredWidth) - this.f129384k) - this.f129385l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f129380g.measure(View.MeasureSpec.makeMeasureSpec(size - this.f129385l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec((((size2 - Math.max(this.f129379f.getMeasuredHeight(), Math.max(this.f129383j.getMeasuredHeight(), this.f129374a.getMeasuredHeight() + this.f129375b.getMeasuredHeight()))) - (this.f129385l * 2)) - this.f129380g.getPaddingBottom()) - this.f129380g.getPaddingTop(), Integer.MIN_VALUE));
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f129381h.containsKey(view)) {
            return false;
        }
        if (!((Boolean) this.f129381h.get(view)).booleanValue()) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            setBackgroundColor(-1);
            if (this.f129389p != null) {
                Button button = this.f129383j;
                this.f129389p.mo117894a((view == button && Boolean.TRUE.equals(this.f129381h.get(button))) ? 2 : 1);
            }
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setBanner(@NonNull C17720b4 c17720b4) {
        ImageData closeIcon = c17720b4.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapM116819a = AbstractC17803g0.m116819a(this.f129378e.m117183b(28));
            if (bitmapM116819a != null) {
                this.f129377d.m117307a(bitmapM116819a, false);
            }
        } else {
            this.f129377d.m117307a(closeIcon.getData(), true);
        }
        this.f129383j.setText(c17720b4.getCtaText());
        ImageData icon = c17720b4.getIcon();
        if (icon != null) {
            this.f129379f.setPlaceholderDimensions(icon.getWidth(), icon.getHeight());
            C17954o2.m117514b(icon, this.f129379f);
        }
        this.f129374a.setTextColor(-16777216);
        this.f129374a.setText(c17720b4.getTitle());
        String category = c17720b4.getCategory();
        String subCategory = c17720b4.getSubCategory();
        String str = "";
        if (!TextUtils.isEmpty(category)) {
            str = "" + category;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(subCategory)) {
            str = str + ", ";
        }
        if (!TextUtils.isEmpty(subCategory)) {
            str = str + subCategory;
        }
        if (TextUtils.isEmpty(str)) {
            this.f129375b.setVisibility(8);
        } else {
            this.f129375b.setText(str);
            this.f129375b.setVisibility(0);
        }
        this.f129376c.setText(c17720b4.getDescription());
        this.f129380g.m118051a(c17720b4.getInterstitialAdCards());
        C17732c adChoices = c17720b4.getAdChoices();
        if (adChoices != null) {
            m118127a(adChoices);
        } else {
            this.f129382i.setVisibility(8);
        }
    }

    public void setCarouselListener(@Nullable b bVar) {
        this.f129380g.setCarouselListener(bVar);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @SuppressLint({"ClickableViewAccessibility"})
    public void setClickArea(@NonNull C18100x0 c18100x0) {
        boolean z2 = true;
        if (c18100x0.f129443m) {
            setOnClickListener(new View.OnClickListener() { // from class: com.my.target.ye
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f129640b.m118128a(view);
                }
            });
            C17881ka.m117161a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
            setClickable(true);
            this.f129383j.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.ze
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f129679b.m118129b(view);
                }
            });
            return;
        }
        this.f129374a.setOnTouchListener(this);
        this.f129375b.setOnTouchListener(this);
        this.f129379f.setOnTouchListener(this);
        this.f129376c.setOnTouchListener(this);
        this.f129383j.setOnTouchListener(this);
        setOnTouchListener(this);
        this.f129381h.put(this.f129374a, Boolean.valueOf(c18100x0.f129431a));
        this.f129381h.put(this.f129375b, Boolean.valueOf(c18100x0.f129441k));
        this.f129381h.put(this.f129379f, Boolean.valueOf(c18100x0.f129433c));
        this.f129381h.put(this.f129376c, Boolean.valueOf(c18100x0.f129432b));
        HashMap map = this.f129381h;
        Button button = this.f129383j;
        if (!c18100x0.f129442l && !c18100x0.f129437g) {
            z2 = false;
        }
        map.put(button, Boolean.valueOf(z2));
        this.f129381h.put(this, Boolean.valueOf(c18100x0.f129442l));
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setInterstitialPromoViewListener(@Nullable InterfaceC18088w4.a aVar) {
        this.f129389p = aVar;
    }
}
