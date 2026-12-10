package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16277b;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MBExtMBridgeTextView extends MBridgeTextView implements InterBase {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f122427a;

    /* JADX INFO: renamed from: b */
    private Map<String, Boolean> f122428b;

    /* JADX INFO: renamed from: c */
    private String f122429c;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtMBridgeTextView$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C162451 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122430a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122430a = iArr;
            try {
                iArr[EnumC16211c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122430a[EnumC16211c.text.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122430a[EnumC16211c.ellipsize.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122430a[EnumC16211c.singleLine.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122430a[EnumC16211c.lines.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122430a[EnumC16211c.drawableLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122430a[EnumC16211c.drawablePadding.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122430a[EnumC16211c.fadingEdge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122430a[EnumC16211c.scrollHorizontally.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122430a[EnumC16211c.textColor.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122430a[EnumC16211c.textSize.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122430a[EnumC16211c.visibility.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f122430a[EnumC16211c.background.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f122430a[EnumC16211c.textStyle.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f122430a[EnumC16211c.style.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f122430a[EnumC16211c.contentDescription.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f122430a[EnumC16211c.tag.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f122430a[EnumC16211c.gravity.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f122430a[EnumC16211c.padding.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f122430a[EnumC16211c.paddingTop.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f122430a[EnumC16211c.paddingBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f122430a[EnumC16211c.paddingLeft.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f122430a[EnumC16211c.paddingRight.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f122430a[EnumC16211c.paddingStart.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f122430a[EnumC16211c.paddingEnd.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f122430a[EnumC16211c.maxLength.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f122430a[EnumC16211c.layout_width.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f122430a[EnumC16211c.layout_height.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
        }
    }

    public MBExtMBridgeTextView(Context context) {
        super(context);
        this.f122429c = "";
    }

    public MBExtMBridgeTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context);
        this.f122429c = "";
        try {
            this.f122427a = C16278c.m111829a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122427a, this);
        } catch (Exception e3) {
            C16489af.m112967b("MBExtMBridgeTextView", e3.getMessage());
        }
    }

    public MBExtMBridgeTextView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122429c = "";
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162451.f122430a[enumC16211c.ordinal()];
                if (i4 == 27) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                    }
                } else if (i4 == 28) {
                    String attributeValue2 = attributeSet.getAttributeValue(i3);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.height = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                    }
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122427a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122427a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122427a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122427a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122427a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122427a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122427a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122427a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122427a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122427a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f122428b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122428b.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122429c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f122428b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122428b.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122429c);
        }
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        int iM111727b = 0;
        int iM111727b2 = 0;
        int iM111727b3 = 0;
        int iM111727b4 = 0;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                Log.d("setupview", enumC16211c.toString());
                String[] strArrSplit = null;
                switch (C162451.f122430a[enumC16211c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i3);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                        }
                        break;
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue2)) {
                            if (attributeValue2.startsWith("@string/")) {
                                setText(C16210b.m111720a().m111732e(attributeSet.getAttributeValue(i3)));
                            } else {
                                setText(attributeValue2);
                            }
                        }
                        break;
                    case 3:
                        String attributeValue3 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            if (attributeValue3.equals(TtmlNode.END)) {
                                setEllipsize(TextUtils.TruncateAt.END);
                            }
                            if (attributeValue3.equals("start")) {
                                setEllipsize(TextUtils.TruncateAt.START);
                            }
                            if (attributeValue3.equals("middle")) {
                                setEllipsize(TextUtils.TruncateAt.MIDDLE);
                            }
                            if (attributeValue3.equals("marquee")) {
                                setEllipsize(TextUtils.TruncateAt.MARQUEE);
                            }
                        }
                        break;
                    case 4:
                        setSingleLine(attributeSet.getAttributeBooleanValue(i3, false));
                        break;
                    case 5:
                        setLines(attributeSet.getAttributeIntValue(i3, 1));
                        break;
                    case 6:
                        String attributeValue4 = attributeSet.getAttributeValue(i3);
                        String strSubstring = attributeValue4.startsWith("@drawable/") ? attributeValue4.substring(10) : "";
                        if (!TextUtils.isEmpty(strSubstring)) {
                            Drawable drawable = getResources().getDrawable(C16526x.m113181a(C16315c.m112030m().m111984c(), strSubstring, "drawable"));
                            drawable.setBounds(0, 0, C16494ak.m113019a(getContext(), 14.0f), C16494ak.m113019a(getContext(), 14.0f));
                            setCompoundDrawables(drawable, null, null, null);
                        }
                        break;
                    case 7:
                        setCompoundDrawablePadding(C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3)));
                        break;
                    case 8:
                        setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i3, false));
                        break;
                    case 9:
                        setHorizontallyScrolling(attributeSet.getAttributeBooleanValue(i3, false));
                        break;
                    case 10:
                        setTextColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                        break;
                    case 11:
                        String attributeValue5 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue5)) {
                            setTextSize(C16210b.m111720a().m111727b(attributeValue5));
                        }
                        break;
                    case 12:
                        String attributeValue6 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue6)) {
                            if (attributeValue6.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue6.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                        break;
                    case 13:
                        String attributeValue7 = attributeSet.getAttributeValue(i3);
                        if (attributeValue7.startsWith("#")) {
                            try {
                                strArrSplit = attributeValue7.split("-");
                                break;
                            } catch (Exception unused) {
                            }
                            if (strArrSplit != null && strArrSplit.length <= 2) {
                                setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                            } else if (strArrSplit == null || strArrSplit.length != 3) {
                                setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                            } else {
                                try {
                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArrSplit[2]), new int[]{Color.parseColor(strArrSplit[0]), Color.parseColor(strArrSplit[1])});
                                    gradientDrawable.setGradientType(0);
                                    setBackground(gradientDrawable);
                                } catch (Exception unused2) {
                                    setBackgroundColor(C16210b.m111720a().m111722a(attributeSet.getAttributeValue(i3)));
                                }
                            }
                        } else {
                            if (attributeValue7.startsWith("@drawable/")) {
                                attributeValue7 = attributeValue7.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue7, "drawable", getContext().getPackageName()));
                        }
                        break;
                    case 14:
                        if (TtmlNode.BOLD.equalsIgnoreCase(attributeSet.getAttributeValue(i3))) {
                            setTypeface(Typeface.defaultFromStyle(1));
                        }
                        break;
                    case 15:
                        String attributeValue8 = attributeSet.getAttributeValue(i3);
                        String strSubstring2 = attributeValue8.substring(attributeValue8.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) + 1);
                        setTextAppearance(getContext(), C16210b.m111720a().m111731d("R.style." + strSubstring2));
                        break;
                    case 16:
                        String attributeValue9 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue9)) {
                            CharSequence charSequence = (String) C16277b.f122581a.get(attributeValue9.substring(8));
                            if (!TextUtils.isEmpty(charSequence)) {
                                setContentDescription(charSequence);
                            }
                        }
                        break;
                    case 17:
                        String attributeValue10 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue10)) {
                            String str = C16277b.f122581a.get(attributeValue10.substring(8));
                            if (!TextUtils.isEmpty(str)) {
                                setTag(str);
                            }
                        }
                        break;
                    case 18:
                        setGravity(C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3)));
                        break;
                    case 19:
                        int iM111727b5 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b5, iM111727b5, iM111727b5, iM111727b5);
                        break;
                    case 20:
                        iM111727b4 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b, iM111727b4, iM111727b2, iM111727b3);
                        break;
                    case 21:
                        iM111727b3 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b, iM111727b4, iM111727b2, iM111727b3);
                        break;
                    case 22:
                        iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b, iM111727b4, iM111727b2, iM111727b3);
                        break;
                    case 23:
                        iM111727b2 = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b, iM111727b4, iM111727b2, iM111727b3);
                        break;
                    case 24:
                        setPadding(C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3)), iM111727b4, iM111727b2, iM111727b3);
                        break;
                    case 25:
                        setPadding(iM111727b, iM111727b4, C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3)), iM111727b3);
                        break;
                    case 26:
                        setFilters(new InputFilter[]{new InputFilter.LengthFilter(C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3)))});
                        break;
                }
            }
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122428b = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122429c = campaignEx.getCampaignUnitId();
        }
    }
}
