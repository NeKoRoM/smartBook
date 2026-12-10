package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MBExtMBridgeSegmentsProgressBar extends MBridgeSegmentsProgressBar implements InterBase {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f122423a;

    /* JADX INFO: renamed from: b */
    private Map<String, Boolean> f122424b;

    /* JADX INFO: renamed from: c */
    private String f122425c;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtMBridgeSegmentsProgressBar$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C162441 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122426a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122426a = iArr;
            try {
                iArr[EnumC16211c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122426a[EnumC16211c.background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122426a[EnumC16211c.orientation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122426a[EnumC16211c.visibility.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122426a[EnumC16211c.padding.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122426a[EnumC16211c.layout_width.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122426a[EnumC16211c.layout_height.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122426a[EnumC16211c.layout_centerHorizontal.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122426a[EnumC16211c.layout_centerVertical.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122426a[EnumC16211c.layout_weight.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122426a[EnumC16211c.gravity.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122426a[EnumC16211c.layout_margin.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f122426a[EnumC16211c.layout_marginLeft.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f122426a[EnumC16211c.layout_marginRight.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f122426a[EnumC16211c.layout_marginTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f122426a[EnumC16211c.layout_marginBottom.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f122426a[EnumC16211c.layout_gravity.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public MBExtMBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f122425c = "";
    }

    public MBExtMBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122425c = "";
        try {
            this.f122423a = C16278c.m111829a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122423a, this);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public MBExtMBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122425c = "";
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                switch (C162441.f122426a[enumC16211c.ordinal()]) {
                    case 6:
                        String attributeValue = attributeSet.getAttributeValue(i3);
                        if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                            layoutParamsGenerateDefaultLayoutParams.width = -1;
                        } else if (attributeValue.startsWith("wrap")) {
                            layoutParamsGenerateDefaultLayoutParams.width = -2;
                        } else {
                            layoutParamsGenerateDefaultLayoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                        }
                        break;
                    case 7:
                        String attributeValue2 = attributeSet.getAttributeValue(i3);
                        if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                            layoutParamsGenerateDefaultLayoutParams.height = -1;
                        } else if (attributeValue2.startsWith("wrap")) {
                            layoutParamsGenerateDefaultLayoutParams.height = -2;
                        } else {
                            layoutParamsGenerateDefaultLayoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                        }
                        break;
                    case 8:
                        layoutParamsGenerateDefaultLayoutParams.gravity = 1;
                        break;
                    case 9:
                        layoutParamsGenerateDefaultLayoutParams.gravity = 16;
                        break;
                    case 10:
                        layoutParamsGenerateDefaultLayoutParams.weight = attributeSet.getAttributeFloatValue(i3, 0.0f);
                        break;
                    case 11:
                        setGravity(C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3)));
                        break;
                    case 12:
                        int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        layoutParamsGenerateDefaultLayoutParams.bottomMargin = iM111727b;
                        layoutParamsGenerateDefaultLayoutParams.leftMargin = iM111727b;
                        layoutParamsGenerateDefaultLayoutParams.rightMargin = iM111727b;
                        layoutParamsGenerateDefaultLayoutParams.topMargin = iM111727b;
                        break;
                    case 13:
                        layoutParamsGenerateDefaultLayoutParams.leftMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 14:
                        layoutParamsGenerateDefaultLayoutParams.rightMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 15:
                        layoutParamsGenerateDefaultLayoutParams.topMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 16:
                        layoutParamsGenerateDefaultLayoutParams.bottomMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 17:
                        layoutParamsGenerateDefaultLayoutParams.gravity = C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3));
                        break;
                }
            }
        }
        return layoutParamsGenerateDefaultLayoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122423a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122423a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122423a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122423a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122423a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122423a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122423a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122423a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122423a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122423a.get("mbridgeStrategy");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f122424b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122424b.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122425c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f122424b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122424b.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122425c);
        }
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArrSplit;
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162441.f122426a[enumC16211c.ordinal()];
                if (i4 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (attributeValue.startsWith("@+id/")) {
                        setId(attributeValue.substring(5).hashCode());
                    }
                } else if (i4 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i3);
                    if (attributeValue2.startsWith("#")) {
                        try {
                            strArrSplit = attributeValue2.split("-");
                        } catch (Exception unused) {
                            strArrSplit = null;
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
                        if (attributeValue2.startsWith("@drawable/")) {
                            attributeValue2 = attributeValue2.substring(10);
                        }
                        setBackgroundDrawable(new BitmapDrawable(BitmapFactory.decodeFile(getContext().getFilesDir().toString() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + attributeValue2 + ".png")));
                    }
                } else if (i4 != 3) {
                    if (i4 == 4) {
                        String attributeValue3 = attributeSet.getAttributeValue(i3);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            if (attributeValue3.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue3.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                    } else if (i4 == 5) {
                        int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        setPadding(iM111727b, iM111727b, iM111727b, iM111727b);
                    }
                } else if ("horizontal".equalsIgnoreCase(attributeSet.getAttributeValue(i3))) {
                    setOrientation(0);
                } else {
                    setOrientation(1);
                }
            }
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
    }
}
