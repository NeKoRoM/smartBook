package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.monetization.ads.common.AdImpressionData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class z31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gn0 f161781a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21670gf f161782b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h12 f161783c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bg0 f161784d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i00 f161785e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22098my f161786f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final q41 f161787g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final mr1 f161788h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final lq0 f161789i;

    public /* synthetic */ z31(Context context, hj1 hj1Var) {
        gn0 gn0Var = new gn0(hj1Var);
        this(context, hj1Var, gn0Var, new C21670gf(context, hj1Var, gn0Var, 8), new h12(), new bg0(), new i00(hj1Var), new C22098my(), new q41(), new mr1(), new lq0());
    }

    public z31(@NotNull Context context, @NotNull hj1 reporter, @NotNull gn0 linkJsonParser, @NotNull C21670gf assetsJsonParser, @NotNull h12 urlJsonParser, @NotNull bg0 impressionDataParser, @NotNull i00 divKitDesignParser, @NotNull C22098my designJsonParser, @NotNull q41 nativeResponseTypeParser, @NotNull mr1 showNoticeTypeProvider, @NotNull lq0 mediaAssetImageFallbackSizeParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(linkJsonParser, "linkJsonParser");
        Intrinsics.m151744j(assetsJsonParser, "assetsJsonParser");
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(impressionDataParser, "impressionDataParser");
        Intrinsics.m151744j(divKitDesignParser, "divKitDesignParser");
        Intrinsics.m151744j(designJsonParser, "designJsonParser");
        Intrinsics.m151744j(nativeResponseTypeParser, "nativeResponseTypeParser");
        Intrinsics.m151744j(showNoticeTypeProvider, "showNoticeTypeProvider");
        Intrinsics.m151744j(mediaAssetImageFallbackSizeParser, "mediaAssetImageFallbackSizeParser");
        this.f161781a = linkJsonParser;
        this.f161782b = assetsJsonParser;
        this.f161783c = urlJsonParser;
        this.f161784d = impressionDataParser;
        this.f161785e = divKitDesignParser;
        this.f161786f = designJsonParser;
        this.f161787g = nativeResponseTypeParser;
        this.f161788h = showNoticeTypeProvider;
        this.f161789i = mediaAssetImageFallbackSizeParser;
    }

    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kr1 m143494a(@NotNull JSONObject jsonShowNotice) throws JSONException, n11 {
        Object objM150685b;
        Object objM150685b2;
        Object objM150685b3;
        Object objM150685b4;
        Object objM150685b5;
        lr1 lr1Var;
        Intrinsics.m151744j(jsonShowNotice, "jsonShowNotice");
        if (!a41.m133830a(jsonShowNotice, "delay", "url")) {
            throw new n11("Native Ad json has not required attributes");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Long.valueOf(jsonShowNotice.getLong("delay")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        Long l2 = (Long) objM150685b;
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        try {
            this.f161783c.getClass();
            objM150685b2 = Result.m150685b(h12.m136874a("url", jsonShowNotice));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM150685b2 = Result.m150685b(ResultKt.m150694a(th2));
        }
        if (Result.m150690g(objM150685b2)) {
            objM150685b2 = null;
        }
        String url = (String) objM150685b2;
        try {
            objM150685b3 = Result.m150685b(Double.valueOf(jsonShowNotice.optInt("visibilityPercent", 0)));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM150685b3 = Result.m150685b(ResultKt.m150694a(th3));
        }
        if (Result.m150690g(objM150685b3)) {
            objM150685b3 = null;
        }
        Double d3 = (Double) objM150685b3;
        int iK = (int) RangesKt.m151910k(d3 != null ? d3.doubleValue() : 0.0d, 0.0d, 100.0d);
        try {
            objM150685b4 = Result.m150685b(jsonShowNotice.getString("type"));
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.INSTANCE;
            objM150685b4 = Result.m150685b(ResultKt.m150694a(th4));
        }
        if (Result.m150690g(objM150685b4)) {
            objM150685b4 = null;
        }
        String str = (String) objM150685b4;
        if (str != null) {
            try {
                String upperCase = str.toUpperCase(Locale.ROOT);
                Intrinsics.m151743i(upperCase, "toUpperCase(...)");
                objM150685b5 = Result.m150685b(lr1.valueOf(upperCase));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM150685b5 = Result.m150685b(ResultKt.m150694a(th5));
            }
            if (Result.m150690g(objM150685b5)) {
                objM150685b5 = null;
            }
            lr1Var = (lr1) objM150685b5;
        } else {
            lr1Var = null;
        }
        if (lr1Var == null) {
            if (url != null) {
                this.f161788h.getClass();
                Intrinsics.m151744j(url, "url");
                if (StringsKt.m158007W(url, "/rtbcount/", false, 2, null)) {
                    lr1Var = lr1.f155222c;
                } else {
                    lr1Var = StringsKt.m158007W(url, "/count/", false, 2, null) ? lr1.f155221b : lr1.f155223d;
                }
            } else {
                lr1Var = lr1.f155223d;
            }
        }
        return new kr1(iK, jLongValue, lr1Var, url);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01b8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final s11 m143495a(@NotNull String response) throws JSONException, n11 {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject;
        String str4;
        String str5;
        String str6;
        String str7;
        ls1 ls1Var;
        String str8;
        String str9;
        List listN;
        C21653g6 c21653g6;
        EnumC21717h6 enumC21717h6;
        at1 at1Var;
        ct1 ct1Var;
        tk1 tk1Var;
        Iterator<String> it;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19 = "ad_pod";
        String str20 = "ImpressionDataParser";
        String str21 = "Json has not required attributes";
        String str22 = "attributeName";
        String str23 = "id";
        Intrinsics.m151744j(response, "response");
        JSONObject jsonResponse = new JSONObject(response);
        Intrinsics.m151744j(jsonResponse, "jsonResponse");
        JSONObject jsonAsset = jsonResponse.getJSONObject("native");
        Intrinsics.m151741g(jsonAsset);
        String str24 = AbstractC16378b.JSON_KEY_ADS;
        String str25 = "Native Ad json has not required attributes";
        if (!a41.m133830a(jsonAsset, AbstractC16378b.JSON_KEY_ADS)) {
            throw new n11("Native Ad json has not required attributes");
        }
        List listN2 = CollectionsKt.m151042n();
        List listN3 = CollectionsKt.m151042n();
        List listN4 = CollectionsKt.m151042n();
        List listN5 = CollectionsKt.m151042n();
        List listN6 = CollectionsKt.m151042n();
        Iterator<String> itKeys = jsonAsset.keys();
        String str26 = "keys(...)";
        Intrinsics.m151743i(itKeys, "keys(...)");
        List listM136681a = listN2;
        List list = listN3;
        List list2 = listN4;
        List list3 = listN5;
        List list4 = listN6;
        AdImpressionData adImpressionData = null;
        String str27 = null;
        er1 er1Var = null;
        C22875z5 c22875z5 = null;
        while (itKeys.hasNext()) {
            String jsonAttribute = itKeys.next();
            if (jsonAttribute != null) {
                String str28 = "assets";
                itKeys = itKeys;
                String str29 = "renderTrackingUrls";
                str19 = str19;
                String str30 = "jsonObject";
                String str31 = "showNotices";
                String str32 = str20;
                String str33 = str21;
                str2 = str22;
                switch (jsonAttribute.hashCode()) {
                    case -1777460514:
                        str4 = str24;
                        str5 = str25;
                        str6 = str26;
                        str7 = str32;
                        str = str33;
                        str3 = str23;
                        jSONObject = jsonAsset;
                        if (jsonAttribute.equals(str31)) {
                            ArrayList arrayList = new ArrayList();
                            JSONArray jSONArray = jSONObject.getJSONArray(str31);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                                Intrinsics.m151741g(jSONObject2);
                                arrayList.add(m143494a(jSONObject2));
                            }
                            itKeys = itKeys;
                            list4 = arrayList;
                        }
                        str25 = str5;
                        jsonAsset = jSONObject;
                        str20 = str7;
                        str19 = str19;
                        str23 = str3;
                        str22 = str2;
                        str24 = str4;
                        str21 = str;
                        str26 = str6;
                        break;
                    case -1422646231:
                        str4 = str24;
                        str5 = str25;
                        str6 = str26;
                        String str34 = str19;
                        String str35 = str32;
                        str8 = str33;
                        str9 = str2;
                        str3 = str23;
                        jSONObject = jsonAsset;
                        if (!jsonAttribute.equals(str34)) {
                            str7 = str35;
                            str19 = str34;
                            str2 = str9;
                            str = str8;
                        } else {
                            JSONObject adPod = jSONObject.getJSONObject(str34);
                            Intrinsics.m151741g(adPod);
                            Intrinsics.m151744j(adPod, "adPod");
                            JSONArray jsonArray = adPod.optJSONArray("items");
                            if (jsonArray != null) {
                                Intrinsics.m151744j(jsonArray, "jsonArray");
                                int length2 = jsonArray.length();
                                ArrayList arrayList2 = new ArrayList(length2);
                                int i4 = 0;
                                while (i4 < length2) {
                                    JSONObject jSONObjectOptJSONObject = jsonArray.optJSONObject(i4);
                                    Intrinsics.m151741g(jSONObjectOptJSONObject);
                                    String str36 = str35;
                                    String str37 = str34;
                                    long jOptLong = jSONObjectOptJSONObject.optLong(IronSourceConstants.EVENTS_DURATION);
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("skip");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        Intrinsics.m151744j(jSONObjectOptJSONObject2, str30);
                                        String strOptString = jSONObjectOptJSONObject2.optString("transition_strategy");
                                        at1[] at1VarArrValues = at1.values();
                                        int length3 = at1VarArrValues.length;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < length3) {
                                                at1 at1Var2 = at1VarArrValues[i5];
                                                at1[] at1VarArr = at1VarArrValues;
                                                if (Intrinsics.m151739e(at1Var2.m134090a(), strOptString)) {
                                                    at1Var = at1Var2;
                                                } else {
                                                    i5++;
                                                    at1VarArrValues = at1VarArr;
                                                }
                                            } else {
                                                at1Var = null;
                                            }
                                        }
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("visibility");
                                        ct1[] ct1VarArrValues = ct1.values();
                                        int length4 = ct1VarArrValues.length;
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 < length4) {
                                                ct1 ct1Var2 = ct1VarArrValues[i6];
                                                ct1[] ct1VarArr = ct1VarArrValues;
                                                if (Intrinsics.m151739e(ct1Var2.m135073a(), strOptString2)) {
                                                    ct1Var = ct1Var2;
                                                } else {
                                                    i6++;
                                                    ct1VarArrValues = ct1VarArr;
                                                }
                                            } else {
                                                ct1Var = null;
                                            }
                                        }
                                        c21653g6 = new C21653g6(at1Var, ct1Var, jSONObjectOptJSONObject2.optLong("delay"));
                                    } else {
                                        c21653g6 = null;
                                    }
                                    String strOptString3 = jSONObjectOptJSONObject.optString("transition_policy");
                                    EnumC21717h6[] enumC21717h6ArrValues = EnumC21717h6.values();
                                    int length5 = enumC21717h6ArrValues.length;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= length5) {
                                            enumC21717h6 = null;
                                        }
                                        enumC21717h6 = enumC21717h6ArrValues[i7];
                                        if (Intrinsics.m151739e(enumC21717h6.m136905a(), strOptString3)) {
                                        }
                                        i7++;
                                        break;
                                        break;
                                    }
                                    arrayList2.add(new C21586f6(jOptLong, c21653g6, enumC21717h6));
                                    i4++;
                                    str35 = str36;
                                    str34 = str37;
                                    str30 = str30;
                                    jsonArray = jsonArray;
                                    length2 = length2;
                                    str9 = str9;
                                    str8 = str8;
                                }
                                str7 = str35;
                                str19 = str34;
                                str2 = str9;
                                str = str8;
                                listN = arrayList2;
                            } else {
                                str7 = str35;
                                str19 = str34;
                                str2 = str9;
                                str = str8;
                                listN = CollectionsKt.m151042n();
                            }
                            itKeys = itKeys;
                            c22875z5 = new C22875z5(adPod.optInt("closable_ad_position"), adPod.optInt("reward_ad_position", RangesKt.m151903d(CollectionsKt.m151044p(listN), 0)), listN);
                        }
                        str25 = str5;
                        jsonAsset = jSONObject;
                        str20 = str7;
                        str19 = str19;
                        str23 = str3;
                        str22 = str2;
                        str24 = str4;
                        str21 = str;
                        str26 = str6;
                        break;
                    case -1408207997:
                        str4 = str24;
                        str5 = str25;
                        str6 = str26;
                        str20 = str32;
                        str8 = str33;
                        str9 = str2;
                        str3 = str23;
                        jSONObject = jsonAsset;
                        if (jsonAttribute.equals("assets")) {
                            listM136681a = this.f161782b.m136681a(jSONObject);
                            str25 = str5;
                            jsonAsset = jSONObject;
                            str22 = str9;
                            str21 = str8;
                            str23 = str3;
                            str24 = str4;
                            str26 = str6;
                            itKeys = itKeys;
                        } else {
                            str7 = str20;
                            str2 = str9;
                            str = str8;
                        }
                        break;
                    case -113850029:
                        JSONObject jsonAsset2 = jsonAsset;
                        str4 = str24;
                        str5 = str25;
                        str6 = str26;
                        str8 = str33;
                        str9 = str2;
                        str3 = str23;
                        if (jsonAttribute.equals("impressionData")) {
                            this.f161784d.getClass();
                            Intrinsics.m151744j(jsonAsset2, "jsonObject");
                            Intrinsics.m151744j("impressionData", str9);
                            try {
                                gm0 gm0Var = gm0.f152852a;
                                Intrinsics.m151744j(jsonAsset2, "jsonAsset");
                                Intrinsics.m151744j("impressionData", "jsonAttribute");
                                String string = jsonAsset2.getString("impressionData");
                                Intrinsics.m151741g(string);
                                if (string.length() == 0 || Intrinsics.m151739e("null", string)) {
                                    throw new JSONException(str8);
                                }
                                adImpressionData = new AdImpressionData(string);
                                str25 = str5;
                                jsonAsset = jsonAsset2;
                                str22 = str9;
                                str21 = str8;
                                str23 = str3;
                                str20 = str32;
                            } catch (Exception e3) {
                                str20 = str32;
                                Log.e(str20, String.valueOf(e3.getMessage()));
                                str25 = str5;
                                jsonAsset = jsonAsset2;
                                str22 = str9;
                                str21 = str8;
                                adImpressionData = null;
                                str23 = str3;
                            }
                            str24 = str4;
                            str26 = str6;
                            itKeys = itKeys;
                        } else {
                            str7 = str32;
                            jSONObject = jsonAsset2;
                            str2 = str9;
                            str = str8;
                        }
                        break;
                    case 96432:
                        if (!jsonAttribute.equals(str24)) {
                            str4 = str24;
                            str5 = str25;
                            str6 = str26;
                            str7 = str32;
                            str = str33;
                            str3 = str23;
                            jSONObject = jsonAsset;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            JSONArray jSONArray2 = jsonAsset.getJSONArray(str24);
                            String str38 = str24;
                            int length6 = jSONArray2.length();
                            JSONObject jSONObject3 = jsonAsset;
                            int i8 = 0;
                            while (i8 < length6) {
                                int i9 = length6;
                                JSONObject jsonAsset3 = jSONArray2.getJSONObject(i8);
                                Intrinsics.m151741g(jsonAsset3);
                                Intrinsics.m151744j(jsonAsset3, "jsonNativeAd");
                                JSONArray jSONArray3 = jSONArray2;
                                String str39 = str25;
                                String str40 = "link";
                                int i10 = i8;
                                if (!a41.m133830a(jsonAsset3, "adType", str28, "link")) {
                                    throw new n11(str39);
                                }
                                this.f161787g.getClass();
                                Intrinsics.m151744j(jsonAsset3, "jsonNativeAd");
                                Intrinsics.m151744j(jsonAsset3, "jsonAsset");
                                Intrinsics.m151744j("adType", "jsonAttribute");
                                String string2 = jsonAsset3.getString("adType");
                                if (string2 == null || string2.length() == 0 || Intrinsics.m151739e(string2, "null")) {
                                    throw new n11(str39);
                                }
                                Intrinsics.m151741g(string2);
                                tk1[] tk1VarArrValues = tk1.values();
                                int length7 = tk1VarArrValues.length;
                                String str41 = str28;
                                int i11 = 0;
                                while (true) {
                                    if (i11 < length7) {
                                        tk1 tk1Var2 = tk1VarArrValues[i11];
                                        tk1[] tk1VarArr = tk1VarArrValues;
                                        if (Intrinsics.m151739e(tk1Var2.m141125a(), string2)) {
                                            tk1Var = tk1Var2;
                                        } else {
                                            i11++;
                                            tk1VarArrValues = tk1VarArr;
                                        }
                                    } else {
                                        tk1Var = null;
                                    }
                                }
                                if (tk1Var == null) {
                                    throw new n11(str39);
                                }
                                ArrayList arrayListM136681a = this.f161782b.m136681a(jsonAsset3);
                                HashSet hashSet = new HashSet();
                                HashSet hashSet2 = new HashSet();
                                Iterator<String> itKeys2 = jsonAsset3.keys();
                                Intrinsics.m151743i(itKeys2, str26);
                                String strOptString4 = null;
                                String strOptString5 = null;
                                fn0 fn0VarM136771a = null;
                                AdImpressionData adImpressionData2 = null;
                                k70 k70VarM142807a = null;
                                k70 k70VarM142807a2 = null;
                                while (itKeys2.hasNext()) {
                                    String next = itKeys2.next();
                                    if (next != null) {
                                        it = itKeys2;
                                        switch (next.hashCode()) {
                                            case -1798519398:
                                                str10 = str29;
                                                str11 = str26;
                                                str16 = str33;
                                                str17 = str2;
                                                str13 = str31;
                                                str12 = str32;
                                                str14 = str23;
                                                str15 = str40;
                                                if (next.equals("hideConditions")) {
                                                    C22773xo c22773xo = new C22773xo();
                                                    Intrinsics.m151741g(next);
                                                    k70VarM142807a = c22773xo.m142807a(next, jsonAsset3);
                                                }
                                                str40 = str15;
                                                str23 = str14;
                                                str31 = str13;
                                                str32 = str12;
                                                str26 = str11;
                                                str2 = str17;
                                                str33 = str16;
                                                str29 = str10;
                                                itKeys2 = it;
                                                break;
                                            case -1777460514:
                                                str10 = str29;
                                                str11 = str26;
                                                String str42 = str32;
                                                str16 = str33;
                                                str17 = str2;
                                                str14 = str23;
                                                String str43 = str31;
                                                if (next.equals(str43)) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    str15 = str40;
                                                    JSONArray jSONArray4 = jsonAsset3.getJSONArray(str43);
                                                    str13 = str43;
                                                    int length8 = jSONArray4.length();
                                                    str12 = str42;
                                                    int i12 = 0;
                                                    while (i12 < length8) {
                                                        int i13 = length8;
                                                        JSONObject jSONObject4 = jSONArray4.getJSONObject(i12);
                                                        Intrinsics.m151741g(jSONObject4);
                                                        arrayList4.add(m143494a(jSONObject4));
                                                        i12++;
                                                        length8 = i13;
                                                    }
                                                    hashSet2.addAll(arrayList4);
                                                } else {
                                                    str13 = str43;
                                                    str15 = str40;
                                                    str12 = str42;
                                                }
                                                str40 = str15;
                                                str23 = str14;
                                                str31 = str13;
                                                str32 = str12;
                                                str26 = str11;
                                                str2 = str17;
                                                str33 = str16;
                                                str29 = str10;
                                                itKeys2 = it;
                                                break;
                                            case -113850029:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals("impressionData")) {
                                                    this.f161784d.getClass();
                                                    Intrinsics.m151744j(jsonAsset3, "jsonObject");
                                                    String str44 = str2;
                                                    Intrinsics.m151744j("impressionData", str44);
                                                    try {
                                                        gm0 gm0Var2 = gm0.f152852a;
                                                        Intrinsics.m151744j(jsonAsset3, "jsonAsset");
                                                        Intrinsics.m151744j("impressionData", "jsonAttribute");
                                                        String string3 = jsonAsset3.getString("impressionData");
                                                        Intrinsics.m151741g(string3);
                                                        if (string3.length() != 0 && !Intrinsics.m151739e("null", string3)) {
                                                            str2 = str44;
                                                            adImpressionData2 = new AdImpressionData(string3);
                                                            str29 = str10;
                                                            itKeys2 = it;
                                                            str26 = str11;
                                                            break;
                                                        } else {
                                                            str18 = str33;
                                                            try {
                                                                throw new JSONException(str18);
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                            }
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        str18 = str33;
                                                    }
                                                    Log.e(str32, String.valueOf(e.getMessage()));
                                                    str2 = str44;
                                                    str33 = str18;
                                                    adImpressionData2 = null;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                    str26 = str11;
                                                } else {
                                                    str16 = str33;
                                                    str17 = str2;
                                                    str13 = str31;
                                                    str12 = str32;
                                                    str14 = str23;
                                                    str15 = str40;
                                                    str40 = str15;
                                                    str23 = str14;
                                                    str31 = str13;
                                                    str32 = str12;
                                                    str26 = str11;
                                                    str2 = str17;
                                                    str33 = str16;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                }
                                                break;
                                            case 3355:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals(str23)) {
                                                    strOptString4 = jsonAsset3.optString(str23, "");
                                                    Intrinsics.m151741g(strOptString4);
                                                    if (strOptString4.length() <= 0) {
                                                        strOptString4 = null;
                                                    }
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                    str26 = str11;
                                                } else {
                                                    str16 = str33;
                                                    str17 = str2;
                                                    str13 = str31;
                                                    str12 = str32;
                                                    str14 = str23;
                                                    str15 = str40;
                                                    str40 = str15;
                                                    str23 = str14;
                                                    str31 = str13;
                                                    str32 = str12;
                                                    str26 = str11;
                                                    str2 = str17;
                                                    str33 = str16;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                }
                                                break;
                                            case 3237038:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals("info")) {
                                                    strOptString5 = jsonAsset3.optString(next, "");
                                                    Intrinsics.m151741g(strOptString5);
                                                    if (strOptString5.length() <= 0) {
                                                        strOptString5 = null;
                                                    }
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                    str26 = str11;
                                                } else {
                                                    str16 = str33;
                                                    str17 = str2;
                                                    str13 = str31;
                                                    str12 = str32;
                                                    str14 = str23;
                                                    str15 = str40;
                                                    str40 = str15;
                                                    str23 = str14;
                                                    str31 = str13;
                                                    str32 = str12;
                                                    str26 = str11;
                                                    str2 = str17;
                                                    str33 = str16;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                }
                                                break;
                                            case 3321850:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals(str40)) {
                                                    JSONObject jSONObject5 = jsonAsset3.getJSONObject(next);
                                                    gn0 gn0Var = this.f161781a;
                                                    Intrinsics.m151741g(jSONObject5);
                                                    fn0VarM136771a = gn0Var.m136771a(jSONObject5);
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                    str26 = str11;
                                                } else {
                                                    str16 = str33;
                                                    str17 = str2;
                                                    str13 = str31;
                                                    str12 = str32;
                                                    str14 = str23;
                                                    str15 = str40;
                                                    str40 = str15;
                                                    str23 = str14;
                                                    str31 = str13;
                                                    str32 = str12;
                                                    str26 = str11;
                                                    str2 = str17;
                                                    str33 = str16;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                }
                                                break;
                                            case 458247106:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals("renderTrackingUrl")) {
                                                    h12 h12Var = this.f161783c;
                                                    Intrinsics.m151741g(next);
                                                    h12Var.getClass();
                                                    hashSet.add(h12.m136874a(next, jsonAsset3));
                                                }
                                                str16 = str33;
                                                str17 = str2;
                                                str13 = str31;
                                                str12 = str32;
                                                str14 = str23;
                                                str15 = str40;
                                                str40 = str15;
                                                str23 = str14;
                                                str31 = str13;
                                                str32 = str12;
                                                str26 = str11;
                                                str2 = str17;
                                                str33 = str16;
                                                str29 = str10;
                                                itKeys2 = it;
                                                break;
                                            case 635399221:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals("showNotice")) {
                                                    JSONObject jSONObject6 = jsonAsset3.getJSONObject(next);
                                                    Intrinsics.m151741g(jSONObject6);
                                                    hashSet2.add(m143494a(jSONObject6));
                                                }
                                                str16 = str33;
                                                str17 = str2;
                                                str13 = str31;
                                                str12 = str32;
                                                str14 = str23;
                                                str15 = str40;
                                                str40 = str15;
                                                str23 = str14;
                                                str31 = str13;
                                                str32 = str12;
                                                str26 = str11;
                                                str2 = str17;
                                                str33 = str16;
                                                str29 = str10;
                                                itKeys2 = it;
                                                break;
                                            case 663229845:
                                                str10 = str29;
                                                str11 = str26;
                                                if (next.equals("showConditions")) {
                                                    C22773xo c22773xo2 = new C22773xo();
                                                    Intrinsics.m151741g(next);
                                                    k70VarM142807a2 = c22773xo2.m142807a(next, jsonAsset3);
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                    str26 = str11;
                                                } else {
                                                    str16 = str33;
                                                    str17 = str2;
                                                    str13 = str31;
                                                    str12 = str32;
                                                    str14 = str23;
                                                    str15 = str40;
                                                    str40 = str15;
                                                    str23 = str14;
                                                    str31 = str13;
                                                    str32 = str12;
                                                    str26 = str11;
                                                    str2 = str17;
                                                    str33 = str16;
                                                    str29 = str10;
                                                    itKeys2 = it;
                                                }
                                                break;
                                            case 1320758513:
                                                if (next.equals(str29)) {
                                                    ArrayList arrayList5 = new ArrayList();
                                                    JSONArray jSONArray5 = jsonAsset3.getJSONArray(str29);
                                                    str10 = str29;
                                                    int length9 = jSONArray5.length();
                                                    str11 = str26;
                                                    int i14 = 0;
                                                    while (i14 < length9) {
                                                        int i15 = length9;
                                                        String string4 = jSONArray5.getString(i14);
                                                        Intrinsics.m151741g(string4);
                                                        arrayList5.add(string4);
                                                        i14++;
                                                        length9 = i15;
                                                    }
                                                    hashSet.addAll(arrayList5);
                                                }
                                                str16 = str33;
                                                str17 = str2;
                                                str13 = str31;
                                                str12 = str32;
                                                str14 = str23;
                                                str15 = str40;
                                                str40 = str15;
                                                str23 = str14;
                                                str31 = str13;
                                                str32 = str12;
                                                str26 = str11;
                                                str2 = str17;
                                                str33 = str16;
                                                str29 = str10;
                                                itKeys2 = it;
                                                break;
                                            default:
                                                break;
                                        }
                                    } else {
                                        it = itKeys2;
                                    }
                                    str10 = str29;
                                    str11 = str26;
                                    str16 = str33;
                                    str17 = str2;
                                    str13 = str31;
                                    str12 = str32;
                                    str14 = str23;
                                    str15 = str40;
                                    str40 = str15;
                                    str23 = str14;
                                    str31 = str13;
                                    str32 = str12;
                                    str26 = str11;
                                    str2 = str17;
                                    str33 = str16;
                                    str29 = str10;
                                    itKeys2 = it;
                                }
                                String str45 = str29;
                                String str46 = str26;
                                String str47 = str33;
                                String str48 = str2;
                                String str49 = str31;
                                String str50 = str32;
                                String str51 = str23;
                                fz0 fz0Var = new fz0(tk1Var, arrayListM136681a, strOptString4, strOptString5, fn0VarM136771a, adImpressionData2, k70VarM142807a, k70VarM142807a2, CollectionsKt.m151137o1(hashSet), CollectionsKt.m151137o1(hashSet2));
                                List<C22061me<?>> listM136491b = fz0Var.m136491b();
                                fn0 fn0VarM136494e = fz0Var.m136494e();
                                if (listM136491b.isEmpty() || fn0VarM136494e == null) {
                                    throw new n11(str39);
                                }
                                arrayList3.add(fz0Var);
                                i8 = i10 + 1;
                                length6 = i9;
                                str23 = str51;
                                str31 = str49;
                                str32 = str50;
                                jSONArray2 = jSONArray3;
                                str25 = str39;
                                str26 = str46;
                                str2 = str48;
                                str33 = str47;
                                str28 = str41;
                                str29 = str45;
                            }
                            itKeys = itKeys;
                            list = arrayList3;
                            str22 = str2;
                            str19 = str19;
                            str21 = str33;
                            str20 = str32;
                            str24 = str38;
                            jsonAsset = jSONObject3;
                        }
                        break;
                    case 116643:
                        if (!jsonAttribute.equals("ver")) {
                            str4 = str24;
                            str5 = str25;
                            str6 = str26;
                            str7 = str32;
                            str = str33;
                            str3 = str23;
                            jSONObject = jsonAsset;
                        } else {
                            Intrinsics.m151741g(jsonAttribute);
                            Intrinsics.m151744j(jsonAsset, "jsonAsset");
                            Intrinsics.m151744j(jsonAttribute, "jsonAttribute");
                            String string5 = jsonAsset.getString(jsonAttribute);
                            if (string5 == null || string5.length() == 0 || Intrinsics.m151739e(string5, "null")) {
                                throw new n11(str25);
                            }
                            Intrinsics.m151741g(string5);
                            str27 = string5;
                            str19 = str19;
                            str20 = str32;
                            str21 = str33;
                            str22 = str2;
                        }
                        break;
                    case 1320758513:
                        if (jsonAttribute.equals("renderTrackingUrls")) {
                            ArrayList arrayList6 = new ArrayList();
                            JSONArray jSONArray6 = jsonAsset.getJSONArray("renderTrackingUrls");
                            int length10 = jSONArray6.length();
                            for (int i16 = 0; i16 < length10; i16++) {
                                String string6 = jSONArray6.getString(i16);
                                Intrinsics.m151741g(string6);
                                arrayList6.add(string6);
                            }
                            list2 = arrayList6;
                            str19 = str19;
                            str20 = str32;
                            str21 = str33;
                            str22 = str2;
                        } else {
                            str4 = str24;
                            str5 = str25;
                            str6 = str26;
                            str7 = str32;
                            str = str33;
                            str3 = str23;
                            jSONObject = jsonAsset;
                        }
                        break;
                    case 1434631203:
                        if (jsonAttribute.equals("settings")) {
                            JSONObject jsonAsset4 = jsonAsset.getJSONObject("settings");
                            Iterator<String> itKeys3 = jsonAsset4.keys();
                            Intrinsics.m151743i(itKeys3, str26);
                            JSONObject jsonObject = null;
                            String str52 = null;
                            Long lValueOf = null;
                            boolean z2 = false;
                            boolean zOptBoolean = false;
                            while (itKeys3.hasNext()) {
                                String jsonAttribute2 = itKeys3.next();
                                if (jsonAttribute2 != null) {
                                    switch (jsonAttribute2.hashCode()) {
                                        case -975961388:
                                            if (!jsonAttribute2.equals("templateType")) {
                                                continue;
                                            } else {
                                                Intrinsics.m151741g(jsonAsset4);
                                                Intrinsics.m151741g(jsonAttribute2);
                                                Intrinsics.m151744j(jsonAsset4, "jsonAsset");
                                                Intrinsics.m151744j(jsonAttribute2, "jsonAttribute");
                                                String string7 = jsonAsset4.getString(jsonAttribute2);
                                                if (string7 == null || string7.length() == 0 || Intrinsics.m151739e(string7, "null")) {
                                                    throw new n11(str25);
                                                }
                                                Intrinsics.m151741g(string7);
                                                str52 = string7;
                                            }
                                            break;
                                        case 370967731:
                                            if (jsonAttribute2.equals("highlightingEnabled")) {
                                                z2 = jsonAsset4.getBoolean(jsonAttribute2);
                                            }
                                            break;
                                        case 1352271078:
                                            if (jsonAttribute2.equals("multiBannerAutoScrollInterval")) {
                                                lValueOf = Long.valueOf(jsonAsset4.getLong(jsonAttribute2));
                                            }
                                            break;
                                        case 1971060391:
                                            if (jsonAttribute2.equals("isLoopingVideo")) {
                                                zOptBoolean = jsonAsset4.optBoolean(jsonAttribute2);
                                            }
                                            break;
                                        case 2028941137:
                                            if (jsonAttribute2.equals("mediaAssetImageFallback")) {
                                                jsonObject = jsonAsset4.getJSONObject(jsonAttribute2);
                                            }
                                            break;
                                    }
                                }
                            }
                            if (jsonObject != null) {
                                this.f161789i.getClass();
                                Intrinsics.m151744j(jsonObject, "jsonObject");
                                if (jsonObject.has("width") && jsonObject.has("height")) {
                                    ls1Var = new ls1(jsonObject.getInt("width"), jsonObject.getInt("height"));
                                } else {
                                    ls1Var = null;
                                }
                            } else {
                                ls1Var = null;
                            }
                            er1Var = new er1(str52, lValueOf, z2, zOptBoolean, ls1Var);
                            str19 = str19;
                            str20 = str32;
                            str21 = str33;
                            str22 = str2;
                        } else {
                            str4 = str24;
                            str5 = str25;
                            str6 = str26;
                            str7 = str32;
                            str = str33;
                            str3 = str23;
                            jSONObject = jsonAsset;
                        }
                        break;
                    case 1557034613:
                        if (jsonAttribute.equals("designs")) {
                            ArrayList arrayList7 = new ArrayList();
                            JSONArray jSONArray7 = jsonAsset.getJSONArray("designs");
                            int length11 = jSONArray7.length();
                            for (int i17 = 0; i17 < length11; i17++) {
                                JSONObject jSONObject7 = jSONArray7.getJSONObject(i17);
                                C22098my c22098my = this.f161786f;
                                Intrinsics.m151741g(jSONObject7);
                                C21756hy c21756hyM139002a = c22098my.m139002a(jSONObject7);
                                d00 d00VarM137167a = c21756hyM139002a != null ? this.f161785e.m137167a(c21756hyM139002a) : null;
                                if (d00VarM137167a != null) {
                                    arrayList7.add(d00VarM137167a);
                                }
                            }
                            list3 = arrayList7;
                            str19 = str19;
                            str20 = str32;
                            str21 = str33;
                            str22 = str2;
                        } else {
                            str4 = str24;
                            str5 = str25;
                            str6 = str26;
                            str7 = str32;
                            str = str33;
                            str3 = str23;
                            jSONObject = jsonAsset;
                        }
                        break;
                    default:
                        str4 = str24;
                        str5 = str25;
                        str6 = str26;
                        str7 = str32;
                        str = str33;
                        str3 = str23;
                        jSONObject = jsonAsset;
                        break;
                }
            } else {
                str19 = str19;
                str = str21;
                str2 = str22;
                str3 = str23;
                jSONObject = jsonAsset;
                str4 = str24;
                str5 = str25;
                itKeys = itKeys;
                str6 = str26;
                str7 = str20;
            }
            itKeys = itKeys;
            str25 = str5;
            jsonAsset = jSONObject;
            str20 = str7;
            str19 = str19;
            str23 = str3;
            str22 = str2;
            str24 = str4;
            str21 = str;
            str26 = str6;
        }
        String str53 = str25;
        if (list.isEmpty()) {
            throw new n11(str53);
        }
        return new s11(list, listM136681a, list2, adImpressionData, MapsKt.m151196g(TuplesKt.m150704a("status", dj1.EnumC21484c.f151578c)), list3, list4, str27, er1Var, c22875z5);
    }
}
