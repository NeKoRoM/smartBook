package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.p388db.DBUtils;
import io.appmetrica.analytics.coreutils.internal.p389io.GZIPCompressor;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Og */
/* JADX INFO: loaded from: classes7.dex */
public final class C23686Og implements UnderlyingNetworkTask {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f163657a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f163658b;

    /* JADX INFO: renamed from: c */
    public C24284m7 f163659c;

    /* JADX INFO: renamed from: d */
    public C24154h9 f163660d;

    /* JADX INFO: renamed from: e */
    public final C23604L6 f163661e;

    /* JADX INFO: renamed from: f */
    public List f163662f;

    /* JADX INFO: renamed from: g */
    public int f163663g;

    /* JADX INFO: renamed from: h */
    public int f163664h;

    /* JADX INFO: renamed from: i */
    public int f163665i;

    /* JADX INFO: renamed from: j */
    public C23662Ng f163666j;

    /* JADX INFO: renamed from: k */
    public final C24384q3 f163667k;

    /* JADX INFO: renamed from: l */
    public final PublicLogger f163668l;

    /* JADX INFO: renamed from: m */
    public final C24482tn f163669m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC23680Oa f163670n;

    /* JADX INFO: renamed from: o */
    public final C24475tg f163671o;

    /* JADX INFO: renamed from: p */
    public final FullUrlFormer f163672p;

    /* JADX INFO: renamed from: q */
    public final C24444sb f163673q;

    /* JADX INFO: renamed from: r */
    public final RequestDataHolder f163674r;

    /* JADX INFO: renamed from: s */
    public final ResponseDataHolder f163675s;

    /* JADX INFO: renamed from: t */
    public final SendingDataTaskHelper f163676t;

    /* JADX INFO: renamed from: u */
    public int f163677u;

    public C23686Og(C24123g5 c24123g5, C24475tg c24475tg, C24444sb c24444sb, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, C23604L6 c23604l6, PublicLogger publicLogger, C24482tn c24482tn, RequestBodyEncrypter requestBodyEncrypter) {
        this(c24123g5, publicLogger, c23604l6, c24475tg, c24482tn, c24444sb, new C24384q3(1024000, "event value in ReportTask", publicLogger), AbstractC24226k1.m145354a(), fullUrlFormer, requestDataHolder, responseDataHolder, requestBodyEncrypter);
    }

    public C23686Og(@NonNull C24123g5 c24123g5, @NonNull C24475tg c24475tg, @NonNull C24444sb c24444sb, @NonNull FullUrlFormer<C23446Eg> fullUrlFormer, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull RequestBodyEncrypter requestBodyEncrypter) {
        this(c24123g5, c24475tg, c24444sb, fullUrlFormer, requestDataHolder, responseDataHolder, c24123g5.m145170h(), c24123g5.m145177o(), c24123g5.m145183u(), requestBodyEncrypter);
    }

    public C23686Og(C24123g5 c24123g5, PublicLogger publicLogger, C23604L6 c23604l6, C24475tg c24475tg, C24482tn c24482tn, C24444sb c24444sb, C24384q3 c24384q3, C24110fj c24110fj, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.f163658b = new LinkedHashMap();
        this.f163663g = 0;
        this.f163664h = 0;
        this.f163665i = -1;
        this.f163676t = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.f163671o = c24475tg;
        this.f163657a = c24123g5;
        this.f163661e = c23604l6;
        this.f163668l = publicLogger;
        this.f163667k = c24384q3;
        this.f163669m = c24482tn;
        this.f163673q = c24444sb;
        this.f163670n = c24110fj;
        this.f163674r = requestDataHolder;
        this.f163675s = responseDataHolder;
        this.f163672p = fullUrlFormer;
    }

    /* JADX INFO: renamed from: a */
    public static C23957a0 m144437a(ContentValues contentValues) {
        C24098f7 model = new C24125g7(null, 1, null).toModel(contentValues);
        return new C23957a0((String) WrapUtils.getOrDefault(model.f164780g.f164656g, ""), ((Long) WrapUtils.getOrDefault(model.f164780g.f164657h, 0L)).longValue());
    }

