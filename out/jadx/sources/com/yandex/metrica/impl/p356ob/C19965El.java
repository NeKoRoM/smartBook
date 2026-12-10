package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C12918ad;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.El */
/* JADX INFO: loaded from: classes14.dex */
public class C19965El extends C20414Wl {

    /* JADX INFO: renamed from: h */
    @NonNull
    public String f145094h;

    /* JADX INFO: renamed from: i */
    public final int f145095i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public Integer f145096j;

    /* JADX INFO: renamed from: k */
    public final boolean f145097k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final b f145098l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final Float f145099m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public final Float f145100n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public final Float f145101o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public final String f145102p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public final Boolean f145103q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public final Boolean f145104r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public Integer f145105s;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.El$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f145106a;

        static {
            int[] iArr = new int[TextUtils.TruncateAt.values().length];
            f145106a = iArr;
            try {
                iArr[TextUtils.TruncateAt.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f145106a[TextUtils.TruncateAt.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f145106a[TextUtils.TruncateAt.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f145106a[TextUtils.TruncateAt.MARQUEE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.El$b */
    /* JADX INFO: loaded from: classes8.dex */
    enum b {
        START("START"),
        END("END"),
        MIDDLE("MIDDLE"),
        MARQUEE("MARQUEE"),
        NONE("NONE"),
        UNKNOWN("UNKNOWN");


        /* JADX INFO: renamed from: a */
        @NonNull
        final String f145114a;

        b(String str) {
            this.f145114a = str;
        }
    }

    C19965El(@NonNull String str, @NonNull String str2, @Nullable C20414Wl.b bVar, int i3, boolean z2, @NonNull C20414Wl.a aVar, @NonNull String str3, @Nullable Float f3, @Nullable Float f4, @Nullable Float f5, @Nullable String str4, @Nullable Boolean bool, @Nullable Boolean bool2, boolean z3, int i4, @NonNull b bVar2) {
        super(str, str2, null, i3, z2, C20414Wl.c.VIEW, aVar);
        this.f145094h = str3;
        this.f145095i = i4;
        this.f145098l = bVar2;
        this.f145097k = z3;
        this.f145099m = f3;
        this.f145100n = f4;
        this.f145101o = f5;
        this.f145102p = str4;
        this.f145103q = bool;
        this.f145104r = bool2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private JSONObject m130221a(@NonNull C20115Kl c20115Kl, @NonNull String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (c20115Kl.f145550a) {
                jSONObject.putOpt("sp", this.f145099m).putOpt(C12918ad.f95476o0, this.f145100n).putOpt("ss", this.f145101o);
            }
            if (c20115Kl.f145551b) {
                jSONObject.put("rts", this.f145105s);
            }
            if (c20115Kl.f145553d) {
                jSONObject.putOpt("c", this.f145102p).putOpt("ib", this.f145103q).putOpt("ii", this.f145104r);
            }
            if (c20115Kl.f145552c) {
                jSONObject.put("vtl", this.f145095i).put("iv", this.f145097k).put("tst", this.f145098l.f145114a);
            }
            Integer num = this.f145096j;
            int iIntValue = num != null ? num.intValue() : this.f145094h.length();
            if (c20115Kl.f145556g) {
                jSONObject.put("tl", str.length()).put("otl", iIntValue);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    @Nullable
    /* JADX INFO: renamed from: a */
    C20414Wl.b mo130222a(@NonNull C20542bl c20542bl) {
        C20414Wl.b bVar = this.f146667c;
        return bVar == null ? c20542bl.m131870a(this.f145094h) : bVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    @Nullable
    /* JADX INFO: renamed from: a */
    JSONArray mo130223a(@NonNull C20115Kl c20115Kl) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            String strSubstring = this.f145094h;
            if (strSubstring.length() > c20115Kl.f145561l) {
                this.f145096j = Integer.valueOf(this.f145094h.length());
                strSubstring = this.f145094h.substring(0, c20115Kl.f145561l);
            }
            jSONObject.put("t", "TEXT");
            jSONObject.put("vl", strSubstring);
            jSONObject.put("i", m130221a(c20115Kl, strSubstring));
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    /* JADX INFO: renamed from: a */
    boolean mo130224a() {
        return true;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    public String toString() {
        return "TextViewElement{mText='" + this.f145094h + "', mVisibleTextLength=" + this.f145095i + ", mOriginalTextLength=" + this.f145096j + ", mIsVisible=" + this.f145097k + ", mTextShorteningType=" + this.f145098l + ", mSizePx=" + this.f145099m + ", mSizeDp=" + this.f145100n + ", mSizeSp=" + this.f145101o + ", mColor='" + this.f145102p + "', mIsBold=" + this.f145103q + ", mIsItalic=" + this.f145104r + ", mRelativeTextSize=" + this.f145105s + ", mClassName='" + this.f146665a + "', mId='" + this.f146666b + "', mParseFilterReason=" + this.f146667c + ", mDepth=" + this.f146668d + ", mListItem=" + this.f146669e + ", mViewType=" + this.f146670f + ", mClassType=" + this.f146671g + '}';
    }
}
