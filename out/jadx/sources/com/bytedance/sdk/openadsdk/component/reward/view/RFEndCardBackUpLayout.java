package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class RFEndCardBackUpLayout extends C6824tN {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.YFl.YFl adContext;
    private PAGLogoView adLogo;
    private C6839lG ivIcon;
    private boolean mInit;
    private rkt rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH tvDesc;
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH tvDownload;
    private TextView tvTitle;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class YFl extends Drawable {

        /* JADX INFO: renamed from: Sg */
        private final Drawable f65951Sg;
        Path YFl = new Path();

        /* JADX INFO: renamed from: tN */
        private final int f65952tN;

        public YFl(Context context) {
            this.f65951Sg = C6133qO.m57505tN(context, "tt_ad_bg_header_gradient");
            this.f65952tN = C6957GS.m60090tN(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.YFl);
            canvas.drawColor(-1);
            this.f65951Sg.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i3) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i3, int i4, int i5, int i6) {
            super.setBounds(i3, i4, i5, i6);
            float f3 = i5;
            this.f65951Sg.setBounds(i3, i4, i5, (int) (((1.0f * f3) / this.f65951Sg.getIntrinsicWidth()) * this.f65951Sg.getIntrinsicHeight()));
            this.YFl.reset();
            Path path = this.YFl;
            RectF rectF = new RectF(0.0f, 0.0f, f3, i6);
            int i7 = this.f65952tN;
            path.addRoundRect(rectF, i7, i7, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(C6956GA.qjy);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh, Wwa wwa) {
        if (qsh == null) {
            return;
        }
        String strMo59302dd = wwa.mo59302dd();
        if (TextUtils.isEmpty(strMo59302dd)) {
            return;
        }
        qsh.setText(strMo59302dd);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.p176wN.AlY alY, Wwa wwa) {
        if (alY == null || wwa.dGX() == null || TextUtils.isEmpty(wwa.dGX().YFl())) {
            return;
        }
        C6859tN.YFl().YFl(wwa.dGX(), alY, wwa);
    }

    private void bindTitleData(TextView textView, Wwa wwa, String str) {
        if (textView != null) {
            if (wwa.mo59314in() == null || TextUtils.isEmpty(wwa.mo59314in().m59502Sg())) {
                textView.setText(str);
            } else {
                textView.setText(wwa.mo59314in().m59502Sg());
            }
        }
    }

    private void initData(Wwa wwa, com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh) {
        setDownloadButtonData(qsh, wwa, -1);
        bindIconData(this.ivIcon, wwa);
        C6839lG c6839lG = this.ivIcon;
        if (c6839lG != null) {
            c6839lG.setOnClickListener(this.adContext.dXO.m58468wN());
        }
        rkt rktVar = this.rbScore;
        if (rktVar != null) {
            C6957GS.YFl((TextView) null, rktVar, wwa);
            if (wwa.mo59314in() != null) {
                this.rbScore.setVisibility(0);
            }
            this.rbScore.setOnClickListener(this.adContext.dXO.m58468wN());
        }
        if (this.tvTitle != null) {
            if (wwa.mo59314in() != null && !TextUtils.isEmpty(wwa.mo59314in().m59502Sg())) {
                this.tvTitle.setText(wwa.mo59314in().m59502Sg());
            } else if (TextUtils.isEmpty(wwa.mo59371zG())) {
                this.tvTitle.setVisibility(8);
            } else {
                this.tvTitle.setText(wwa.mo59371zG());
            }
            this.tvTitle.setOnClickListener(this.adContext.dXO.m58468wN());
        }
        if (this.tvDesc != null) {
            String strHjb = wwa.Hjb();
            if (TextUtils.isEmpty(strHjb)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(strHjb);
            }
            this.tvDesc.setOnClickListener(this.adContext.dXO.m58468wN());
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.YFl(RFEndCardBackUpLayout.this.adContext.f65810UI, RFEndCardBackUpLayout.this.adContext.f65809Sg, RFEndCardBackUpLayout.this.adContext.f65835wN);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(C6957GS.m60090tN(context, 16.0f), 0, C6957GS.m60090tN(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(c6826wN, layoutParams);
        if (this.adContext.Cqy == 2) {
            C6826wN c6826wN2 = new C6826wN(context);
            c6826wN2.setOrientation(0);
            c6826wN.addView(c6826wN2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(c6826wN2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(c6826wN);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(c6826wN);
        }
        View pAGLogoView = new PAGLogoView(this.adContext.f65810UI);
        pAGLogoView.setId(520093757);
        c6826wN.addView(pAGLogoView);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.YFl(RFEndCardBackUpLayout.this.adContext.f65810UI, RFEndCardBackUpLayout.this.adContext.f65809Sg, RFEndCardBackUpLayout.this.adContext.f65835wN);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(C6826wN c6826wN) {
        Wwa wwa = this.adContext.f65809Sg;
        if (wwa instanceof C6719qO) {
            List<Wwa> listM59407tN = ((C6719qO) wwa).m59471rQ().m59407tN();
            for (int i3 = 0; i3 < listM59407tN.size() && i3 < 3; i3++) {
                initSingleCardInThreeCardStyle(c6826wN, listM59407tN.get(i3), i3);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(C6826wN c6826wN) {
        Wwa wwa = this.adContext.f65809Sg;
        if (wwa instanceof C6719qO) {
            List<Wwa> listM59407tN = ((C6719qO) wwa).m59471rQ().m59407tN();
            for (int i3 = 0; i3 < listM59407tN.size() && i3 < 2; i3++) {
                initSingleCardInTwoCardStyle(c6826wN, listM59407tN.get(i3), i3);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(C6826wN c6826wN, int i3) {
        Wwa wwa = this.adContext.f65809Sg;
        if (wwa instanceof C6719qO) {
            List<Wwa> listM59407tN = ((C6719qO) wwa).m59471rQ().m59407tN();
            for (int i4 = 0; i4 < listM59407tN.size() && i4 < i3 && i4 < 3; i4++) {
                initSingleCardInTwoCardStyleLandscape(c6826wN, listM59407tN.get(i4), i4, i3);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(C6826wN c6826wN, Wwa wwa, int i3) {
        Context context = getContext();
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setOrientation(1);
        c6826wN2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i3 > 0 ? C6957GS.m60090tN(context, 12.0f) : 0, 0, 0);
        c6826wN2.setBackground(new YFl(context));
        c6826wN.addView(c6826wN2, layoutParams);
        C6826wN c6826wN3 = new C6826wN(context);
        c6826wN3.setOrientation(0);
        c6826wN3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = C6957GS.m60090tN(context, 20.0f);
        layoutParams2.leftMargin = C6957GS.m60090tN(context, 17.0f);
        layoutParams2.rightMargin = C6957GS.m60090tN(context, 30.0f);
        c6826wN2.addView(c6826wN3, layoutParams2);
        C6839lG c6839lG = new C6839lG(context);
        c6826wN3.addView(c6839lG, new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 70.0f), C6957GS.m60090tN(context, 63.0f)));
        bindIconData(c6839lG, wwa);
        C6826wN c6826wN4 = new C6826wN(context);
        c6826wN4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = C6957GS.m60090tN(context, 7.0f);
        c6826wN3.addView(c6826wN4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        qsh.setTextSize(18.0f);
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setGravity(8388611);
        qsh.setTypeface(null, 1);
        c6826wN4.addView(qsh, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(qsh, wwa, wwa.mo59371zG());
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh2.setSingleLine(true);
        qsh2.setEllipsize(truncateAt);
        qsh2.setTextSize(16.0f);
        qsh2.setTextColor(Color.parseColor("#80161823"));
        c6826wN4.addView(qsh2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(qsh2, wwa);
        C6826wN c6826wN5 = new C6826wN(context);
        c6826wN5.setOrientation(0);
        c6826wN5.setGravity(16);
        c6826wN4.addView(c6826wN5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh3.setTextSize(16.0f);
        qsh3.setTextColor(Color.parseColor("#80161823"));
        c6826wN5.addView(qsh3, new ViewGroup.LayoutParams(-2, -2));
        rkt rktVar = new rkt(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN5.addView(rktVar, layoutParams4);
        C6957GS.YFl(qsh3, rktVar, wwa, 18);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh4.setGravity(17);
        qsh4.setId(520093707);
        qsh4.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        qsh4.setTextColor(-1);
        qsh4.setTextSize(2, 16.0f);
        qsh4.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(context, 36.0f));
        layoutParams5.setMargins(C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 22.0f), C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 20.0f));
        c6826wN2.addView(qsh4, layoutParams5);
        setDownloadButtonData(qsh4, wwa, i3);
    }

    private void initSingleCardInTwoCardStyle(C6826wN c6826wN, Wwa wwa, int i3) {
        Context context = getContext();
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setOrientation(1);
        c6826wN2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i3 > 0 ? C6957GS.m60090tN(context, 12.0f) : 0, 0, 0);
        c6826wN2.setBackground(new YFl(context));
        c6826wN.addView(c6826wN2, layoutParams);
        C6839lG c6839lG = new C6839lG(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 70.0f), C6957GS.m60090tN(context, 63.0f));
        layoutParams2.setMargins(0, C6957GS.m60090tN(context, 24.0f), 0, C6957GS.m60090tN(context, 12.0f));
        c6826wN2.addView(c6839lG, layoutParams2);
        bindIconData(c6839lG, wwa);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        qsh.setTextSize(18.0f);
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setGravity(17);
        qsh.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(C6957GS.m60090tN(context, 56.0f), 0, C6957GS.m60090tN(context, 56.0f), 0);
        c6826wN2.addView(qsh, layoutParams3);
        bindTitleData(qsh, wwa, wwa.mo59371zG());
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh2.setSingleLine(true);
        qsh2.setEllipsize(truncateAt);
        qsh2.setTextSize(16.0f);
        qsh2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(C6957GS.m60090tN(context, 56.0f), C6957GS.m60090tN(context, 4.0f), C6957GS.m60090tN(context, 56.0f), 0);
        c6826wN2.addView(qsh2, layoutParams4);
        bindDescData(qsh2, wwa);
        C6826wN c6826wN3 = new C6826wN(context);
        c6826wN3.setOrientation(0);
        c6826wN3.setGravity(16);
        c6826wN2.addView(c6826wN3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh3.setTextSize(16.0f);
        qsh3.setTextColor(Color.parseColor("#80161823"));
        c6826wN3.addView(qsh3, new ViewGroup.LayoutParams(-2, -2));
        rkt rktVar = new rkt(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN3.addView(rktVar, layoutParams5);
        C6957GS.YFl(qsh3, rktVar, wwa, 18);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh4.setGravity(17);
        qsh4.setId(520093707);
        qsh4.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        qsh4.setTextColor(-1);
        qsh4.setTextSize(2, 16.0f);
        qsh4.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(context, 36.0f));
        layoutParams6.setMargins(C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 36.0f), C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 20.0f));
        c6826wN2.addView(qsh4, layoutParams6);
        setDownloadButtonData(qsh4, wwa, i3);
    }

    private void initSingleCardInTwoCardStyleLandscape(C6826wN c6826wN, Wwa wwa, int i3, int i4) {
        Context context = getContext();
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setOrientation(1);
        c6826wN2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i3 > 0) {
            layoutParams.setMargins(C6957GS.m60090tN(context, 12.0f), 0, 0, 0);
        }
        c6826wN2.setBackground(new YFl(context));
        c6826wN.addView(c6826wN2, layoutParams);
        C6826wN c6826wN3 = new C6826wN(context);
        c6826wN3.setOrientation(0);
        c6826wN3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = C6957GS.m60090tN(context, 20.0f);
        layoutParams2.leftMargin = C6957GS.m60090tN(context, 17.0f);
        layoutParams2.rightMargin = C6957GS.m60090tN(context, 30.0f);
        c6826wN2.addView(c6826wN3, layoutParams2);
        C6839lG c6839lG = new C6839lG(context);
        c6826wN3.addView(c6839lG, new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 44.0f), C6957GS.m60090tN(context, 44.0f)));
        bindIconData(c6839lG, wwa);
        C6826wN c6826wN4 = new C6826wN(context);
        c6826wN4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = C6957GS.m60090tN(context, 7.0f);
        c6826wN3.addView(c6826wN4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        qsh.setTextSize(18.0f);
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setGravity(8388611);
        qsh.setTypeface(null, 1);
        c6826wN4.addView(qsh, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(qsh, wwa, wwa.mo59371zG());
        C6826wN c6826wN5 = new C6826wN(context);
        c6826wN5.setOrientation(0);
        c6826wN5.setGravity(16);
        c6826wN4.addView(c6826wN5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh2.setTextSize(16.0f);
        qsh2.setTextColor(Color.parseColor("#80161823"));
        c6826wN5.addView(qsh2, new ViewGroup.LayoutParams(-2, -2));
        rkt rktVar = new rkt(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN5.addView(rktVar, layoutParams4);
        C6957GS.YFl(qsh2, rktVar, wwa, 18);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        if (i4 == 2) {
            qsh3.setSingleLine(true);
        } else {
            qsh3.setLines(2);
        }
        qsh3.setEllipsize(truncateAt);
        qsh3.setTextSize(16.0f);
        qsh3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i5 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i5;
        layoutParams5.leftMargin = i5;
        layoutParams5.topMargin = C6957GS.m60090tN(context, 12.0f);
        c6826wN2.addView(qsh3, layoutParams5);
        bindDescData(qsh3, wwa);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh4.setGravity(17);
        qsh4.setId(520093707);
        qsh4.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        qsh4.setTextColor(-1);
        qsh4.setTextSize(2, 16.0f);
        qsh4.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(context, 36.0f));
        layoutParams6.setMargins(C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 22.0f), C6957GS.m60090tN(context, 20.0f), C6957GS.m60090tN(context, 20.0f));
        c6826wN2.addView(qsh4, layoutParams6);
        setDownloadButtonData(qsh4, wwa, i3);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initViews() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.f65809Sg.blt() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        Wwa wwa = this.adContext.f65809Sg;
        if (wwa.mo59368yn()) {
            initViewsForVast();
        } else {
            initViewsDefault();
            initData(wwa, this.tvDownload);
        }
    }

    private void initViewsDefault() {
        Context context = getContext();
        boolean z2 = this.adContext.f65809Sg.SVa() == 1;
        setBackgroundColor(-16777216);
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setGravity(1);
        c6826wN.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z2 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iM60090tN = C6957GS.m60090tN(context, 24.0f);
        layoutParams.rightMargin = iM60090tN;
        layoutParams.leftMargin = iM60090tN;
        addView(c6826wN, layoutParams);
        C6839lG c6839lG = new C6839lG(context);
        this.ivIcon = c6839lG;
        c6839lG.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 80.0f), C6957GS.m60090tN(context, 80.0f));
        layoutParams2.bottomMargin = C6957GS.m60090tN(context, 12.0f);
        c6826wN.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.tvTitle = qsh;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(C6957GS.m60090tN(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        c6826wN.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.tvDesc = qsh2;
        qsh2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN.addView(this.tvDesc, layoutParams3);
        this.rbScore = new rkt(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(context, 16.0f));
        layoutParams4.topMargin = C6957GS.m60090tN(context, 12.0f);
        this.rbScore.setVisibility(8);
        c6826wN.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.tvDownload = qsh3;
        qsh3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f));
        layoutParams5.topMargin = C6957GS.m60090tN(context, 54.0f);
        c6826wN.addView(this.tvDownload, layoutParams5);
        this.adLogo = new PAGLogoView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = C6957GS.m60090tN(context, 18.0f);
        if (z2) {
            layoutParams6.bottomMargin = C6957GS.m60090tN(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = C6957GS.m60090tN(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        alY.setId(C6956GA.qsH);
        alY.setVisibility(8);
        addView(alY, new FrameLayout.LayoutParams(-1, -1));
        View alY2 = new com.bytedance.sdk.component.NjR.AlY(context, true);
        alY2.setVisibility(8);
        alY2.setId(C6956GA.NjR);
        addView(alY2, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh, Wwa wwa, int i3) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.adContext;
        AbstractC6642wN abstractC6642wNYFl = yFl.dXO.YFl(yFl, wwa);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.adContext;
        abstractC6642wNYFl.YFl(com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(yFl2.f65810UI, wwa, yFl2.f65835wN));
        if (i3 != -1) {
            HashMap map = new HashMap();
            map.put("ad_show_order", Integer.valueOf(i3 + 1));
            abstractC6642wNYFl.YFl(map);
        }
        qsh.setOnClickListener(abstractC6642wNYFl);
        qsh.setOnTouchListener(abstractC6642wNYFl);
        CharSequence charSequenceMo59325lL = wwa.mo59325lL();
        if (TextUtils.isEmpty(charSequenceMo59325lL)) {
            return;
        }
        qsh.setText(charSequenceMo59325lL);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.adContext = yFl;
        if (yFl.f65809Sg.mo59368yn()) {
            initViews();
        }
    }

    public void setShownAdCount(int i3) {
        this.shownAdCount = i3;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 == 0) {
            initViews();
        }
    }
}
