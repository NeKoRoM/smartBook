package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.api.Service;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16526x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class MBExtMBridgeBaitClickView extends MBridgeBaitClickView implements InterBase {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f122413a;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtMBridgeBaitClickView$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C162421 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122414a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122414a = iArr;
            try {
                iArr[EnumC16211c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122414a[EnumC16211c.background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122414a[EnumC16211c.padding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122414a[EnumC16211c.gravity.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122414a[EnumC16211c.visibility.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122414a[EnumC16211c.layout_width.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122414a[EnumC16211c.layout_height.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122414a[EnumC16211c.layout_centerHorizontal.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122414a[EnumC16211c.layout_alignParentBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122414a[EnumC16211c.layout_alignParentTop.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122414a[EnumC16211c.layout_centerVertical.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122414a[EnumC16211c.layout_below.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f122414a[EnumC16211c.layout_above.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f122414a[EnumC16211c.layout_toLeftOf.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f122414a[EnumC16211c.layout_toRightOf.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f122414a[EnumC16211c.layout_toEndOf.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f122414a[EnumC16211c.layout_margin.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f122414a[EnumC16211c.layout_marginLeft.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f122414a[EnumC16211c.layout_marginRight.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f122414a[EnumC16211c.layout_marginTop.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f122414a[EnumC16211c.layout_marginBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f122414a[EnumC16211c.layout_alignParentRight.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f122414a[EnumC16211c.layout_alignParentLeft.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f122414a[EnumC16211c.layout_alignTop.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f122414a[EnumC16211c.layout_alignLeft.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f122414a[EnumC16211c.layout_alignRight.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f122414a[EnumC16211c.layout_alignBottom.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f122414a[EnumC16211c.layout_centerInParent.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f122414a[EnumC16211c.layout_alignParentEnd.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    public MBExtMBridgeBaitClickView(@NonNull Context context) {
        super(context);
    }

    public MBExtMBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context);
        try {
            this.f122413a = C16278c.m111829a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122413a, this);
        } catch (Exception e3) {
            C16489af.m112967b("MBExtMBridgeBaitClickView", e3.getMessage());
        }
    }

    public MBExtMBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                switch (C162421.f122414a[enumC16211c.ordinal()]) {
                    case 6:
                        String attributeValue = attributeSet.getAttributeValue(i3);
                        if (attributeValue.startsWith("fill") || attributeValue.startsWith("match")) {
                            layoutParams.width = -1;
                        } else if (attributeValue.startsWith("w")) {
                            layoutParams.width = -2;
                        } else {
                            layoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                        }
                        break;
                    case 7:
                        String attributeValue2 = attributeSet.getAttributeValue(i3);
                        if (attributeValue2.startsWith("fill") || attributeValue2.startsWith("match")) {
                            layoutParams.height = -1;
                        } else if (attributeValue2.startsWith("wrap")) {
                            layoutParams.height = -2;
                        } else {
                            layoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                        }
                        break;
                    case 8:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(14, -1);
                        }
                        break;
                    case 9:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(12, -1);
                        }
                        break;
                    case 10:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(10, -1);
                        }
                        break;
                    case 11:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(15, -1);
                        }
                        break;
                    case 12:
                        String attributeValue3 = attributeSet.getAttributeValue(i3);
                        if (attributeValue3.startsWith("@+id")) {
                            layoutParams.addRule(3, attributeValue3.substring(5).hashCode());
                        }
                        break;
                    case 13:
                        String attributeValue4 = attributeSet.getAttributeValue(i3);
                        if (attributeValue4.startsWith("@+id")) {
                            layoutParams.addRule(2, attributeValue4.substring(5).hashCode());
                        }
                        break;
                    case 14:
                        String attributeValue5 = attributeSet.getAttributeValue(i3);
                        if (attributeValue5.startsWith("@+id")) {
                            layoutParams.addRule(0, attributeValue5.substring(5).hashCode());
                        }
                        break;
                    case 15:
                        String attributeValue6 = attributeSet.getAttributeValue(i3);
                        if (attributeValue6.startsWith("@+id")) {
                            layoutParams.addRule(1, attributeValue6.substring(5).hashCode());
                        }
                        break;
                    case 16:
                        String attributeValue7 = attributeSet.getAttributeValue(i3);
                        if (attributeValue7.startsWith("@+id")) {
                            layoutParams.addRule(17, attributeValue7.substring(5).hashCode());
                        }
                        break;
                    case 17:
                        int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        layoutParams.setMargins(iM111727b, iM111727b, iM111727b, iM111727b);
                        break;
                    case 18:
                        layoutParams.leftMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 19:
                        layoutParams.rightMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 20:
                        layoutParams.topMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 21:
                        layoutParams.bottomMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 22:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(11, -1);
                        }
                        break;
                    case 23:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(9, -1);
                        }
                        break;
                    case 24:
                        String attributeValue8 = attributeSet.getAttributeValue(i3);
                        if (attributeValue8.startsWith("@+id")) {
                            layoutParams.addRule(6, attributeValue8.substring(5).hashCode());
                        }
                        break;
                    case 25:
                        String attributeValue9 = attributeSet.getAttributeValue(i3);
                        if (attributeValue9.startsWith("@+id")) {
                            layoutParams.addRule(5, attributeValue9.substring(5).hashCode());
                        }
                        break;
                    case 26:
                        String attributeValue10 = attributeSet.getAttributeValue(i3);
                        if (attributeValue10.startsWith("@+id")) {
                            layoutParams.addRule(7, attributeValue10.substring(5).hashCode());
                        }
                        break;
                    case 27:
                        String attributeValue11 = attributeSet.getAttributeValue(i3);
                        if (attributeValue11.startsWith("@+id")) {
                            layoutParams.addRule(8, attributeValue11.substring(5).hashCode());
                        }
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(13, -1);
                        }
                        break;
                    case 29:
                        if (attributeSet.getAttributeBooleanValue(i3, false)) {
                            layoutParams.addRule(21, -1);
                        }
                        break;
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122413a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122413a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122413a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122413a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122413a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122413a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122413a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122413a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122413a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122413a.get("mbridgeStrategy");
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArrSplit;
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162421.f122414a[enumC16211c.ordinal()];
                if (i4 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (attributeValue.startsWith("@+id/")) {
                        setId(attributeValue.substring(5).hashCode());
                    }
                } else if (i4 == 2) {
                    Log.i("litongtest", "设置背景颜色");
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
                        setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), attributeValue2, "drawable"));
                    }
                } else if (i4 == 3) {
                    int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                    setPadding(iM111727b, iM111727b, iM111727b, iM111727b);
                } else if (i4 == 4) {
                    setGravity(C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3)));
                } else if (i4 == 5) {
                    String attributeValue3 = attributeSet.getAttributeValue(i3);
                    if (!TextUtils.isEmpty(attributeValue3)) {
                        if (attributeValue3.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue3.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                }
            }
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
    }
}
