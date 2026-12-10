package com.p346my.target;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.views.MediaAdView;

/* JADX INFO: renamed from: com.my.target.k4 */
/* JADX INFO: loaded from: classes3.dex */
public class C17875k4 extends RelativeLayout {

    /* JADX INFO: renamed from: i */
    public static final int f128364i = C17881ka.m117173c();

    /* JADX INFO: renamed from: a */
    public final C17907m2 f128365a;

    /* JADX INFO: renamed from: b */
    public final RelativeLayout.LayoutParams f128366b;

    /* JADX INFO: renamed from: c */
    public final C17995q9 f128367c;

    /* JADX INFO: renamed from: d */
    public final C17888l0 f128368d;

    /* JADX INFO: renamed from: e */
    public final C17881ka f128369e;

    /* JADX INFO: renamed from: f */
    public final C17836i f128370f;

    /* JADX INFO: renamed from: g */
    public ImageData f128371g;

    /* JADX INFO: renamed from: h */
    public ImageData f128372h;

    public C17875k4(Context context) {
        super(context);
        setBackgroundColor(0);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f128369e = c17881kaM117180e;
        C17995q9 c17995q9 = new C17995q9(context);
        this.f128367c = c17995q9;
        int i3 = f128364i;
        c17995q9.setId(i3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        c17995q9.setLayoutParams(layoutParams);
        C17881ka.m117172b(c17995q9, "image_view");
        addView(c17995q9);
        C17907m2 c17907m2 = new C17907m2(context);
        this.f128365a = c17907m2;
        c17907m2.m117307a(AbstractC17803g0.m116819a((int) TypedValue.applyDimension(1, 28.0f, context.getResources().getDisplayMetrics())), false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.f128366b = layoutParams2;
        layoutParams2.addRule(7, i3);
        layoutParams2.addRule(6, i3);
        c17907m2.setLayoutParams(layoutParams2);
        C17888l0 c17888l0 = new C17888l0(context);
        this.f128368d = c17888l0;
        C17836i c17836i = new C17836i(context);
        this.f128370f = c17836i;
        c17836i.setVisibility(8);
        int iM117183b = c17881kaM117180e.m117183b(10);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = iM117183b;
        layoutParams3.gravity = 16;
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(iM117183b, iM117183b, iM117183b, iM117183b);
        layoutParams4.addRule(5, i3);
        layoutParams4.addRule(6, i3);
        linearLayout.setOrientation(0);
        linearLayout.addView(c17888l0);
        linearLayout.addView(c17836i, layoutParams3);
        C17881ka.m117172b(c17907m2, "close_button");
        addView(c17907m2);
        C17881ka.m117172b(c17888l0, "age_bordering");
        addView(linearLayout, layoutParams4);
    }

    /* JADX INFO: renamed from: a */
    public final void m117113a() {
        Point pointM117169b = C17881ka.m117169b(getContext());
        int i3 = pointM117169b.x;
        int i4 = pointM117169b.y;
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        ImageData imageData = ((float) i3) / ((float) i4) > 1.0f ? this.f128372h : this.f128371g;
        if (imageData == null && (imageData = this.f128372h) == null) {
            imageData = this.f128371g;
        }
        if (imageData == null) {
            return;
        }
        this.f128367c.setImageData(imageData);
    }

    /* JADX INFO: renamed from: a */
    public void m117114a(C17732c c17732c, View.OnClickListener onClickListener) {
        this.f128370f.setVisibility(0);
        this.f128370f.setImageBitmap(c17732c.m116544c().getBitmap());
        this.f128370f.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: a */
    public void m117115a(ImageData imageData, ImageData imageData2, ImageData imageData3) {
        this.f128372h = imageData;
        this.f128371g = imageData2;
        Bitmap bitmap = imageData3 != null ? imageData3.getBitmap() : null;
        if (bitmap != null) {
            this.f128365a.m117307a(bitmap, true);
            this.f128366b.leftMargin = -this.f128365a.getMeasuredWidth();
            RelativeLayout.LayoutParams layoutParams = this.f128366b;
            layoutParams.bottomMargin = layoutParams.leftMargin;
        }
        m117113a();
    }

    @NonNull
    public C17907m2 getCloseButton() {
        return this.f128365a;
    }

    @NonNull
    public ImageView getImageView() {
        return this.f128367c;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m117113a();
    }

    public void setAgeRestrictions(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            this.f128368d.setVisibility(8);
            return;
        }
        this.f128368d.m117202a(1, -7829368);
        this.f128368d.setPadding(this.f128369e.m117183b(2), 0, 0, 0);
        this.f128368d.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.f128368d.m117203a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f128369e.m117183b(3));
        this.f128368d.setBackgroundColor(1711276032);
        this.f128368d.setText(str);
    }
}
