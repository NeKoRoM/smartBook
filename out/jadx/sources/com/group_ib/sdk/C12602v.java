package com.group_ib.sdk;

import android.app.Activity;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.v */
/* JADX INFO: loaded from: classes10.dex */
public final class C12602v extends C12570n {

    /* JADX INFO: renamed from: com.group_ib.sdk.v$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a implements C12570n.a {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ boolean f94463e = true;

        /* JADX INFO: renamed from: a */
        public Fragment f94464a;

        /* JADX INFO: renamed from: b */
        public int f94465b = -1;

        /* JADX INFO: renamed from: c */
        public String f94466c = null;

        /* JADX INFO: renamed from: d */
        public String f94467d = null;

        public a(Fragment fragment) {
            this.f94464a = fragment;
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: a */
        public final JSONObject mo89077a(int i3) {
            JSONObject jSONObject = new JSONObject();
            try {
                String str = this.f94467d;
                if (str != null) {
                    jSONObject.put("class", str);
                }
                String str2 = this.f94466c;
                if (str2 != null) {
                    jSONObject.put("name", str2);
                    return jSONObject;
                }
                int i4 = this.f94465b;
                if (i4 == -1) {
                    return jSONObject;
                }
                jSONObject.put("id", i4);
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: a */
        public final void mo89078a() {
            Fragment fragment = this.f94464a;
            if (fragment != null) {
                int id = fragment.getId();
                this.f94465b = id;
                if (id != -1) {
                    char[] cArr = C12548i0.f94288a;
                    if ((id >>> 24) != 0) {
                        try {
                            this.f94466c = this.f94464a.getResources().getResourceEntryName(this.f94465b);
                        } catch (Exception unused) {
                        }
                    }
                }
                String name = this.f94464a.getClass().getName();
                this.f94467d = name;
                if (name.lastIndexOf(".") > 0) {
                    String str = this.f94467d;
                    this.f94467d = str.substring(str.lastIndexOf(".") + 1);
                }
                this.f94464a = null;
            }
        }

        @Override // com.group_ib.sdk.C12570n.a
        /* JADX INFO: renamed from: b */
        public final int mo89079b() {
            if (f94463e || this.f94464a == null) {
                return this.f94465b;
            }
            throw new AssertionError();
        }

        @Override // com.group_ib.sdk.C12570n.a
        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f94465b == this.f94465b && this.f94467d.equals(aVar.f94467d);
        }
    }

    public C12602v(Activity activity, MotionEvent motionEvent) {
        HashMap map;
        List listM30943B0;
        super(activity);
        if (!(activity instanceof FragmentActivity) || (listM30943B0 = ((FragmentActivity) activity).getSupportFragmentManager().m30943B0()) == null || listM30943B0.isEmpty()) {
            map = null;
        } else {
            map = new HashMap();
            m89164e(listM30943B0, map);
        }
        m89075b(activity, motionEvent, map);
    }

    public C12602v(FragmentActivity fragmentActivity, Fragment fragment) {
        super(fragmentActivity);
        while (fragment != null) {
            m89076c(new a(fragment));
            fragment = fragment.getParentFragment();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m89164e(List list, HashMap map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment.isVisible() && fragment.isResumed() && fragment.getUserVisibleHint()) {
                if (fragment.getView() != null) {
                    map.put(fragment.getView(), new a(fragment));
                }
                m89164e(fragment.getChildFragmentManager().m30943B0(), map);
            }
        }
    }
}
