package p000a;

import com.google.gson.annotations.SerializedName;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.OrderAmount;
import spay.sdk.domain.model.response.UserInfo;

/* JADX INFO: renamed from: a.q1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0167q1 implements InterfaceC0137n1<ListOfCardsResponseBody> {

    /* JADX INFO: renamed from: a */
    @SerializedName(JsonStorageKeyNames.SESSION_ID_KEY)
    @Nullable
    private final String f915a;

    /* JADX INFO: renamed from: b */
    @SerializedName("userInfo")
    @Nullable
    private final C0166q0 f916b;

    /* JADX INFO: renamed from: c */
    @SerializedName("orderAmount")
    @Nullable
    private final C0118l2 f917c;

    /* JADX INFO: renamed from: d */
    @SerializedName("paymentToolInfo")
    @Nullable
    private final List<C0077h1> f918d;

    /* JADX INFO: renamed from: e */
    @SerializedName("merchantName")
    @Nullable
    private final String f919e;

    /* JADX INFO: renamed from: f */
    @SerializedName("logoUrl")
    @Nullable
    private final String f920f;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: a */
    public final Object mo18a() {
        String str = this.f915a;
        if (str == null) {
            throw new C0177r1(JsonStorageKeyNames.SESSION_ID_KEY);
        }
        C0166q0 c0166q0 = this.f916b;
        if (c0166q0 == null) {
            throw new C0177r1("userInfoDto");
        }
        UserInfo userInfoMo18a = c0166q0.mo18a();
        C0118l2 c0118l2 = this.f917c;
        ArrayList arrayList = null;
        OrderAmount orderAmountMo18a = c0118l2 != null ? c0118l2.mo18a() : null;
        List<C0077h1> list = this.f918d;
        if (list != null) {
            Intrinsics.m151744j(list, "<this>");
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0077h1) it.next()).mo18a());
            }
        }
        return new ListOfCardsResponseBody(str, userInfoMo18a, orderAmountMo18a, arrayList, this.f919e, this.f920f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0167q1)) {
            return false;
        }
        C0167q1 c0167q1 = (C0167q1) obj;
        return Intrinsics.m151739e(this.f915a, c0167q1.f915a) && Intrinsics.m151739e(this.f916b, c0167q1.f916b) && Intrinsics.m151739e(this.f917c, c0167q1.f917c) && Intrinsics.m151739e(this.f918d, c0167q1.f918d) && Intrinsics.m151739e(this.f919e, c0167q1.f919e) && Intrinsics.m151739e(this.f920f, c0167q1.f920f);
    }

    public final int hashCode() {
        String str = this.f915a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0166q0 c0166q0 = this.f916b;
        int iHashCode2 = (iHashCode + (c0166q0 == null ? 0 : c0166q0.hashCode())) * 31;
        C0118l2 c0118l2 = this.f917c;
        int iHashCode3 = (iHashCode2 + (c0118l2 == null ? 0 : c0118l2.hashCode())) * 31;
        List<C0077h1> list = this.f918d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.f919e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f920f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListOfCardsResponseBodyDto(sessionId=");
        sb.append(this.f915a);
        sb.append(", userInfoDto=");
        sb.append(this.f916b);
        sb.append(", orderAmountDto=");
        sb.append(this.f917c);
        sb.append(", paymentToolInfoDto=");
        sb.append(this.f918d);
        sb.append(", merchantName=");
        sb.append(this.f919e);
        sb.append(", merchantLogoUrl=");
        return C0245y.m153a(sb, this.f920f, ')');
    }
}
