package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.p355ac.CrashpadHelper;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8 */
/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
public class C20720i8 implements InterfaceC20300S7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147585a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20346U3 f147586b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20666g8 f147587c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20365Um<Bundle> f147588d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20828m8 f147589e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20936q8 f147590f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20390Vm<Void, String> f147591g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements InterfaceC20365Um<Bundle> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(Bundle bundle) {
            CrashpadHelper.setUpNativeUncaughtExceptionHandler(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements InterfaceC20390Vm<Void, String> {
        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public String mo130123a(Void r2) {
            return CrashpadHelper.getLibraryVersion();
        }
    }

    public C20720i8(@NonNull Context context, @NonNull C20346U3 c20346u3) {
        this(context, c20346u3, new C20119L0(), new a());
    }

    private C20720i8(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C20119L0 c20119l0, @NonNull InterfaceC20365Um<Bundle> interfaceC20365Um) {
        this(context, c20346u3, new C20666g8(context, c20119l0, C20442Y.m131616g().m131620d().m132831b()), interfaceC20365Um, new C20828m8(), new C20936q8(), new b());
    }

    @VisibleForTesting
    C20720i8(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C20666g8 c20666g8, @NonNull InterfaceC20365Um<Bundle> interfaceC20365Um, @NonNull C20828m8 c20828m8, @NonNull C20936q8 c20936q8, @NonNull InterfaceC20390Vm<Void, String> interfaceC20390Vm) {
        this.f147585a = context;
        this.f147586b = c20346u3;
        this.f147587c = c20666g8;
        this.f147588d = interfaceC20365Um;
        this.f147589e = c20828m8;
        this.f147590f = c20936q8;
        this.f147591g = interfaceC20390Vm;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo131281a() {
        return "appmetrica_native_crashes";
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: a */
    public void mo131282a(@Nullable String str) {
        this.f147590f.m132797a(str);
        CrashpadHelper.updateRuntimeConfig(this.f147590f.m132796a());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo131283a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        C20774k8 c20774k8M132170b = this.f147587c.m132170b();
        if (c20774k8M132170b != null) {
            if (TextUtils.isEmpty(c20774k8M132170b.f147870a) && c20774k8M132170b.f147873d == null) {
                return;
            }
            this.f147590f.m132797a(str3);
            String strEncodeToString = null;
            this.f147590f.m132798b(this.f147591g.mo130123a(null));
            InterfaceC20365Um<Bundle> interfaceC20365Um = this.f147588d;
            String strM132796a = this.f147590f.m132796a();
            Bundle bundle = new Bundle();
            C20828m8 c20828m8 = this.f147589e;
            C20346U3 c20346u3 = this.f147586b;
            c20828m8.getClass();
            try {
                strEncodeToString = Base64.encodeToString(new JSONObject().put("arg_cd", new JSONObject().put("arg_ak", str).put("arg_pn", c20346u3.m131438f()).put("arg_pd", c20346u3.m131439g()).put("arg_ps", c20346u3.m131440h()).put("arg_rt", CounterConfiguration.EnumC19767b.MAIN.m129866b())).toString().getBytes(), 0);
            } catch (Throwable unused) {
            }
            bundle.putString("arg_cd", strEncodeToString);
            bundle.putString("arg_rc", strM132796a);
            bundle.putString("arg_dd", str2);
            bundle.putString("arg_hp", c20774k8M132170b.f147870a);
            bundle.putBoolean("arg_i64", c20774k8M132170b.f147871b);
            bundle.putBoolean("arg_ul", c20774k8M132170b.f147872c);
            bundle.putString("arg_sn", this.f147585a.getPackageName() + "-crashpad_new_crash_socket");
            if (c20774k8M132170b.f147873d == null) {
                bundle.putBoolean("arg_ap", false);
            } else {
                bundle.putBoolean("arg_ap", true);
                Objects.requireNonNull(c20774k8M132170b.f147873d);
                bundle.putString("arg_mc", "com.yandex.metrica.impl.ac.HandlerRunner");
                bundle.putString("arg_akp", c20774k8M132170b.f147873d.f146735a);
                bundle.putString("arg_lp", c20774k8M132170b.f147873d.f146736b);
                bundle.putString("arg_dp", c20774k8M132170b.f147873d.f146737c);
            }
            interfaceC20365Um.mo130081b(bundle);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: a */
    public void mo131284a(boolean z2) {
        CrashpadHelper.logsEnabled(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: b */
    public void mo131285b() {
        CrashpadHelper.cancelSetUpNativeUncaughtExceptionHandler();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @NonNull
    /* JADX INFO: renamed from: c */
    public String mo131286c() {
        return "appmetrica-native";
    }
}
