package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2 */
/* JADX INFO: loaded from: classes2.dex */
class C20741j2 extends AbstractC20344U1<C20945qh> {

    /* JADX INFO: renamed from: A */
    private final InterfaceC20242Pn<byte[]> f147631A;

    /* JADX INFO: renamed from: B */
    private final C20066Im f147632B;

    /* JADX INFO: renamed from: C */
    @Nullable
    private C20756jh f147633C;

    /* JADX INFO: renamed from: D */
    @NonNull
    private final C20052I8 f147634D;

    /* JADX INFO: renamed from: E */
    @NonNull
    private final InterfaceC20393W0 f147635E;

    /* JADX INFO: renamed from: F */
    private int f147636F;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20635f4 f147637r;

    /* JADX INFO: renamed from: s */
    private final Map<String, String> f147638s;

    /* JADX INFO: renamed from: t */
    private C20702hh f147639t;

    /* JADX INFO: renamed from: u */
    C20383Vf f147640u;

    /* JADX INFO: renamed from: v */
    C21017t8 f147641v;

    /* JADX INFO: renamed from: w */
    List<Long> f147642w;

    /* JADX INFO: renamed from: x */
    int f147643x;

    /* JADX INFO: renamed from: y */
    int f147644y;

    /* JADX INFO: renamed from: z */
    private b f147645z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2$a */
    /* JADX INFO: loaded from: classes5.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        final C20383Vf.d f147646a;

        /* JADX INFO: renamed from: b */
        final C19843A.a f147647b;

        /* JADX INFO: renamed from: c */
        final boolean f147648c;

