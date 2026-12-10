package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.gq */
/* JADX INFO: loaded from: classes4.dex */
public class C4409gq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    public final Set f54792a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final Set f54793b = new HashSet();

    /* JADX INFO: renamed from: c */
    private Uri f54794c;

    /* JADX INFO: renamed from: d */
    private Uri f54795d;

    /* JADX INFO: renamed from: f */
    private int f54796f;

    /* JADX INFO: renamed from: g */
    private int f54797g;

    /* JADX INFO: renamed from: a */
    public static ImageView m48345a(Uri uri, Context context, C5018j c5018j) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        ImageViewUtils.setImageUri(imageView, uri, c5018j);
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public static C4409gq m48346a(C4337es c4337es, C5018j c5018j) {
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        C4337es c4337esM47707c = c4337es.m47707c("StaticResource");
        if (c4337esM47707c == null || !URLUtil.isValidUrl(c4337esM47707c.m47709d())) {
            c5018j.m52003I();
            if (!C5030n.m52216a()) {
                return null;
            }
            c5018j.m52003I().m52230b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        C4409gq c4409gq = new C4409gq();
        c4409gq.f54794c = Uri.parse(c4337esM47707c.m47709d());
        C4337es c4337esM47705b = c4337es.m47705b("IconClickThrough");
        if (c4337esM47705b != null && URLUtil.isValidUrl(c4337esM47705b.m47709d())) {
            c4409gq.f54795d = Uri.parse(c4337esM47705b.m47709d());
        }
        String str = (String) c4337es.m47704a().get("width");
        int i3 = 0;
        int i4 = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = (String) c4337es.m47704a().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i3 = Integer.parseInt(str2);
        }
        int iIntValue = ((Integer) c5018j.m52027a(C5097sj.f58812M4)).intValue();
        if (i4 <= 0 || i3 <= 0) {
            c4409gq.f54797g = iIntValue;
            c4409gq.f54796f = iIntValue;
        } else {
            double d3 = i4 / i3;
            int iMin = Math.min(Math.max(i4, i3), iIntValue);
            if (i4 >= i3) {
                c4409gq.f54796f = iMin;
                c4409gq.f54797g = (int) (((double) iMin) / d3);
            } else {
                c4409gq.f54797g = iMin;
                c4409gq.f54796f = (int) (((double) iMin) * d3);
            }
        }
        return c4409gq;
    }

    /* JADX INFO: renamed from: a */
    public static C4409gq m48347a(JSONObject jSONObject, C5018j c5018j) {
        C4556kq c4556kqM49331a;
        C4556kq c4556kqM49331a2;
        if (jSONObject == null) {
            return null;
        }
        C4409gq c4409gq = new C4409gq();
        String string = JsonUtils.getString(jSONObject, "image_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        c4409gq.f54794c = Uri.parse(string);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "click_trackers", new JSONArray());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null && (c4556kqM49331a2 = C4556kq.m49331a(jSONObject2, c5018j)) != null) {
                c4409gq.f54792a.add(c4556kqM49331a2);
            }
        }
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "view_trackers", new JSONArray());
        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, i4, (JSONObject) null);
            if (jSONObject3 != null && (c4556kqM49331a = C4556kq.m49331a(jSONObject3, c5018j)) != null) {
                c4409gq.f54793b.add(c4556kqM49331a);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "click_uri", null);
        c4409gq.f54795d = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        c4409gq.f54796f = JsonUtils.getInt(jSONObject, "width", 0);
        c4409gq.f54797g = JsonUtils.getInt(jSONObject, "height", 0);
        return c4409gq;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f54792a.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C4556kq) it.next()).mo46259a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f54793b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(((C4556kq) it2.next()).mo46259a());
        }
        JsonUtils.putJsonArray(jSONObject, "view_trackers", jSONArray2);
        Uri uri = this.f54794c;
        JsonUtils.putString(jSONObject, "image_uri", uri == null ? null : uri.toString());
        Uri uri2 = this.f54795d;
        JsonUtils.putString(jSONObject, "click_uri", uri2 != null ? uri2.toString() : null);
        JsonUtils.putInt(jSONObject, "width", this.f54796f);
        JsonUtils.putInt(jSONObject, "height", this.f54797g);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public Set m48348b() {
        return this.f54792a;
    }

    /* JADX INFO: renamed from: c */
    public Uri m48349c() {
        return this.f54795d;
    }

    /* JADX INFO: renamed from: d */
    public int m48350d() {
        return this.f54797g;
    }

    /* JADX INFO: renamed from: e */
    public Uri m48351e() {
        return this.f54794c;
    }

    /* JADX INFO: renamed from: f */
    public Set m48352f() {
        return this.f54793b;
    }

    /* JADX INFO: renamed from: g */
    public int m48353g() {
        return this.f54796f;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + m48351e() + "', clickUri='" + m48349c() + "', width=" + m48353g() + ", height=" + m48350d() + "}";
    }
}
