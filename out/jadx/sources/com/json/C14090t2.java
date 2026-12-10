package com.json;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.t2 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class C14090t2 implements Parcelable {
    public static final Parcelable.Creator<C14090t2> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private String f103624a;

    /* JADX INFO: renamed from: b */
    private String f103625b;

    /* JADX INFO: renamed from: c */
    private String f103626c;

    /* JADX INFO: renamed from: d */
    private boolean f103627d;

    /* JADX INFO: renamed from: e */
    private int f103628e;

    /* JADX INFO: renamed from: f */
    private ArrayList<String> f103629f;

    /* JADX INFO: renamed from: g */
    private ArrayList<String> f103630g;

    /* JADX INFO: renamed from: h */
    private ArrayList<String> f103631h;

    /* JADX INFO: renamed from: i */
    private ArrayList<String> f103632i;

    /* JADX INFO: renamed from: j */
    private String f103633j;

    /* JADX INFO: renamed from: k */
    private String f103634k;

    /* JADX INFO: renamed from: l */
    private Map<String, String> f103635l;

    /* JADX INFO: renamed from: com.ironsource.t2$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements Parcelable.Creator<C14090t2> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C14090t2 createFromParcel(Parcel parcel) {
            return new C14090t2(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C14090t2[] newArray(int i3) {
            return new C14090t2[i3];
        }
    }

    public C14090t2() {
        m98324i();
    }

    private C14090t2(Parcel parcel) {
        m98324i();
        try {
            this.f103627d = parcel.readByte() != 0;
            this.f103628e = parcel.readInt();
            this.f103624a = parcel.readString();
            this.f103625b = parcel.readString();
            this.f103626c = parcel.readString();
            this.f103633j = parcel.readString();
            this.f103634k = parcel.readString();
            this.f103635l = m98323a(parcel.readString());
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m98324i();
        }
    }

    /* synthetic */ C14090t2(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m98323a(String str) {
        IronLog ironLog;
        String string;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            ironLog = IronLog.INTERNAL;
            string = e3.toString();
            ironLog.error(string);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            ironLog = IronLog.INTERNAL;
            string = th.toString();
            ironLog.error(string);
        }
        return map;
    }

    /* JADX INFO: renamed from: i */
    private void m98324i() {
        this.f103627d = false;
        this.f103628e = -1;
        this.f103629f = new ArrayList<>();
        this.f103630g = new ArrayList<>();
        this.f103631h = new ArrayList<>();
        this.f103632i = new ArrayList<>();
        this.f103634k = "";
        this.f103633j = "";
        this.f103635l = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public void m98325a() {
        this.f103628e = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m98326a(int i3) {
        this.f103628e = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m98327a(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            this.f103630g.remove(str);
        } else if (this.f103630g.indexOf(str) == -1) {
            this.f103630g.add(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98328a(Map<String, String> map) {
        this.f103635l = map;
    }

    /* JADX INFO: renamed from: a */
    public void m98329a(boolean z2) {
        this.f103627d = z2;
    }

    /* JADX INFO: renamed from: b */
    public String m98330b() {
        return this.f103626c;
    }

    /* JADX INFO: renamed from: b */
    public void m98331b(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            this.f103632i.remove(str);
        } else if (this.f103632i.indexOf(str) == -1) {
            this.f103632i.add(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m98332b(String str) {
        return !TextUtils.isEmpty(str) && this.f103630g.indexOf(str) > -1;
    }

    /* JADX INFO: renamed from: c */
    public int m98333c() {
        return this.f103628e;
    }

    /* JADX INFO: renamed from: c */
    public void m98334c(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            this.f103629f.remove(str);
        } else if (this.f103629f.indexOf(str) == -1) {
            this.f103629f.add(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m98335c(String str) {
        return !TextUtils.isEmpty(str) && this.f103632i.indexOf(str) > -1;
    }

    /* JADX INFO: renamed from: d */
    public String m98336d() {
        return this.f103633j;
    }

    /* JADX INFO: renamed from: d */
    public void m98337d(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            this.f103631h.remove(str);
        } else if (this.f103631h.indexOf(str) == -1) {
            this.f103631h.add(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m98338d(String str) {
        return !TextUtils.isEmpty(str) && this.f103629f.indexOf(str) > -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public Map<String, String> m98339e() {
        return this.f103635l;
    }

    /* JADX INFO: renamed from: e */
    public boolean m98340e(String str) {
        return !TextUtils.isEmpty(str) && this.f103631h.indexOf(str) > -1;
    }

    /* JADX INFO: renamed from: f */
    public String m98341f() {
        return this.f103634k;
    }

    /* JADX INFO: renamed from: f */
    public void m98342f(String str) {
        this.f103626c = str;
    }

    /* JADX INFO: renamed from: g */
    public String m98343g() {
        return this.f103624a;
    }

    /* JADX INFO: renamed from: g */
    public void m98344g(String str) {
        this.f103633j = str;
    }

    /* JADX INFO: renamed from: h */
    public String m98345h() {
        return this.f103625b;
    }

    /* JADX INFO: renamed from: h */
    public void m98346h(String str) {
        this.f103634k = str;
    }

    /* JADX INFO: renamed from: i */
    public void m98347i(String str) {
        this.f103624a = str;
    }

    /* JADX INFO: renamed from: j */
    public void m98348j(String str) {
        this.f103625b = str;
    }

    /* JADX INFO: renamed from: j */
    public boolean m98349j() {
        return this.f103627d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("shouldRestore:");
            sb.append(this.f103627d);
            sb.append(", ");
            sb.append("displayedProduct:");
            sb.append(this.f103628e);
            sb.append(", ");
            sb.append("ISReportInit:");
            sb.append(this.f103629f);
            sb.append(", ");
            sb.append("ISInitSuccess:");
            sb.append(this.f103630g);
            sb.append(", ");
            sb.append("ISAppKey");
            sb.append(this.f103633j);
            sb.append(", ");
            sb.append("ISUserId");
            sb.append(this.f103634k);
            sb.append(", ");
            sb.append("ISExtraParams");
            sb.append(this.f103635l);
            sb.append(", ");
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        try {
            parcel.writeByte(this.f103627d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f103628e);
            parcel.writeString(this.f103624a);
            parcel.writeString(this.f103625b);
            parcel.writeString(this.f103626c);
            parcel.writeString(this.f103633j);
            parcel.writeString(this.f103634k);
            parcel.writeString(new JSONObject(this.f103635l).toString());
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
        }
    }
}