        a(C20383Vf.d dVar, C19843A.a aVar, boolean z2) {
            this.f147646a = dVar;
            this.f147647b = aVar;
            this.f147648c = z2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2$b */
    /* JADX INFO: loaded from: classes7.dex */
    static final class b {

        /* JADX INFO: renamed from: a */
        final List<C20383Vf.d> f147649a;

        /* JADX INFO: renamed from: b */
        final List<Long> f147650b;

        /* JADX INFO: renamed from: c */
        final JSONObject f147651c;

        b(List<C20383Vf.d> list, List<Long> list2, JSONObject jSONObject) {
            this.f147649a = list;
            this.f147650b = list2;
            this.f147651c = jSONObject;
        }
    }

    public C20741j2(C20635f4 c20635f4) {
        this(c20635f4, c20635f4.m132092i(), c20635f4.m132100q(), c20635f4.m132105w());
    }

    @VisibleForTesting
    C20741j2(@NonNull C20635f4 c20635f4, @NonNull C20066Im c20066Im, @NonNull C21017t8 c21017t8, @NonNull C20945qh c20945qh, @NonNull C20052I8 c20052i8, @NonNull C19942Dn c19942Dn, @NonNull InterfaceC20393W0 interfaceC20393W0) {
        super(c20945qh);
        this.f147638s = new LinkedHashMap();
        this.f147643x = 0;
        this.f147644y = -1;
        this.f147637r = c20635f4;
        this.f147641v = c21017t8;
        this.f147632B = c20066Im;
        this.f147631A = c19942Dn;
        this.f147634D = c20052i8;
        this.f147635E = interfaceC20393W0;
    }

    private C20741j2(@NonNull C20635f4 c20635f4, @NonNull C21017t8 c21017t8, @NonNull C20066Im c20066Im, @NonNull C20052I8 c20052i8) {
        this(c20635f4, c20066Im, c21017t8, new C20945qh(), c20052i8, new C19942Dn(1024000, "event value in ReportTask", c20066Im), C20211Oh.m130885a());
    }

    /* JADX INFO: renamed from: a */
    private void m132296a(boolean z2) {
        this.f147634D.m130465c(this.f147636F);
        C20383Vf.d[] dVarArr = this.f147640u.f146495b;
        for (int i3 = 0; i3 < dVarArr.length; i3++) {
            try {
                C20383Vf.d dVar = dVarArr[i3];
                this.f147641v.m133027a(this.f147642w.get(i3).longValue(), C20579d2.m131909a(dVar.f146530c.f146565d).m133524a(), dVar.f146531d.length, z2);
            } catch (Throwable unused) {
            }
        }
        this.f147641v.m133022a(this.f147637r.m132103u().m133148a());
    }

    /* JADX INFO: renamed from: a */
    private C20383Vf.a[] m132297a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        C20383Vf.a[] aVarArr = new C20383Vf.a[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i3 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                C20383Vf.a aVar = new C20383Vf.a();
                aVar.f146501b = next;
                aVar.f146502c = jSONObject.getString(next);
                aVarArr[i3] = aVar;
            } catch (Throwable unused) {
            }
            i3++;
        }
        return aVarArr;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: A */
    public boolean mo130710A() {
        return super.mo130710A() & (!m131332m());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1
    /* JADX INFO: renamed from: C */
    protected void mo130711C() {
        m132296a(false);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1
    /* JADX INFO: renamed from: D */
    protected void mo130712D() {
        m132296a(true);
    }

    @Nullable
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    a m132298a(long j3, C20383Vf.d.b bVar, @NonNull C20756jh c20756jh, @NonNull List<Throwable> list, int i3) {
        Cursor cursorM133032b;
        boolean z2;
        C20383Vf.d.a aVarM131668a;
        int iM131806a;
        C20383Vf.d dVar = new C20383Vf.d();
        dVar.f146529b = j3;
        dVar.f146530c = bVar;
        a aVar = null;
        try {
            cursorM133032b = this.f147641v.m133032b(j3, C20579d2.m131909a(bVar.f146565d));
            try {
                if (cursorM133032b != null) {
                    ArrayList arrayList = new ArrayList();
                    C19843A.a aVar2 = null;
                    while (true) {
                        z2 = false;
                        if (!cursorM133032b.moveToNext()) {
                            break;
                        }
                        ContentValues contentValues = new ContentValues();
                        try {
                            C20711i.m132251a(cursorM133032b, contentValues);
                        } catch (Throwable unused) {
                        }
                        try {
                            C20432Xe c20432Xe = new C20432Xe(contentValues);
                            try {
                                aVarM131668a = C20579d2.m131908a(c20432Xe.f146753j).m131668a(c20432Xe, c20756jh);
                            } catch (Throwable th) {
                                th = th;
                                list.add(th);
                                aVarM131668a = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (aVarM131668a != null) {
                            String asString = contentValues.getAsString("app_environment");
                            if (asString == null) {
                                asString = "";
                            }
                            Long asLong = contentValues.getAsLong("app_environment_revision");
                            if (asLong == null) {
                                asLong = 0L;
                            }
                            C19843A.a aVar3 = new C19843A.a(asString, asLong.longValue());
                            if (aVar2 == null) {
                                if (this.f147644y < 0) {
                                    try {
                                        C20383Vf.a[] aVarArrM132297a = m132297a(new JSONObject(aVar3.f144783a));
                                        if (aVarArrM132297a != null) {
                                            iM131806a = 0;
                                            for (C20383Vf.a aVar4 : aVarArrM132297a) {
                                                iM131806a += C20520b.m131806a(7, aVar4);
                                            }
                                        } else {
                                            iM131806a = 0;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    this.f147644y = iM131806a;
                                    this.f147643x += iM131806a;
                                }
                                aVar2 = aVar3;
                            } else if (!aVar2.equals(aVar3)) {
                                z2 = true;
                                break;
                            }
                            byte[] bArrMo130191a = this.f147631A.mo130191a(aVarM131668a.f146537f);
                            byte[] bArr = aVarM131668a.f146537f;
                            if (bArr != bArrMo130191a) {
                                aVarM131668a.f146542k += (bArr == null ? 0 : bArr.length) - (bArrMo130191a == null ? 0 : bArrMo130191a.length);
                                aVarM131668a.f146537f = bArrMo130191a;
                            }
                            this.f147643x += C20520b.m131806a(3, aVarM131668a);
                            if (!arrayList.isEmpty() || i3 != 0) {
                                if (this.f147643x >= 250880) {
                                    break;
                                }
                            } else {
                                if (this.f147643x >= 1048576) {
                                    break;
                                }
                            }
                        }
                        arrayList.add(aVarM131668a);
                    }
                    if (arrayList.size() > 0) {
                        dVar.f146531d = (C20383Vf.d.a[]) arrayList.toArray(new C20383Vf.d.a[arrayList.size()]);
                        aVar = new a(dVar, aVar2, z2);
                    }
                } else {
                    this.f147635E.mo129982d("protobuf_serialization_error", "no reports cursor for session: " + dVar);
                }
                C20345U2.m131413a(cursorM133032b);
            } catch (Throwable th3) {
                th = th3;
                try {
                    list.add(th);
                } finally {
                    C20345U2.m131413a(cursorM133032b);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            cursorM133032b = null;
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo130632a() {
        return C20741j2.class.getName() + "_" + this.f147637r.m132088e().m131878a();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: a */
    protected void mo130633a(@NonNull Uri.Builder builder) {
        ((C20945qh) this.f146304j).m132821a(builder, this.f147633C);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: b */
    public AbstractC20319T1.a mo130634b() {
        return AbstractC20319T1.a.REPORT;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: b */
    protected void mo130635b(@Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: j */
    public C19912Ci mo130636j() {
        return this.f147637r.m132096m().m131974r();
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01e7 A[LOOP:2: B:86:0x01e1->B:88:0x01e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0200 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x0230  */
    /* JADX WARN: Code duplicated, block: B:98:0x0243  */
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: o */
    protected boolean mo130637o() throws Throwable {
        JSONObject jSONObject;
        Iterator it;
        String str;
        String strM131980x;
        String str2;
        String strM131963g;
        Cursor cursor;
        Cursor cursor2;
        int iIntValue;
        List<ContentValues> listM133033b = this.f147637r.m132092i().m133033b();
        if (listM133033b.isEmpty()) {
            return false;
        }
        ContentValues contentValues = listM133033b.get(0);
        this.f147638s.clear();
        for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
            this.f147638s.put(entry.getKey(), entry.getValue().toString());
        }
        String asString = contentValues.getAsString("report_request_parameters");
        if (TextUtils.isEmpty(asString)) {
            C20702hh c20702hh = new C20702hh();
            this.f147639t = c20702hh;
            ((C20945qh) this.f146304j).m132822a(c20702hh);
        } else {
            try {
                C20702hh c20702hh2 = new C20702hh(new C21166ym.a(asString));
                this.f147639t = c20702hh2;
                ((C20945qh) this.f146304j).m132822a(c20702hh2);
            } catch (Throwable unused) {
                C20702hh c20702hh3 = new C20702hh();
                this.f147639t = c20702hh3;
                ((C20945qh) this.f146304j).m132822a(c20702hh3);
            }
        }
        C20756jh c20756jhM132096m = this.f147637r.m132096m();
        this.f147633C = c20756jhM132096m;
        List<String> listM132317E = c20756jhM132096m.m132317E();
        if (C20345U2.m131423b(listM132317E)) {
            return false;
        }
        m131320a(this.f147633C.m132326N());
        if (!this.f147633C.m132332T() || C20345U2.m131423b(m131323c())) {
            return false;
        }
        Cursor cursor3 = null;
        this.f147642w = null;
        C20756jh c20756jh = this.f147633C;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList3 = new ArrayList();
        int i3 = 1;
        try {
            Cursor cursorM133025a = this.f147641v.m133025a(this.f147638s);
            if (cursorM133025a != null) {
                C19843A.a aVar = null;
                jSONObject = jSONObject2;
                while (true) {
                    try {
                        if (cursorM133025a.moveToNext()) {
                            ContentValues contentValues2 = new ContentValues();
                            try {
                                C20711i.m132251a(cursorM133025a, contentValues2);
                            } catch (Throwable unused2) {
                            }
                            Long asLong = contentValues2.getAsLong("id");
                            if (asLong == null) {
                                try {
                                    this.f147635E.mo129982d("protobuf_serialization_error", "no session_id in values: " + contentValues2.toString());
                                } catch (Throwable th) {
                                    th = th;
                                    cursor3 = cursorM133025a;
                                    jSONObject2 = jSONObject;
                                    cursor = cursor3;
                                    jSONObject = jSONObject2;
                                    try {
                                        arrayList3.add(th);
                                        C20345U2.m131413a(cursor);
                                        JSONObject jSONObject3 = jSONObject;
                                        it = arrayList3.iterator();
                                        while (it.hasNext()) {
                                            this.f147635E.reportError("protobuf_serialization_error", (Throwable) it.next());
                                        }
                                        this.f147645z = new b(arrayList, arrayList2, jSONObject3);
                                        if (arrayList.isEmpty()) {
                                            return false;
                                        }
                                        int iM130472i = this.f147634D.m130472i() + 1;
                                        this.f147636F = iM130472i;
                                        ((C20945qh) this.f146304j).m132820a(iM130472i);
                                        b bVar = this.f147645z;
                                        C20383Vf c20383Vf = new C20383Vf();
                                        C20383Vf.c cVar = new C20383Vf.c();
                                        str = this.f147639t.f147547b;
                                        strM131980x = this.f147633C.m131980x();
                                        if (TextUtils.isEmpty(str)) {
                                            str = strM131980x;
                                        }
                                        cVar.f146512b = str;
                                        str2 = this.f147639t.f147546a;
                                        strM131963g = this.f147633C.m131963g();
                                        if (TextUtils.isEmpty(str2)) {
                                            str2 = strM131963g;
                                        }
                                        cVar.f146513c = str2;
                                        this.f147643x += C20520b.m131806a(4, cVar);
                                        c20383Vf.f146496c = cVar;
                                        C20219P0.m130902i().m130926w().mo131256a(new C20714i2(this, c20383Vf));
                                        List<C20383Vf.d> list = bVar.f147649a;
                                        c20383Vf.f146495b = (C20383Vf.d[]) list.toArray(new C20383Vf.d[list.size()]);
                                        c20383Vf.f146497d = m132297a(bVar.f147651c);
                                        c20383Vf.f146499f = (String[]) listM132317E.toArray(new String[listM132317E.size()]);
                                        this.f147643x += C20520b.m131817c(8);
                                        this.f147640u = c20383Vf;
                                        this.f147642w = this.f147645z.f147650b;
                                        m131400c(AbstractC20603e.m131990a(c20383Vf));
                                        return true;
                                    } catch (Throwable th2) {
                                        C20345U2.m131413a(cursor);
                                        throw th2;
                                    }
                                }
                            } else {
                                Integer asInteger = contentValues2.getAsInteger("type");
                                EnumC21177z6 enumC21177z6 = EnumC21177z6.FOREGROUND;
                                if (asInteger != null && (iIntValue = asInteger.intValue()) != 0 && iIntValue == i3) {
                                    enumC21177z6 = EnumC21177z6.BACKGROUND;
                                }
                                C20383Vf.f fVarM131906a = C20579d2.m131906a(contentValues2);
                                int iM131905a = C20579d2.m131905a(enumC21177z6);
                                String strM131968l = c20756jh.m131968l();
                                C20383Vf.d.b bVar2 = new C20383Vf.d.b();
                                bVar2.f146563b = fVarM131906a;
                                bVar2.f146564c = strM131968l;
                                bVar2.f146565d = iM131905a;
                                int iM131816b = this.f147643x + C20520b.m131816b(i3, Long.MAX_VALUE);
                                this.f147643x = iM131816b;
                                int iM131806a = iM131816b + C20520b.m131806a(2, bVar2);
                                this.f147643x = iM131806a;
                                if (iM131806a < 250880) {
                                    C19843A.a aVar2 = aVar;
                                    cursor2 = cursorM133025a;
                                    try {
                                        a aVarM132298a = m132298a(asLong.longValue(), bVar2, c20756jh, arrayList3, arrayList.size());
                                        if (aVarM132298a != null) {
                                            if (aVar2 == null) {
                                                aVar = aVarM132298a.f147647b;
                                            } else if (aVar2.equals(aVarM132298a.f147647b)) {
                                                aVar = aVar2;
                                            } else {
                                                jSONObject2 = jSONObject;
                                                jSONObject = jSONObject2;
                                            }
                                            arrayList2.add(asLong);
                                            arrayList.add(aVarM132298a.f147646a);
                                            if (!TextUtils.isEmpty(aVarM132298a.f147647b.f144783a)) {
                                                jSONObject = new JSONObject(aVarM132298a.f147647b.f144783a);
                                            }
                                            try {
                                                if (aVarM132298a.f147648c) {
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                cursor = cursor2;
                                                arrayList3.add(th);
                                                C20345U2.m131413a(cursor);
                                            }
                                        } else {
                                            aVar = aVar2;
                                        }
                                        cursorM133025a = cursor2;
                                        i3 = 1;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        jSONObject2 = jSONObject;
                                        cursor3 = cursor2;
                                        cursor = cursor3;
                                        jSONObject = jSONObject2;
                                        arrayList3.add(th);
                                        C20345U2.m131413a(cursor);
                                        JSONObject jSONObject4 = jSONObject;
                                        it = arrayList3.iterator();
                                        while (it.hasNext()) {
                                            this.f147635E.reportError("protobuf_serialization_error", (Throwable) it.next());
                                        }
                                        this.f147645z = new b(arrayList, arrayList2, jSONObject4);
                                        if (arrayList.isEmpty()) {
                                            return false;
                                        }
                                        int iM130472i2 = this.f147634D.m130472i() + 1;
                                        this.f147636F = iM130472i2;
                                        ((C20945qh) this.f146304j).m132820a(iM130472i2);
                                        b bVar3 = this.f147645z;
                                        C20383Vf c20383Vf2 = new C20383Vf();
                                        C20383Vf.c cVar2 = new C20383Vf.c();
                                        str = this.f147639t.f147547b;
                                        strM131980x = this.f147633C.m131980x();
                                        if (TextUtils.isEmpty(str)) {
                                            str = strM131980x;
                                        }
                                        cVar2.f146512b = str;
                                        str2 = this.f147639t.f147546a;
                                        strM131963g = this.f147633C.m131963g();
                                        if (TextUtils.isEmpty(str2)) {
                                            str2 = strM131963g;
                                        }
                                        cVar2.f146513c = str2;
                                        this.f147643x += C20520b.m131806a(4, cVar2);
                                        c20383Vf2.f146496c = cVar2;
                                        C20219P0.m130902i().m130926w().mo131256a(new C20714i2(this, c20383Vf2));
                                        List<C20383Vf.d> list2 = bVar3.f147649a;
                                        c20383Vf2.f146495b = (C20383Vf.d[]) list2.toArray(new C20383Vf.d[list2.size()]);
                                        c20383Vf2.f146497d = m132297a(bVar3.f147651c);
                                        c20383Vf2.f146499f = (String[]) listM132317E.toArray(new String[listM132317E.size()]);
                                        this.f147643x += C20520b.m131817c(8);
                                        this.f147640u = c20383Vf2;
                                        this.f147642w = this.f147645z.f147650b;
                                        m131400c(AbstractC20603e.m131990a(c20383Vf2));
                                        return true;
                                    }
                                }
                                C20345U2.m131413a(cursor2);
                            }
                        }
                        cursor2 = cursorM133025a;
                        jSONObject2 = jSONObject;
                        jSONObject = jSONObject2;
                        C20345U2.m131413a(cursor2);
                    } catch (Throwable th5) {
                        th = th5;
                        cursor2 = cursorM133025a;
                    }
                }
            } else {
                cursor2 = cursorM133025a;
                try {
                    this.f147635E.mo129982d("protobuf_serialization_error", "no sessions cursor");
                    jSONObject = jSONObject2;
                    C20345U2.m131413a(cursor2);
                } catch (Throwable th6) {
                    th = th6;
                    cursor3 = cursor2;
                    cursor = cursor3;
                    jSONObject = jSONObject2;
                    arrayList3.add(th);
                    C20345U2.m131413a(cursor);
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
        JSONObject jSONObject5 = jSONObject;
        it = arrayList3.iterator();
        while (it.hasNext()) {
            this.f147635E.reportError("protobuf_serialization_error", (Throwable) it.next());
        }
        this.f147645z = new b(arrayList, arrayList2, jSONObject5);
        if (arrayList.isEmpty()) {
            return false;
        }
        int iM130472i3 = this.f147634D.m130472i() + 1;
        this.f147636F = iM130472i3;
        ((C20945qh) this.f146304j).m132820a(iM130472i3);
        b bVar4 = this.f147645z;
        C20383Vf c20383Vf3 = new C20383Vf();
        C20383Vf.c cVar3 = new C20383Vf.c();
        str = this.f147639t.f147547b;
        strM131980x = this.f147633C.m131980x();
        if (TextUtils.isEmpty(str)) {
            str = strM131980x;
        }
        cVar3.f146512b = str;
        str2 = this.f147639t.f147546a;
        strM131963g = this.f147633C.m131963g();
        if (TextUtils.isEmpty(str2)) {
            str2 = strM131963g;
        }
        cVar3.f146513c = str2;
        this.f147643x += C20520b.m131806a(4, cVar3);
        c20383Vf3.f146496c = cVar3;
        C20219P0.m130902i().m130926w().mo131256a(new C20714i2(this, c20383Vf3));
        List<C20383Vf.d> list3 = bVar4.f147649a;
        c20383Vf3.f146495b = (C20383Vf.d[]) list3.toArray(new C20383Vf.d[list3.size()]);
        c20383Vf3.f146497d = m132297a(bVar4.f147651c);
        c20383Vf3.f146499f = (String[]) listM132317E.toArray(new String[listM132317E.size()]);
        this.f147643x += C20520b.m131817c(8);
        this.f147640u = c20383Vf3;
        this.f147642w = this.f147645z.f147650b;
        m131400c(AbstractC20603e.m131990a(c20383Vf3));
        return true;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1, com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: r */
    public boolean mo130638r() {
        boolean zMo130638r = super.mo130638r();
        if (zMo130638r && this.f147632B.m133570c()) {
            for (int i3 = 0; i3 < this.f147645z.f147649a.size(); i3++) {
                this.f147632B.m130545a(this.f147645z.f147649a.get(i3), "Event sent");
            }
        }
        return zMo130638r;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: t */
    protected void mo130640t() {
        this.f147637r.m132095l().m131479c();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: v */
    protected boolean mo131337v() {
        this.f147637r.m132095l().m131477a();
        return true;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: w */
    public void mo131338w() {
        this.f147637r.m132092i().m133026a();
        this.f147637r.m132095l().m131478b();
        super.mo131338w();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: x */
    public void mo131339x() {
        this.f147637r.m132095l().m131478b();
        super.mo131339x();
    }
}