    /* JADX INFO: renamed from: a */
    public static C23869W8[] m144438a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        C23869W8[] c23869w8Arr = new C23869W8[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i3 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                C23869W8 c23869w8 = new C23869W8();
                c23869w8.f164030a = next;
                c23869w8.f164031b = jSONObject.getString(next);
                c23869w8Arr[i3] = c23869w8;
            } catch (Throwable unused) {
            }
            i3++;
        }
        return c23869w8Arr;
    }

    /* JADX INFO: renamed from: a */
    public final Cursor m144439a() {
        Cursor cursorQuery;
        C23604L6 c23604l6 = this.f163661e;
        LinkedHashMap linkedHashMap = this.f163658b;
        c23604l6.f163528a.lock();
        try {
            SQLiteDatabase readableDatabase = c23604l6.f163530c.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, C23604L6.m144329a(linkedHashMap), C23604L6.m144331a(new String[]{Long.toString(0L)}, linkedHashMap), null, null, "id ASC", null) : null;
        } catch (Throwable unused) {
        }
        c23604l6.f163528a.unlock();
        return cursorQuery;
    }

    /* JADX INFO: renamed from: a */
    public final Cursor m144440a(long j3, EnumC23928Yj enumC23928Yj) {
        Cursor cursorQuery;
        C23604L6 c23604l6 = this.f163661e;
        c23604l6.f163528a.lock();
        try {
            SQLiteDatabase readableDatabase = c23604l6.f163530c.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("events", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j3), Integer.toString(enumC23928Yj.f164227a)}, null, null, "number_in_session ASC", null) : null;
        } catch (Throwable unused) {
        }
        c23604l6.f163528a.unlock();
        return cursorQuery;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX INFO: renamed from: a */
    public final C23638Mg m144441a(long j3, C24047d9 c24047d9, C23446Eg c23446Eg, ArrayList arrayList, int i3) {
        Cursor cursorM144440a;
        C23638Mg c23638Mg;
        C24020c9 c24020c9M144558a;
        int iComputeMessageSize;
        C23773S8 c23773s8;
        boolean z2 = true;
        C24073e9 c24073e9 = new C24073e9();
        c24073e9.f164685a = j3;
        c24073e9.f164686b = c24047d9;
        EnumC23928Yj enumC23928Yj = (EnumC23928Yj) AbstractC24079ef.f164712b.get(c24047d9.f164590c);
        if (enumC23928Yj == null) {
            enumC23928Yj = EnumC23928Yj.FOREGROUND;
        }
        try {
            cursorM144440a = m144440a(j3, enumC23928Yj);
            if (cursorM144440a != null) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    C23957a0 c23957a0 = null;
                    while (true) {
                        if (cursorM144440a.moveToNext() && this.f163664h < 100) {
                            ContentValues contentValues = new ContentValues();
                            DBUtils.cursorRowToContentValues(cursorM144440a, contentValues);
                            try {
                                C23558J8 c23558j8 = new C23558J8(contentValues);
                                EnumC23871Wa enumC23871Wa = c23558j8.f163441h;
                                if (enumC23871Wa != null) {
                                    c23773s8 = (C23773S8) AbstractC24079ef.f164714d.get(enumC23871Wa);
                                } else {
                                    Map map = AbstractC24079ef.f164711a;
                                    c23773s8 = null;
                                }
                                if (c23773s8 == null) {
                                    c23773s8 = C23773S8.f163820i;
                                }
                                try {
                                    c24020c9M144558a = c23773s8.m144558a(c23558j8, c23446Eg);
                                } catch (Throwable th) {
                                    th = th;
                                    arrayList.add(th);
                                    c24020c9M144558a = null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (c24020c9M144558a != null) {
                                C23957a0 c23957a0M144437a = m144437a(contentValues);
                                if (c23957a0 != null) {
                                    if (!c23957a0.equals(c23957a0M144437a)) {
                                        break;
                                    }
                                    break;
                                }
                                if (this.f163665i < 0) {
                                    try {
                                        C23869W8[] c23869w8ArrM144438a = m144438a(new JSONObject(c23957a0M144437a.f164330a));
                                        if (c23869w8ArrM144438a != null) {
                                            iComputeMessageSize = 0;
                                            for (C23869W8 c23869w8 : c23869w8ArrM144438a) {
                                                iComputeMessageSize += CodedOutputByteBufferNano.computeMessageSize(7, c23869w8);
                                            }
                                        } else {
                                            iComputeMessageSize = 0;
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    this.f163665i = iComputeMessageSize;
                                    this.f163663g += iComputeMessageSize;
                                }
                                c23957a0 = c23957a0M144437a;
                                C24384q3 c24384q3 = this.f163667k;
                                byte[] bArr = c24020c9M144558a.f164504e;
                                c24384q3.getClass();
                                byte[] bArrMo144229a = c24384q3.mo144229a(bArr);
                                byte[] bArr2 = c24020c9M144558a.f164504e;
                                if (bArr2 != bArrMo144229a) {
                                    c24020c9M144558a.f164508i = ((bArr2 == null ? 0 : bArr2.length) - (bArrMo144229a == null ? 0 : bArrMo144229a.length)) + c24020c9M144558a.f164508i;
                                    c24020c9M144558a.f164504e = bArrMo144229a;
                                }
                                this.f163663g += CodedOutputByteBufferNano.computeMessageSize(3, c24020c9M144558a);
                                if (arrayList2.isEmpty() && i3 == 0) {
                                    if (this.f163663g >= 1048576) {
                                    }
                                } else if (this.f163663g >= 250880) {
                                }
                            }
                            arrayList2.add(c24020c9M144558a);
                            this.f163664h++;
                        }
                        z2 = false;
                        break;
                    }
                    if (arrayList2.size() > 0) {
                        c24073e9.f164687c = (C24020c9[]) arrayList2.toArray(new C24020c9[arrayList2.size()]);
                        c23638Mg = new C23638Mg(c24073e9, c23957a0, z2);
                    } else {
                        c23638Mg = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        arrayList.add(th);
                        return null;
                    } finally {
                        AbstractC24168hn.m145262a(cursorM144440a);
                    }
                }
            } else {
                c23638Mg = null;
            }
            AbstractC24168hn.m145262a(cursorM144440a);
            return c23638Mg;
        } catch (Throwable th4) {
            th = th4;
            cursorM144440a = null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23662Ng m144442a(@NonNull C23446Eg c23446Eg) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList3 = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorM144439a = m144439a();
            if (cursorM144439a != null) {
                JSONObject jSONObject2 = jSONObject;
                C23957a0 c23957a0 = null;
                while (cursorM144439a.moveToNext() && this.f163664h < 100) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DBUtils.cursorRowToContentValues(cursorM144439a, contentValues);
                        C24466t7 model = new C24492u7(null, 1, null).toModel(contentValues);
                        Long l2 = model.f165759a;
                        if (l2 != null) {
                            C24440s7 c24440s7 = model.f165762d;
                            C24127g9 c24127g9M145100a = AbstractC24079ef.m145100a(c24440s7.f165672a, c24440s7.f165673b, c24440s7.f165674c);
                            String locale = c23446Eg.getLocale();
                            EnumC23928Yj enumC23928Yj = model.f165760b;
                            C24047d9 c24047d9 = new C24047d9();
                            c24047d9.f164588a = c24127g9M145100a;
                            c24047d9.f164589b = locale;
                            if (enumC23928Yj != null) {
                                Integer num = (Integer) AbstractC24079ef.f164711a.get(enumC23928Yj);
                                c24047d9.f164590c = num != null ? num.intValue() : 0;
                            }
                            int iComputeUInt64Size = this.f163663g + CodedOutputByteBufferNano.computeUInt64Size(1, Long.MAX_VALUE);
                            this.f163663g = iComputeUInt64Size;
                            int iComputeMessageSize = iComputeUInt64Size + CodedOutputByteBufferNano.computeMessageSize(2, c24047d9);
                            this.f163663g = iComputeMessageSize;
                            if (iComputeMessageSize >= 250880) {
                                break;
                            }
                            C23638Mg c23638MgM144441a = m144441a(l2.longValue(), c24047d9, c23446Eg, arrayList3, arrayList.size());
                            if (c23638MgM144441a == null) {
                                continue;
                            } else {
                                if (c23957a0 != null) {
                                    if (!c23957a0.equals(c23638MgM144441a.f163579b)) {
                                        break;
                                    }
                                    break;
                                }
                                c23957a0 = c23638MgM144441a.f163579b;
                                arrayList2.add(l2);
                                arrayList.add(c23638MgM144441a.f163578a);
                                if (!TextUtils.isEmpty(c23638MgM144441a.f163579b.f164330a)) {
                                    try {
                                        jSONObject2 = new JSONObject(c23638MgM144441a.f163579b.f164330a);
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (c23638MgM144441a.f163580c) {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorM144439a;
                        jSONObject = jSONObject2;
                        try {
                            arrayList3.add(th);
                            AbstractC24168hn.m145262a(cursor);
                        } catch (Throwable th2) {
                            AbstractC24168hn.m145262a(cursor);
                            throw th2;
                        }
                    }
                }
                jSONObject = jSONObject2;
            }
            AbstractC24168hn.m145262a(cursorM144439a);
        } catch (Throwable th3) {
            th = th3;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.f163670n.reportError("protobuf_serialization_error", (Throwable) it.next());
        }
        return new C23662Ng(arrayList, arrayList2, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final C24154h9 m144443a(C23662Ng c23662Ng, List list, C23446Eg c23446Eg) {
        C24154h9 c24154h9 = new C24154h9();
        C23941Z8 c23941z8 = new C23941Z8();
        c23941z8.f164279a = WrapUtils.getOrDefaultIfEmpty(this.f163659c.f165302b, c23446Eg.getUuid());
        c23941z8.f164280b = WrapUtils.getOrDefaultIfEmpty(this.f163659c.f165301a, c23446Eg.getDeviceId());
        this.f163663g = CodedOutputByteBufferNano.computeMessageSize(4, c23941z8) + this.f163663g;
        c24154h9.f164968b = c23941z8;
        C24247km c24247kmM145394z = C24235ka.f165164C.m145394z();
        C23614Lg c23614Lg = new C23614Lg(this, c24154h9);
        synchronized (c24247kmM145394z) {
            c24247kmM145394z.f165238a.mo144580a(c23614Lg);
        }
        List list2 = c23662Ng.f163616a;
        c24154h9.f164967a = (C24073e9[]) list2.toArray(new C24073e9[list2.size()]);
        c24154h9.f164969c = m144438a(c23662Ng.f163618c);
        c24154h9.f164971e = (String[]) list.toArray(new String[list.size()]);
        this.f163663g = CodedOutputByteBufferNano.computeTagSize(8) + this.f163663g;
        return c24154h9;
    }

    /* JADX INFO: renamed from: a */
    public final void m144444a(boolean z2) {
        C24482tn c24482tn = this.f163669m;
        int i3 = this.f163677u;
        synchronized (c24482tn) {
            C24508un c24508un = c24482tn.f165794a;
            c24508un.m145907a(c24508un.m145906a().put("report_request_id", i3));
        }
        C24073e9[] c24073e9Arr = this.f163660d.f164967a;
        for (int i4 = 0; i4 < c24073e9Arr.length; i4++) {
            try {
                C24073e9 c24073e9 = c24073e9Arr[i4];
                long jLongValue = ((Long) this.f163662f.get(i4)).longValue();
                EnumC23928Yj enumC23928Yj = (EnumC23928Yj) AbstractC24079ef.f164712b.get(c24073e9.f164686b.f164590c);
                if (enumC23928Yj == null) {
                    enumC23928Yj = EnumC23928Yj.FOREGROUND;
                }
                this.f163661e.m144336a(jLongValue, enumC23928Yj.f164227a, c24073e9.f164687c.length, z2);
                AbstractC24079ef.m145101a(c24073e9);
            } catch (Throwable unused) {
            }
        }
        C23604L6 c23604l6 = this.f163661e;
        long jM144640a = this.f163657a.f164847k.m144640a();
        c23604l6.f163529b.lock();
        try {
            if (AbstractC23385C5.f163048a.booleanValue()) {
                c23604l6.m144342c();
            }
            SQLiteDatabase writableDatabase = c23604l6.f163530c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete("sessions", AbstractC23335A5.f162944c, new String[]{String.valueOf(jM144640a)});
            }
        } catch (Throwable unused2) {
        }
        c23604l6.f163529b.unlock();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final String description() {
        return "ReportTask_" + ApiKeyUtils.createPartialApiKey(this.f163657a.f164838b.f164242b);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f163672p;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final RequestDataHolder getRequestDataHolder() {
        return this.f163674r;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f163675s;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C23446Eg) this.f163657a.f164848l.m145868a()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        ((C23375Bk) C24235ka.f165164C.m145392x()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        Cursor cursorRawQuery;
        int iOptInt;
        C23604L6 c23604l6 = this.f163657a.f164842f;
        c23604l6.getClass();
        ArrayList arrayList = new ArrayList();
        c23604l6.f163528a.lock();
        try {
            SQLiteDatabase readableDatabase = c23604l6.f163530c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(AbstractC23335A5.f162943b, null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    } catch (Throwable unused) {
                        try {
                            arrayList = new ArrayList();
                            AbstractC24168hn.m145262a(cursorRawQuery);
                            c23604l6.f163528a.unlock();
                        } catch (Throwable th) {
                            AbstractC24168hn.m145262a(cursorRawQuery);
                            c23604l6.f163528a.unlock();
                            throw th;
                        }
                    }
                }
            } else {
                cursorRawQuery = null;
            }
            AbstractC24168hn.m145262a(cursorRawQuery);
            c23604l6.f163528a.unlock();
        } catch (Throwable unused2) {
            cursorRawQuery = null;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ContentValues contentValues2 = (ContentValues) arrayList.get(0);
        this.f163658b.clear();
        for (Map.Entry<String, Object> entry : contentValues2.valueSet()) {
            this.f163658b.put(entry.getKey(), entry.getValue().toString());
        }
        String asString = contentValues2.getAsString("report_request_parameters");
        if (TextUtils.isEmpty(asString)) {
            C24284m7 c24284m7 = new C24284m7();
            this.f163659c = c24284m7;
            this.f163671o.f165780c = c24284m7;
        } else {
            try {
                C24284m7 c24284m8 = new C24284m7(new C23968ab(asString));
                this.f163659c = c24284m8;
                this.f163671o.f165780c = c24284m8;
            } catch (Throwable unused3) {
                C24284m7 c24284m9 = new C24284m7();
                this.f163659c = c24284m9;
                this.f163671o.f165780c = c24284m9;
            }
        }
        C23446Eg config = this.f163673q.getConfig();
        List list = config.f163197x;
        if (AbstractC24168hn.m145266a((Collection) list)) {
            return false;
        }
        this.f163672p.setHosts(config.f163191r);
        if (!config.m144145u() || AbstractC24168hn.m145266a((Collection) this.f163672p.getAllHosts())) {
            return false;
        }
        this.f163662f = null;
        C23662Ng c23662NgM144442a = m144442a(config);
        this.f163666j = c23662NgM144442a;
        if (c23662NgM144442a.f163616a.isEmpty()) {
            return false;
        }
        C24482tn c24482tn = this.f163669m;
        synchronized (c24482tn) {
            iOptInt = c24482tn.f165794a.m145906a().optInt("report_request_id", -1);
        }
        int i3 = iOptInt + 1;
        this.f163677u = i3;
        this.f163671o.f165781d = i3;
        C24154h9 c24154h9M144443a = m144443a(this.f163666j, list, config);
        this.f163660d = c24154h9M144443a;
        this.f163662f = this.f163666j.f163617b;
        this.f163676t.prepareAndSetPostData(MessageNano.toByteArray(c24154h9M144443a));
        return true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
        this.f163676t.onPerformRequest();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z2) {
        String strM145140a;
        if (z2) {
            m144444a(false);
        } else if (this.f163675s.getResponseCode() == 400) {
            m144444a(true);
        }
        if (z2) {
            for (int i3 = 0; i3 < this.f163666j.f163616a.size(); i3++) {
                for (C24020c9 c24020c9 : ((C24073e9) this.f163666j.f163616a.get(i3)).f164687c) {
                    if (c24020c9 != null && (strM145140a = AbstractC24106ff.m145140a(c24020c9)) != null) {
                        this.f163668l.info(strM145140a, new Object[0]);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        return this.f163676t.isResponseValid();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(@Nullable Throwable th) {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        this.f163657a.f164853q.m145614b();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
        this.f163657a.f164853q.f165469c.set(false);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
        SQLiteDatabase writableDatabase;
        C23604L6 c23604l6 = this.f163657a.f164842f;
        c23604l6.getClass();
        try {
            c23604l6.f163529b.lock();
            if (c23604l6.f163536i.get() > ((C23446Eg) c23604l6.f163535h.f164848l.m145868a()).f163196w && (writableDatabase = c23604l6.f163530c.getWritableDatabase()) != null) {
                int iM144332a = c23604l6.m144332a(writableDatabase);
                c23604l6.f163536i.addAndGet(-iM144332a);
                if (iM144332a != 0) {
                    Iterator it = c23604l6.f163537j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC23678O8) it.next()).mo144057a();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        c23604l6.f163529b.unlock();
        this.f163657a.f164853q.f165469c.set(true);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
        this.f163657a.f164853q.f165469c.set(true);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
    }
}
