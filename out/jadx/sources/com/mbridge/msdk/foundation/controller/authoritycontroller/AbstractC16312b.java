package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.SharedPreferencesOnSharedPreferenceChangeListenerC16317e;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.OnCompletionListener;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.b */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC16312b {

    /* JADX INFO: renamed from: c */
    private static boolean f122732c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f122733d = true;

    /* JADX INFO: renamed from: b */
    protected AuthorityInfoBean f122735b;

    /* JADX INFO: renamed from: g */
    private SharedPreferencesOnSharedPreferenceChangeListenerC16317e f122738g;

    /* JADX INFO: renamed from: a */
    public ArrayList<String> f122734a = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private int f122736e = 3;

    /* JADX INFO: renamed from: f */
    private String f122737f = "";

    protected AbstractC16312b() {
        m112016c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m112000a(Context context) {
        try {
            if (this.f122738g == null) {
                SharedPreferencesOnSharedPreferenceChangeListenerC16317e sharedPreferencesOnSharedPreferenceChangeListenerC16317e = new SharedPreferencesOnSharedPreferenceChangeListenerC16317e(context);
                this.f122738g = sharedPreferencesOnSharedPreferenceChangeListenerC16317e;
                sharedPreferencesOnSharedPreferenceChangeListenerC16317e.m112048a(new SharedPreferencesOnSharedPreferenceChangeListenerC16317e.a() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.b.2
                    @Override // com.mbridge.msdk.foundation.controller.SharedPreferencesOnSharedPreferenceChangeListenerC16317e.a
                    /* JADX INFO: renamed from: a */
                    public final void mo112023a() {
                        AbstractC16312b.this.m112009j();
                    }
                });
            }
            m112009j();
        } catch (Throwable th) {
            C16489af.m112967b("SDKAuthorityController", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112003a(boolean z2) {
        f122732c = z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m112004a() {
        return f122732c;
    }

    /* JADX INFO: renamed from: b */
    public static void m112005b(boolean z2) {
        f122733d = z2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m112006b() {
        return f122733d;
    }

    /* JADX INFO: renamed from: c */
    private void m112007c(int i3) {
        this.f122736e = i3 != 1 ? 2 : 1;
    }

    /* JADX INFO: renamed from: c */
    private void m112008c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f122737f = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public void m112009j() {
        boolean zM112049b = this.f122738g.m112049b();
        m112008c(this.f122738g.m112047a());
        m112007c(zM112049b ? 1 : 2);
        this.f122735b.authDeviceIdStatus(zM112049b ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    protected final int m112010a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String strM111880a = C16303a.m111877a().m111880a(str);
                if (TextUtils.isEmpty(strM111880a)) {
                    return 0;
                }
                return Integer.parseInt(strM111880a);
            }
        } catch (Exception e3) {
            C16489af.m112967b("SDKAuthorityController", e3.getMessage());
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m112011a(int i3) {
        if (this.f122735b != null) {
            m112007c(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112012a(final Context context, final OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.authoritycontroller.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC16312b.this.m112000a(context);
                    onCompletionListener.onCompletion();
                }
            });
        } else {
            m112000a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112013a(String str, int i3) {
        if (this.f122735b != null) {
            if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                this.f122735b.authGenDataStatus(i3);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                this.f122735b.authDeviceIdStatus(i3);
                return;
            }
            if (str.equals(MBridgeConstans.AUTHORITY_ALL_INFO)) {
                this.f122735b.m111999a(i3);
            } else if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
                this.f122735b.authSerialIdStatus(i3);
            } else if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
                this.f122735b.authOther(i3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract int mo112014b(String str);

    /* JADX INFO: renamed from: b */
    public final void m112015b(int i3) {
        C16303a.m111877a().m111884b(MBridgeConstans.AUTHORITY_DNT, i3);
    }

    /* JADX INFO: renamed from: c */
    protected final void m112016c() {
        this.f122735b = new AuthorityInfoBean();
        try {
            if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_GENERAL_DATA).equals("")) {
                this.f122735b.authGenDataStatus(1);
            }
            if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_DEVICE_ID).equals("")) {
                this.f122735b.authDeviceIdStatus(1);
            }
            if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_SERIAL_ID).equals("")) {
                this.f122735b.authSerialIdStatus(1);
            }
            if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_OTHER).equals("")) {
                this.f122735b.authOther(1);
            }
            this.f122734a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);
            this.f122734a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);
            this.f122734a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);
            this.f122734a.add(MBridgeConstans.AUTHORITY_OTHER);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final AuthorityInfoBean m112017d() {
        AuthorityInfoBean authorityInfoBean = this.f122735b;
        if (authorityInfoBean != null) {
            return authorityInfoBean;
        }
        AuthorityInfoBean authorityInfoBean2 = new AuthorityInfoBean();
        authorityInfoBean2.m111999a(1);
        return authorityInfoBean2;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m112018e() {
        int i3 = this.f122736e;
        return i3 == 1 || i3 == 3;
    }

    /* JADX INFO: renamed from: f */
    public final int m112019f() {
        return C16303a.m111877a().m111879a(MBridgeConstans.AUTHORITY_COPPA, 0);
    }

    /* JADX INFO: renamed from: g */
    public final int m112020g() {
        return this.f122736e;
    }

    /* JADX INFO: renamed from: h */
    public final String m112021h() {
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < this.f122734a.size(); i3++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("keyname", String.valueOf(this.f122734a.get(i3)));
                jSONObject.put("client_status", m112010a(this.f122734a.get(i3)));
                jSONObject.put("server_status", mo112014b(this.f122734a.get(i3)));
                jSONArray.put(jSONObject);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: i */
    public final String m112022i() {
        return this.f122737f;
    }
}
