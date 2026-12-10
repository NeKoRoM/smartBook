package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16752e;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C16759f implements InterfaceC16752e {

    /* JADX INFO: renamed from: a */
    private final EnumC16730f f124802a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.f$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124803a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124803a = iArr;
            try {
                iArr[EnumC16730f.TEMP_PLAYER_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124803a[EnumC16730f.TEMP_PLAY_START_COUNT_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124803a[EnumC16730f.TEMP_PLAY_PROGRESS_COUNT_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C16759f(EnumC16730f enumC16730f) {
        this.f124802a = enumC16730f;
    }

    /* JADX INFO: renamed from: a */
    private Object m114102a(Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            try {
                if (!map.isEmpty() && map.containsKey("videoCompleteTime") && (map.get("videoCompleteTime") instanceof Integer)) {
                    int iIntValue = ((Integer) map.get("videoCompleteTime")).intValue();
                    int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 25.0f);
                    int iM113019a2 = C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f);
                    int iM113181a = C16526x.m113181a(C16315c.m112030m().m111984c(), iIntValue > 0 ? "mbridge_reward_video_time_count_num_bg" : "mbridge_reward_shape_progress", "drawable");
                    map2.put("width", -2);
                    map2.put("height", Integer.valueOf(iM113019a));
                    map2.put("padding", Integer.valueOf(iM113019a2));
                    map2.put(C23480G2.f163257g, Integer.valueOf(iM113181a));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x0128  */
    /* JADX WARN: Code duplicated, block: B:80:0x012e  */
    /* JADX WARN: Code duplicated, block: B:85:0x015c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private Object m114103b(Map map) {
        float fFloatValue;
        float fFloatValue2;
        int iIntValue;
        double dM113085m;
        double dM113085m2;
        boolean zIsDynamicView;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CampaignEx campaignEx = map.containsKey("campaign") ? (CampaignEx) map.get("campaign") : null;
        if (map.containsKey("fullScreenWidth")) {
            Object obj = map.get("fullScreenWidth");
            if (obj instanceof Float) {
                fFloatValue = ((Float) obj).floatValue();
            } else {
                fFloatValue = 0.0f;
            }
        } else {
            fFloatValue = 0.0f;
        }
        if (map.containsKey("fullScreenHeight")) {
            Object obj2 = map.get("fullScreenHeight");
            if (obj2 instanceof Float) {
                fFloatValue2 = ((Float) obj2).floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
        } else {
            fFloatValue2 = 0.0f;
        }
        if (map.containsKey("orientation")) {
            Object obj3 = map.get("orientation");
            if (obj3 instanceof Integer) {
                iIntValue = ((Integer) obj3).intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = 1;
        }
        int i9 = 0;
        int iM112256f = 904;
        if (campaignEx != null) {
            String[] strArrSplit = campaignEx.getVideoResolution().split("x");
            if (strArrSplit.length == 2) {
                dM113085m = C16494ak.m113085m(strArrSplit[0]) > 0.0d ? C16494ak.m113085m(strArrSplit[0]) : 0.0d;
                dM113085m2 = C16494ak.m113085m(strArrSplit[1]) > 0.0d ? C16494ak.m113085m(strArrSplit[1]) : 0.0d;
            } else {
                dM113085m = 0.0d;
                dM113085m2 = 0.0d;
            }
            zIsDynamicView = campaignEx.isDynamicView();
            if (campaignEx.getRewardTemplateMode() != null) {
                iM112256f = campaignEx.getRewardTemplateMode().m112256f();
            }
        } else {
            dM113085m = 0.0d;
            dM113085m2 = 0.0d;
            zIsDynamicView = true;
        }
        if (dM113085m <= 0.0d) {
            dM113085m = 1280.0d;
        }
        if (dM113085m2 <= 0.0d) {
            dM113085m2 = 720.0d;
        }
        int i10 = 17;
        if (fFloatValue <= 0.0f || fFloatValue2 <= 0.0f) {
            if (iIntValue == 2) {
                i3 = -1;
            } else {
                i3 = (int) ((fFloatValue * 9.0f) / 16.0f);
                i9 = 17;
            }
            i4 = -1;
        } else {
            double d3 = dM113085m / dM113085m2;
            double dM113016a = C16494ak.m113016a(Double.valueOf(d3));
            double dM113016a2 = C16494ak.m113016a(Double.valueOf(fFloatValue / fFloatValue2));
            if (dM113016a > dM113016a2) {
                i5 = (int) ((((double) fFloatValue) * dM113085m2) / dM113085m);
                i6 = 17;
            } else {
                if (dM113016a < dM113016a2) {
                    i7 = (int) (((double) fFloatValue2) * d3);
                    i5 = -1;
                    i6 = 17;
                } else {
                    i5 = -1;
                    i6 = 0;
                }
                if (zIsDynamicView) {
                    if (iM112256f == 102 && iM112256f != 202) {
                        i10 = i6;
                    } else if (iIntValue == 1) {
                        i5 = (int) (dM113085m2 / (dM113085m / ((double) fFloatValue)));
                        i7 = -1;
                    } else {
                        i7 = (int) (((double) fFloatValue2) * d3);
                        i5 = -1;
                    }
                    if (iM112256f == 302 && iM112256f != 802 && iM112256f != 5002010) {
                        i8 = i5;
                        i9 = i10;
                    } else if (d3 > 1.0d) {
                        i8 = (int) ((dM113085m2 * ((double) fFloatValue)) / dM113085m);
                        i9 = i10;
                        i7 = -1;
                    } else {
                        try {
                            int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 220.0f);
                            i9 = i10;
                            i7 = (int) ((dM113085m * ((double) iM113019a)) / dM113085m2);
                            i8 = iM113019a;
                        } catch (Throwable th) {
                            C16489af.m112967b("RefactorShow", th.getMessage());
                            i3 = i5;
                            i4 = i7;
                            i9 = i10;
                        }
                    }
                } else {
                    int i11 = i6;
                    i8 = i5;
                    i9 = i11;
                }
                i3 = i8;
                i4 = i7;
            }
            i7 = -1;
            if (zIsDynamicView) {
                if (iM112256f == 102) {
                    if (iIntValue == 1) {
                        i5 = (int) (dM113085m2 / (dM113085m / ((double) fFloatValue)));
                        i7 = -1;
                    } else {
                        i7 = (int) (((double) fFloatValue2) * d3);
                        i5 = -1;
                    }
                } else if (iIntValue == 1) {
                    i5 = (int) (dM113085m2 / (dM113085m / ((double) fFloatValue)));
                    i7 = -1;
                } else {
                    i7 = (int) (((double) fFloatValue2) * d3);
                    i5 = -1;
                }
                if (iM112256f == 302) {
                    if (d3 > 1.0d) {
                        i8 = (int) ((dM113085m2 * ((double) fFloatValue)) / dM113085m);
                        i9 = i10;
                        i7 = -1;
                    } else {
                        int iM113019a2 = C16494ak.m113019a(C16315c.m112030m().m111984c(), 220.0f);
                        i9 = i10;
                        i7 = (int) ((dM113085m * ((double) iM113019a2)) / dM113085m2);
                        i8 = iM113019a2;
                    }
                } else if (d3 > 1.0d) {
                    i8 = (int) ((dM113085m2 * ((double) fFloatValue)) / dM113085m);
                    i9 = i10;
                    i7 = -1;
                } else {
                    int iM113019a3 = C16494ak.m113019a(C16315c.m112030m().m111984c(), 220.0f);
                    i9 = i10;
                    i7 = (int) ((dM113085m * ((double) iM113019a3)) / dM113085m2);
                    i8 = iM113019a3;
                }
            } else {
                int i12 = i6;
                i8 = i5;
                i9 = i12;
            }
            i3 = i8;
            i4 = i7;
        }
        HashMap map2 = new HashMap();
        map2.put("width", Integer.valueOf(i4));
        map2.put("height", Integer.valueOf(i3));
        map2.put("gravity", Integer.valueOf(i9));
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    /* JADX INFO: renamed from: a */
    public final Object m114104a(Object obj) {
        StringBuilder sb;
        String str;
        String string;
        int i3 = 0;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return null;
        }
        int i4 = AnonymousClass1.f124803a[this.f124802a.ordinal()];
        if (i4 == 1) {
            return m114103b(map);
        }
        if (i4 == 2) {
            return m114102a(map);
        }
        if (i4 != 3) {
            return null;
        }
        int iIntValue = map.containsKey("videoCompleteTime") ? ((Integer) map.get("videoCompleteTime")).intValue() : 0;
        CampaignEx campaignEx = map.containsKey("campaign") ? (CampaignEx) map.get("campaign") : null;
        boolean zBooleanValue = map.containsKey("isIV") ? ((Boolean) map.get("isIV")).booleanValue() : false;
        int iIntValue2 = map.containsKey("videoSkipTime") ? ((Integer) map.get("videoSkipTime")).intValue() : 0;
        int iIntValue3 = map.containsKey("allDuration") ? ((Integer) map.get("allDuration")).intValue() : 0;
        int iIntValue4 = map.containsKey("curPlayPosition") ? ((Integer) map.get("curPlayPosition")).intValue() : 0;
        if (zBooleanValue) {
            string = String.format("%s", Integer.valueOf(iIntValue3 - iIntValue4));
        } else {
            if (iIntValue > iIntValue3) {
                iIntValue = iIntValue3;
            }
            int i5 = iIntValue <= 0 ? iIntValue3 - iIntValue4 : iIntValue - iIntValue4;
            if (i5 <= 0) {
                string = iIntValue <= 0 ? "0" : (String) C16315c.m112030m().m111984c().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                if (iIntValue <= 0) {
                    sb = new StringBuilder();
                    sb.append(i5);
                    str = "";
                } else {
                    sb = new StringBuilder();
                    sb.append(i5);
                    str = (String) C16315c.m112030m().m111984c().getResources().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left", "string"));
                }
                sb.append(str);
                string = sb.toString();
            }
        }
        if (campaignEx.getUseSkipTime() == 1) {
            int iMin = Math.min(iIntValue2, iIntValue3);
            if (iMin >= iIntValue || iMin < 0) {
                int i6 = iIntValue - iIntValue4;
                if (zBooleanValue) {
                    if (i6 > 0) {
                        string = i6 + ((String) C16315c.m112030m().m111984c().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                    } else if (i6 == 0) {
                        i3 = 8;
                    }
                }
            } else {
                int i7 = iMin - iIntValue4;
                if (i7 > 0) {
                    string = i7 + ((String) C16315c.m112030m().m111984c().getText(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                } else if (zBooleanValue && i7 == 0) {
                    i3 = 8;
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.put("countMsg", string);
        map2.put("valueVisible", Integer.valueOf(i3));
        return map2;
    }
}
