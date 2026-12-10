package net.lingala.zip4j.model;

import com.unity3d.services.UnityAdsConstants;
import java.util.TimeZone;
import net.lingala.zip4j.util.InternalZipConstants;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes10.dex */
public class ZipParameters implements Cloneable {

    /* JADX INFO: renamed from: c */
    private int f183730c;

    /* JADX INFO: renamed from: h */
    private String f183734h;

    /* JADX INFO: renamed from: k */
    private String f183737k;

    /* JADX INFO: renamed from: m */
    private int f183739m;

    /* JADX INFO: renamed from: n */
    private String f183740n;

    /* JADX INFO: renamed from: o */
    private String f183741o;

    /* JADX INFO: renamed from: p */
    private boolean f183742p;

    /* JADX INFO: renamed from: b */
    private int f183729b = 8;

    /* JADX INFO: renamed from: d */
    private boolean f183731d = false;

    /* JADX INFO: renamed from: g */
    private boolean f183733g = true;

    /* JADX INFO: renamed from: f */
    private int f183732f = -1;

    /* JADX INFO: renamed from: i */
    private int f183735i = -1;

    /* JADX INFO: renamed from: j */
    private boolean f183736j = true;

    /* JADX INFO: renamed from: l */
    private TimeZone f183738l = TimeZone.getDefault();

    /* JADX INFO: renamed from: a */
    public int m161461a() {
        return this.f183735i;
    }

    /* JADX INFO: renamed from: b */
    public int m161462b() {
        return this.f183730c;
    }

    /* JADX INFO: renamed from: c */
    public int m161463c() {
        return this.f183729b;
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: d */
    public String m161464d() {
        return this.f183740n;
    }

    /* JADX INFO: renamed from: e */
    public int m161465e() {
        return this.f183732f;
    }

    /* JADX INFO: renamed from: f */
    public String m161466f() {
        return this.f183741o;
    }

    /* JADX INFO: renamed from: h */
    public String m161467h() {
        return this.f183734h;
    }

    /* JADX INFO: renamed from: i */
    public String m161468i() {
        return this.f183737k;
    }

    /* JADX INFO: renamed from: l */
    public int m161469l() {
        return this.f183739m;
    }

    /* JADX INFO: renamed from: m */
    public TimeZone m161470m() {
        return this.f183738l;
    }

    /* JADX INFO: renamed from: n */
    public boolean m161471n() {
        return this.f183731d;
    }

    /* JADX INFO: renamed from: o */
    public boolean m161472o() {
        return this.f183736j;
    }

    /* JADX INFO: renamed from: p */
    public boolean m161473p() {
        return this.f183733g;
    }

    /* JADX INFO: renamed from: q */
    public boolean m161474q() {
        return this.f183742p;
    }

    /* JADX INFO: renamed from: r */
    public void m161475r(int i3) {
        this.f183735i = i3;
    }

    /* JADX INFO: renamed from: s */
    public void m161476s(int i3) {
        this.f183730c = i3;
    }

    /* JADX INFO: renamed from: t */
    public void m161477t(int i3) {
        this.f183729b = i3;
    }

    /* JADX INFO: renamed from: u */
    public void m161478u(String str) {
        this.f183740n = str;
    }

    /* JADX INFO: renamed from: v */
    public void m161479v(boolean z2) {
        this.f183731d = z2;
    }

    /* JADX INFO: renamed from: w */
    public void m161480w(int i3) {
        this.f183732f = i3;
    }

    /* JADX INFO: renamed from: x */
    public void m161481x(String str) {
        this.f183734h = str;
    }

    /* JADX INFO: renamed from: y */
    public void m161482y(String str) {
        if (Zip4jUtil.m161581x(str)) {
            if (!str.endsWith("\\") && !str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                str = str + InternalZipConstants.f183781b;
            }
            str = str.replaceAll("\\\\", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        }
        this.f183737k = str;
    }

    /* JADX INFO: renamed from: z */
    public void m161483z(int i3) {
        this.f183739m = i3;
    }
}
