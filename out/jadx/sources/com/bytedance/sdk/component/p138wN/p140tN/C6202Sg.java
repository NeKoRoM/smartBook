package com.bytedance.sdk.component.p138wN.p140tN;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.p138wN.InterfaceC6189EH;
import com.bytedance.sdk.component.p138wN.InterfaceC6190GA;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.p138wN.InterfaceC6200qO;
import com.bytedance.sdk.component.p138wN.InterfaceC6201tN;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6216tN;
import com.bytedance.sdk.openadsdk.ats.ATS;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.Sg */
/* JADX INFO: loaded from: classes11.dex */
@ATS(single = true, value = {"img_service"})
public class C6202Sg implements InterfaceC6189EH {
    private volatile C6217vc YFl;

    private C6202Sg() {
    }

    /* JADX INFO: renamed from: Sg */
    private void m57740Sg(Context context, InterfaceC6190GA interfaceC6190GA) {
        if (this.YFl != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (interfaceC6190GA == null) {
            interfaceC6190GA = C6218wN.YFl(context);
        }
        this.YFl = new C6217vc(context, interfaceC6190GA);
    }

    public static InterfaceC6189EH YFl(Context context, InterfaceC6190GA interfaceC6190GA) {
        C6202Sg c6202Sg = new C6202Sg();
        c6202Sg.m57740Sg(context, interfaceC6190GA);
        return c6202Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6189EH
    public InterfaceC6199nc YFl(String str) {
        return new C6214tN.Sg(this.YFl).m57792tN(str);
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6189EH
    public InputStream YFl(String str, String str2) {
        if (this.YFl != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = C6216tN.YFl(str);
            }
            Collection<InterfaceC6200qO> collectionM57799Sg = this.YFl.m57799Sg();
            if (collectionM57799Sg != null) {
                Iterator<InterfaceC6200qO> it = collectionM57799Sg.iterator();
                while (it.hasNext()) {
                    byte[] bArrYFl = it.next().YFl(str2);
                    if (bArrYFl != null) {
                        return new ByteArrayInputStream(bArrYFl);
                    }
                }
            }
            Collection<InterfaceC6201tN> collectionM57801tN = this.YFl.m57801tN();
            if (collectionM57801tN != null) {
                Iterator<InterfaceC6201tN> it2 = collectionM57801tN.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamYFl = it2.next().YFl(str2);
                    if (inputStreamYFl != null) {
                        return inputStreamYFl;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6189EH
    public boolean YFl(String str, String str2, String str3) {
        if (this.YFl == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = C6216tN.YFl(str);
        }
        InterfaceC6201tN interfaceC6201tNYFl = this.YFl.YFl(str3);
        if (interfaceC6201tNYFl != null) {
            return interfaceC6201tNYFl.mo57729Sg(str2);
        }
        return false;
    }
}
