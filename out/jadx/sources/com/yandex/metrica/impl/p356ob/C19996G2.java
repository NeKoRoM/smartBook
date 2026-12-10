package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C13474fc;
import com.json.InterfaceC13347c3;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2 */
/* JADX INFO: loaded from: classes12.dex */
public class C19996G2 extends AbstractC20245Q1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20053I9 f145199a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f145200b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20027H8 f145201c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends SparseArray<AbstractC20245Q1.a> {
        a() {
            put(29, new j(C19996G2.this.f145200b));
            put(39, new k());
            put(47, new l(C19996G2.this.f145199a));
            put(60, new m(C19996G2.this.f145199a));
            put(62, new n());
            put(66, new o());
            put(67, new g(InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b), new C20078J9(C20254Qa.m130989a(C19996G2.this.f145200b).m131012q(), C19996G2.this.f145200b.getPackageName())));
            put(68, new u());
            put(72, new f(InterfaceC20154Ma.b.m130784b(C20726ie.class).mo130782b(C19996G2.this.f145200b), InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b)));
            put(82, new h(InterfaceC20154Ma.b.m130784b(C20726ie.class).mo130782b(C19996G2.this.f145200b), InterfaceC20154Ma.b.m130783a(C20507ae.class).mo130782b(C19996G2.this.f145200b)));
            put(87, new i(InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b)));
            put(92, new c(InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b)));
            put(93, new e(C19996G2.this.f145200b, InterfaceC20154Ma.b.m130783a(C20133Le.class).mo130782b(C19996G2.this.f145200b), InterfaceC20154Ma.b.m130783a(C19883Be.class).mo130782b(C19996G2.this.f145200b)));
            put(94, new p(C19996G2.this.f145200b, InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b)));
            put(98, new t(C19996G2.this.f145199a));
            put(100, new b(new C20078J9(C20254Qa.m130989a(C19996G2.this.f145200b).m131012q(), C19996G2.this.f145200b.getPackageName())));
            put(101, new q(C19996G2.this.f145199a, InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(C19996G2.this.f145200b)));
            put(102, new r(InterfaceC20154Ma.b.m130783a(C19883Be.class).mo130782b(C19996G2.this.f145200b)));
            put(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, new d(InterfaceC20154Ma.b.m130783a(C21011t2.class).mo130782b(C19996G2.this.f145200b), InterfaceC20154Ma.b.m130783a(C20222P3.class).mo130782b(C19996G2.this.f145200b), C19996G2.this.f145199a));
            put(104, new s(C20254Qa.m130989a(C19996G2.this.f145200b).m131010o()));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$b */
    /* JADX INFO: loaded from: classes13.dex */
    static class b implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C20078J9 f145203a;

        public b(@NonNull C20078J9 c20078j9) {
            this.f145203a = c20078j9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f145203a.m130602e();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$c */
    /* JADX INFO: loaded from: classes2.dex */
    static class c implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145204a;

        c(@NonNull C20253Q9 c20253q9) {
            this.f145204a = c20253q9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20286Ri c20286Ri = (C20286Ri) this.f145204a.m130988b();
            this.f145204a.m130987a(c20286Ri.m131197a(c20286Ri.f146183s).m131247h(c20286Ri.f146181q).m131228a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$d */
    /* JADX INFO: loaded from: classes14.dex */
    static class d implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145205a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20253Q9 f145206b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C20053I9 f145207c;

        public d(@NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10, @NonNull C20053I9 c20053i9) {
            this.f145205a = c20253q9;
            this.f145206b = c20253q10;
            this.f145207c = c20053i9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C21011t2 c21011t2 = (C21011t2) this.f145205a.m130988b();
            this.f145205a.m130986a();
            if (c21011t2.f148751b) {
                if (!C20345U2.m131424b(c21011t2.f148750a)) {
                    C20222P3.a aVar = new C20222P3.a(c21011t2.f148750a, EnumC19944E0.SATELLITE);
                    this.f145206b.m130987a(new C20222P3(aVar, Collections.singletonList(aVar)));
                }
                this.f145207c.m130502g();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$e */
    /* JADX INFO: loaded from: classes4.dex */
    static class e implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20033He f145208a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20253Q9 f145209b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C20253Q9 f145210c;

        e(@NonNull Context context, @NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10) {
            this(c20253q9, c20253q10, new C20033He(context));
        }

        @VisibleForTesting
        e(@NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10, @NonNull C20033He c20033He) {
            this.f145209b = c20253q9;
            this.f145210c = c20253q10;
            this.f145208a = c20033He;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20133Le c20133LeInvoke;
            C20133Le c20133Le = (C20133Le) this.f145209b.m130988b();
            ArrayList arrayList = new ArrayList();
            EnumC19944E0 enumC19944E0 = c20133Le.f145600e;
            if (enumC19944E0 != EnumC19944E0.UNDEFINED) {
                arrayList.add(new C19883Be.a(c20133Le.f145596a, c20133Le.f145597b, enumC19944E0));
            }
            if (c20133Le.f145600e == EnumC19944E0.RETAIL && (c20133LeInvoke = this.f145208a.invoke()) != null) {
                arrayList.add(new C19883Be.a(c20133LeInvoke.f145596a, c20133LeInvoke.f145597b, c20133LeInvoke.f145600e));
            }
            this.f145210c.m130987a(new C19883Be(c20133Le, arrayList));
            this.f145209b.m130986a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$f */
    /* JADX INFO: loaded from: classes7.dex */
    static class f implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145211a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20253Q9 f145212b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C20119L0 f145213c;

        public f(@NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10) {
            this(c20253q9, c20253q10, new C20119L0());
        }

        @VisibleForTesting
        f(@NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10, @NonNull C20119L0 c20119l0) {
            this.f145211a = c20253q9;
            this.f145212b = c20253q10;
            this.f145213c = c20119l0;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(@NonNull Context context) {
            JSONObject jSONObject;
            String strOptString;
            C19902C8 c19902c8M131006h = C20254Qa.m130989a(context).m131006h();
            List<C20726ie> listM130133b = c19902c8M131006h.m130133b();
            if (listM130133b != null) {
                this.f145211a.m130987a(listM130133b);
                c19902c8M131006h.m130132a();
            }
            C20286Ri c20286Ri = (C20286Ri) this.f145212b.m130988b();
            C20286Ri.b bVarM131197a = c20286Ri.m131197a(c20286Ri.f146183s);
            String strOptString2 = null;
            try {
                jSONObject = new JSONObject(C20368V0.m131466a(this.f145213c.m130678b(context.getFilesDir(), "credentials.dat")));
            } catch (Throwable unused) {
                jSONObject = null;
            }
            if (jSONObject == null && C20345U2.m131417a(21)) {
                try {
                    jSONObject = new JSONObject(C20368V0.m131466a(this.f145213c.m130678b(context.getNoBackupFilesDir(), "credentials.dat")));
                } catch (Throwable unused2) {
                }
            }
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("device_id", null);
                strOptString = jSONObject.optString("device_id_hash", null);
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                bVarM131197a.m131236c(strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                bVarM131197a.m131241e(strOptString);
            }
            bVarM131197a.m131233b(true);
            this.f145212b.m130987a(bVarM131197a.m131228a());
            context.getSharedPreferences("com.yandex.metrica.configuration", 0).edit().clear().apply();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$g */
    /* JADX INFO: loaded from: classes8.dex */
    static class g implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private C20253Q9 f145214a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private C20078J9 f145215b;

        public g(@NonNull C20253Q9 c20253q9, @NonNull C20078J9 c20078j9) {
            this.f145214a = c20253q9;
            this.f145215b = c20078j9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f145214a.m130987a(this.f145215b.m130603f());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$h */
    /* JADX INFO: loaded from: classes11.dex */
    static class h implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145216a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20253Q9 f145217b;

        h(@NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10) {
            this.f145216a = c20253q9;
            this.f145217b = c20253q10;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f145217b.m130987a(new C20507ae(new ArrayList((Collection) this.f145216a.m130988b()), null, new ArrayList()));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$i */
    /* JADX INFO: loaded from: classes2.dex */
    static class i implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145218a;

        i(@NonNull C20253Q9 c20253q9) {
            this.f145218a = c20253q9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20253Q9 c20253q9 = this.f145218a;
            C20286Ri c20286Ri = (C20286Ri) c20253q9.m130988b();
            c20253q9.m130987a(c20286Ri.m131197a(c20286Ri.f146183s).m131233b(true).m131228a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$j */
    /* JADX INFO: loaded from: classes13.dex */
    static class j implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private C21104we f145219a;

        /* JADX INFO: renamed from: b */
        private C20078J9 f145220b;

        j(@NonNull Context context) {
            this.f145219a = new C21104we(context);
            this.f145220b = new C20078J9(C20254Qa.m130989a(context).m131011p(), context.getPackageName());
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            String strM133330b = this.f145219a.m133330b((String) null);
            if (TextUtils.isEmpty(strM133330b)) {
                return;
            }
            this.f145220b.m130606h(strM133330b).m130433c();
            C21104we.m133328b(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$k */
    /* JADX INFO: loaded from: classes8.dex */
    static class k implements AbstractC20245Q1.a {
        k() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C21023te c21023te = new C21023te(context, context.getPackageName());
            SharedPreferences sharedPreferencesM132246a = C20711i.m132246a(context, "_boundentrypreferences");
            C21158ye c21158ye = C21023te.f148787H;
            String string = sharedPreferencesM132246a.getString(c21158ye.m133435b(), null);
            C21158ye c21158ye2 = C21023te.f148788I;
            long j3 = sharedPreferencesM132246a.getLong(c21158ye2.m133435b(), -1L);
            if (string == null || j3 == -1) {
                return;
            }
            c21023te.m133045a(new C19843A.a(string, j3)).m132884b();
            sharedPreferencesM132246a.edit().remove(c21158ye.m133435b()).remove(c21158ye2.m133435b()).apply();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$l */
    /* JADX INFO: loaded from: classes3.dex */
    static class l implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20053I9 f145221a;

        l(@NonNull C20053I9 c20053i9) {
            this.f145221a = c20053i9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20053I9 c20053i9 = this.f145221a;
            C21131xe c21131xe = new C21131xe(context, null);
            if (c21131xe.m133378f()) {
                c20053i9.m130497d(true);
                c21131xe.m133379g();
            }
            C20053I9 c20053i10 = this.f145221a;
            C21077ve c21077ve = new C21077ve(context, context.getPackageName());
            long jM133169a = c21077ve.m133169a(0);
            if (jM133169a != 0) {
                c20053i10.m130512l(jM133169a);
            }
            c21077ve.m133170f();
            new C21023te(context, new C20932q4(context.getPackageName(), null).m131879b()).m133059i().m132884b();
            this.f145221a.m130433c();
            C20888oe c20888oe = new C20888oe(context);
            c20888oe.m132732a();
            c20888oe.m132733b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$m */
    static class m implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20053I9 f145222a;

        m(@NonNull C20053I9 c20053i9) {
            this.f145222a = c20053i9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            boolean z2 = new C20078J9(C20254Qa.m130989a(context).m131012q(), context.getPackageName()).m130603f().f146187w > 0;
            boolean z3 = this.f145222a.m130488b(-1) > 0;
            if (z2 || z3) {
                this.f145222a.m130495c(false).m130433c();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$n */
    /* JADX INFO: loaded from: classes9.dex */
    static class n implements AbstractC20245Q1.a {
        n() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20078J9 c20078j9 = new C20078J9(C20254Qa.m130989a(context).m131012q(), context.getPackageName());
            String strM130605g = c20078j9.m130605g(null);
            if (strM130605g != null) {
                c20078j9.m130601b(Collections.singletonList(strM130605g));
            }
            String strM130604f = c20078j9.m130604f(null);
            if (strM130604f != null) {
                c20078j9.m130598a(Collections.singletonList(strM130604f));
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$o */
    /* JADX INFO: loaded from: classes13.dex */
    static class o implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20119L0 f145223a;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$o$a */
        /* JADX INFO: loaded from: classes11.dex */
        static class a implements FilenameFilter {

            /* JADX INFO: renamed from: a */
            final Iterable<FilenameFilter> f145224a;

            a(Iterable<FilenameFilter> iterable) {
                this.f145224a = iterable;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                Iterator<FilenameFilter> it = this.f145224a.iterator();
                while (it.hasNext()) {
                    if (it.next().accept(file, str)) {
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$o$b */
        /* JADX INFO: loaded from: classes11.dex */
        static class b implements FilenameFilter {

            /* JADX INFO: renamed from: a */
            private final FilenameFilter f145225a;

            b(FilenameFilter filenameFilter) {
                this.f145225a = filenameFilter;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                if (!str.startsWith("db_metrica_")) {
                    return false;
                }
                try {
                    FilenameFilter filenameFilter = this.f145225a;
                    if (str.endsWith("-journal")) {
                        str = str.replace("-journal", "");
                    }
                    return filenameFilter.accept(file, str);
                } catch (Throwable unused) {
                    return false;
                }
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$o$c */
        /* JADX INFO: loaded from: classes14.dex */
        static class c implements FilenameFilter {
            c() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.endsWith("null");
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$o$d */
        /* JADX INFO: loaded from: classes2.dex */
        static class d implements FilenameFilter {

            /* JADX INFO: renamed from: a */
            private final String f145226a;

            d(@NonNull String str) {
                this.f145226a = str;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return !str.contains(this.f145226a);
            }
        }

        o() {
            this(new C20119L0());
        }

        @VisibleForTesting
        o(@NonNull C20119L0 c20119l0) {
            this.f145223a = c20119l0;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            for (File file : m130331b(context) == null ? new File[0] : m130331b(context).listFiles(new a(Arrays.asList(new b(new d(context.getPackageName())), new b(new c()))))) {
                try {
                    if (!file.delete()) {
                        ((C20186Nh) C20211Oh.m130885a()).reportEvent("Can not delete file", new JSONObject().put(C13474fc.c.f100190b, file.getName()).toString());
                    }
                } catch (Throwable th) {
                    ((C20186Nh) C20211Oh.m130885a()).reportError("Can not delete file", th);
                }
            }
            new C20078J9(C20254Qa.m130989a(context).m131012q(), context.getPackageName()).m130436e(new C21158ye("LAST_STARTUP_CLIDS_SAVE_TIME", null).m133433a()).m130433c();
        }

        @Nullable
        @VisibleForTesting
        /* JADX INFO: renamed from: b */
        File m130331b(@NonNull Context context) {
            if (C20345U2.m131417a(21)) {
                return context.getNoBackupFilesDir();
            }
            File filesDir = context.getFilesDir();
            if (filesDir != null) {
                return this.f145223a.m130678b(filesDir.getParentFile(), "databases");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$p */
    /* JADX INFO: loaded from: classes2.dex */
    static class p implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145227a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C19963Ej f145228b;

        public p(@NonNull Context context, @NonNull C20253Q9 c20253q9) {
            this(c20253q9, C19988Fj.m130316a(context).m130318b(context, new C20088Jj(new C20262Qi.b(context))));
        }

        @VisibleForTesting
        public p(@NonNull C20253Q9 c20253q9, @NonNull C19963Ej c19963Ej) {
            this.f145227a = c20253q9;
            this.f145228b = c19963Ej;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            String str = this.f145228b.m130220a().f147420a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C20286Ri c20286Ri = (C20286Ri) this.f145227a.m130988b();
            if (str.equals(c20286Ri.f146165a)) {
                return;
            }
            this.f145227a.m130987a(c20286Ri.m131197a(c20286Ri.f146183s).m131254l(str).m131228a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$q */
    /* JADX INFO: loaded from: classes4.dex */
    static class q implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20053I9 f145229a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20253Q9 f145230b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C20027H8 f145231c;

        /* JADX INFO: renamed from: d */
        @NonNull
        private final String f145232d;

        /* JADX INFO: renamed from: e */
        @NonNull
        private final String f145233e;

        /* JADX INFO: renamed from: f */
        @NonNull
        private final String f145234f;

        /* JADX INFO: renamed from: g */
        @NonNull
        private final String f145235g;

        /* JADX INFO: renamed from: h */
        @NonNull
        private final String f145236h;

        public q(@NonNull C20053I9 c20053i9, @NonNull C20253Q9 c20253q9) {
            this(c20053i9, c20253q9, C20219P0.m130902i().m130928y().m130646a());
        }

        @VisibleForTesting
        q(@NonNull C20053I9 c20053i9, @NonNull C20253Q9 c20253q9, @NonNull C20027H8 c20027h8) {
            this.f145232d = new C21158ye("REFERRER_FROM_PLAY_SERVICES").m133433a();
            this.f145233e = new C21158ye("REFERRER_CHECKED").m133433a();
            this.f145234f = new C21158ye("L_ID").m133433a();
            this.f145235g = new C21158ye("LBS_ID").m133433a();
            this.f145236h = new C21158ye("L_REQ_NUM").m133433a();
            this.f145229a = c20053i9;
            this.f145230b = c20253q9;
            this.f145231c = c20027h8;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20286Ri c20286Ri = (C20286Ri) this.f145230b.m130988b();
            C21050ue c21050ue = new C21050ue(context);
            int iM133113f = c21050ue.m133113f();
            if (iM133113f == -1) {
                iM133113f = this.f145229a.m130480a(-1);
            }
            this.f145231c.m130412a(c20286Ri.f146166b, c20286Ri.f146168d, this.f145229a.m130423a(this.f145232d, (String) null), this.f145229a.m130431b(this.f145233e) ? Boolean.valueOf(this.f145229a.m130425a(this.f145233e, false)) : null, this.f145229a.m130431b(this.f145234f) ? Long.valueOf(this.f145229a.m130422a(this.f145234f, -1L)) : null, this.f145229a.m130431b(this.f145235g) ? Long.valueOf(this.f145229a.m130422a(this.f145235g, -1L)) : null, this.f145229a.m130431b(this.f145236h) ? Long.valueOf(this.f145229a.m130422a(this.f145236h, -1L)) : null, iM133113f == -1 ? null : Integer.valueOf(iM133113f));
            this.f145229a.m130506i().m130436e(this.f145232d).m130436e(this.f145233e).m130436e(this.f145234f).m130436e(this.f145235g).m130436e(this.f145236h).m130433c();
            c21050ue.m133115h().m132884b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$r */
    /* JADX INFO: loaded from: classes14.dex */
    static class r implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20253Q9 f145237a;

        public r(@NonNull C20253Q9 c20253q9) {
            this.f145237a = c20253q9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C19883Be c19883Be = (C19883Be) this.f145237a.m130988b();
            ArrayList arrayList = new ArrayList();
            C19883Be.a aVar = null;
            for (C19883Be.a aVar2 : c19883Be.f144889b) {
                if (aVar2.f144892c != EnumC19944E0.APP) {
                    arrayList.add(aVar2);
                } else if (aVar == null) {
                    arrayList.add(aVar2);
                    aVar = aVar2;
                }
            }
            this.f145237a.m130987a(new C19883Be(c19883Be.f144888a, arrayList));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$s */
    /* JADX INFO: loaded from: classes11.dex */
    static class s implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final InterfaceC21152y8 f145238a;

        public s(@NonNull InterfaceC21152y8 interfaceC21152y8) {
            this.f145238a = interfaceC21152y8;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f145238a.mo130872b("notification_cache_state");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$t */
    /* JADX INFO: loaded from: classes8.dex */
    static class t implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C20053I9 f145239a;

        public t(@NonNull C20053I9 c20053i9) {
            this.f145239a = c20053i9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f145239a.m130436e(new C21158ye("REFERRER", null).m133433a()).m130436e(new C21158ye("REFERRER_HOLDER_STATE", null).m133433a()).m130433c();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G2$u */
    /* JADX INFO: loaded from: classes14.dex */
    static class u implements AbstractC20245Q1.a {
        u() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20253Q9 c20253q9Mo130782b = InterfaceC20154Ma.b.m130783a(C20286Ri.class).mo130782b(context);
            C20286Ri c20286Ri = (C20286Ri) c20253q9Mo130782b.m130988b();
            c20253q9Mo130782b.m130987a(c20286Ri.m131197a(c20286Ri.f146183s).m131227a(c20286Ri.f146187w > 0).m131233b(true).m131228a());
        }
    }

    @VisibleForTesting
    C19996G2(@NonNull Context context, @NonNull C20053I9 c20053i9, @NonNull C20027H8 c20027h8) {
        this.f145200b = context;
        this.f145199a = c20053i9;
        this.f145201c = c20027h8;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    protected int mo130327a(C21050ue c21050ue) {
        int iM133113f = c21050ue.m133113f();
        if (iM133113f == -1) {
            iM133113f = this.f145199a.m130480a(-1);
        }
        return iM133113f == -1 ? this.f145201c.m130417e() : iM133113f;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    SparseArray<AbstractC20245Q1.a> mo130328a() {
        return new a();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    protected void mo130329a(C21050ue c21050ue, int i3) {
        this.f145201c.m130408a(i3);
    }
}
