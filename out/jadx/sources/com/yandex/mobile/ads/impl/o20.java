package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class o20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rh1 f156138a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22620v9 f156139b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final oh1 f156140c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final i20 f156141d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private jm1.C21877b f156142e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private jm1 f156143f;

    /* JADX INFO: renamed from: g */
    private int f156144g;

    /* JADX INFO: renamed from: h */
    private int f156145h;

    /* JADX INFO: renamed from: i */
    private int f156146i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private gm1 f156147j;

    public o20(@NotNull rh1 connectionPool, @NotNull C22620v9 address, @NotNull oh1 call, @NotNull i20 eventListener) {
        Intrinsics.m151744j(connectionPool, "connectionPool");
        Intrinsics.m151744j(address, "address");
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(eventListener, "eventListener");
        this.f156138a = connectionPool;
        this.f156139b = address;
        this.f156140c = call;
        this.f156141d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:86:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private final ph1 m139333a(int i3, int i4, int i5, boolean z2, boolean z3) throws IOException {
        gm1 gm1VarM137805c;
        jm1.C21877b c21877b;
        jm1 jm1Var;
        jm1.C21877b c21877bM137801b;
        List<gm1> listM137803a;
        ph1 connection;
        jm1.C21877b c21877b2;
        jm1 jm1Var2;
        Socket socketM139459l;
        while (!this.f156140c.m139457j()) {
            ph1 connection2 = this.f156140c.m139451d();
            if (connection2 != null) {
                synchronized (connection2) {
                    try {
                        socketM139459l = (connection2.m139820d() || !m139337a(connection2.m139827k().m136764a().m141964k())) ? this.f156140c.m139459l() : null;
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f156140c.m139451d() == null) {
                    if (socketM139459l != null) {
                        v12.m141844a(socketM139459l);
                    }
                    i20 i20Var = this.f156141d;
                    oh1 call = this.f156140c;
                    i20Var.getClass();
                    Intrinsics.m151744j(call, "call");
                    Intrinsics.m151744j(connection2, "connection");
                    this.f156144g = 0;
                    this.f156145h = 0;
                    this.f156146i = 0;
                    if (this.f156138a.m140338a(this.f156139b, this.f156140c, null, false)) {
                        connection2 = this.f156140c.m139451d();
                        Intrinsics.m151741g(connection2);
                        i20 i20Var2 = this.f156141d;
                        oh1 call2 = this.f156140c;
                        i20Var2.getClass();
                        Intrinsics.m151744j(call2, "call");
                        Intrinsics.m151744j(connection2, "connection");
                    } else {
                        gm1VarM137805c = this.f156147j;
                        try {
                            if (gm1VarM137805c != null) {
                                Intrinsics.m151741g(gm1VarM137805c);
                                this.f156147j = null;
                            } else {
                                c21877b = this.f156142e;
                                if (c21877b != null) {
                                    Intrinsics.m151741g(c21877b);
                                    if (c21877b.m137804b()) {
                                        jm1.C21877b c21877b3 = this.f156142e;
                                        Intrinsics.m151741g(c21877b3);
                                        gm1VarM137805c = c21877b3.m137805c();
                                    }
                                }
                                jm1Var = this.f156143f;
                                if (jm1Var == null) {
                                    jm1Var = new jm1(this.f156139b, this.f156140c.m139450c().m138062n(), this.f156140c, this.f156141d);
                                    this.f156143f = jm1Var;
                                }
                                c21877bM137801b = jm1Var.m137801b();
                                this.f156142e = c21877bM137801b;
                                listM137803a = c21877bM137801b.m137803a();
                                if (!this.f156140c.m139457j()) {
                                    throw new IOException("Canceled");
                                }
                                if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, false)) {
                                    connection2 = this.f156140c.m139451d();
                                    Intrinsics.m151741g(connection2);
                                    i20 i20Var3 = this.f156141d;
                                    oh1 call3 = this.f156140c;
                                    i20Var3.getClass();
                                    Intrinsics.m151744j(call3, "call");
                                    Intrinsics.m151744j(connection2, "connection");
                                } else {
                                    gm1VarM137805c = c21877bM137801b.m137805c();
                                    connection = new ph1(this.f156138a, gm1VarM137805c);
                                    this.f156140c.m139449b(connection);
                                    connection.m139813a(i3, i4, i5, z2, this.f156140c, this.f156141d);
                                    this.f156140c.m139449b((ph1) null);
                                    this.f156140c.m139450c().m138062n().m137060a(connection.m139827k());
                                    if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, true)) {
                                        ph1 connection3 = this.f156140c.m139451d();
                                        Intrinsics.m151741g(connection3);
                                        this.f156147j = gm1VarM137805c;
                                        v12.m141844a(connection.m139829m());
                                        i20 i20Var4 = this.f156141d;
                                        oh1 call4 = this.f156140c;
                                        i20Var4.getClass();
                                        Intrinsics.m151744j(call4, "call");
                                        Intrinsics.m151744j(connection3, "connection");
                                        connection2 = connection3;
                                    } else {
                                        synchronized (connection) {
                                            this.f156138a.m140339b(connection);
                                            this.f156140c.m139444a(connection);
                                            Unit unit2 = Unit.f175455a;
                                        }
                                        i20 i20Var5 = this.f156141d;
                                        oh1 call5 = this.f156140c;
                                        i20Var5.getClass();
                                        Intrinsics.m151744j(call5, "call");
                                        Intrinsics.m151744j(connection, "connection");
                                        connection2 = connection;
                                    }
                                }
                            }
                            connection.m139813a(i3, i4, i5, z2, this.f156140c, this.f156141d);
                            this.f156140c.m139449b((ph1) null);
                            this.f156140c.m139450c().m138062n().m137060a(connection.m139827k());
                            if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, true)) {
                                ph1 connection4 = this.f156140c.m139451d();
                                Intrinsics.m151741g(connection4);
                                this.f156147j = gm1VarM137805c;
                                v12.m141844a(connection.m139829m());
                                i20 i20Var6 = this.f156141d;
                                oh1 call6 = this.f156140c;
                                i20Var6.getClass();
                                Intrinsics.m151744j(call6, "call");
                                Intrinsics.m151744j(connection4, "connection");
                                connection2 = connection4;
                            } else {
                                synchronized (connection) {
                                    this.f156138a.m140339b(connection);
                                    this.f156140c.m139444a(connection);
                                    Unit unit3 = Unit.f175455a;
                                    i20 i20Var7 = this.f156141d;
                                    oh1 call7 = this.f156140c;
                                    i20Var7.getClass();
                                    Intrinsics.m151744j(call7, "call");
                                    Intrinsics.m151744j(connection, "connection");
                                    connection2 = connection;
                                }
                            }
                        } catch (Throwable th2) {
                            this.f156140c.m139449b((ph1) null);
                            throw th2;
                        }
                        listM137803a = null;
                        connection = new ph1(this.f156138a, gm1VarM137805c);
                        this.f156140c.m139449b(connection);
                    }
                } else if (socketM139459l != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f156144g = 0;
                this.f156145h = 0;
                this.f156146i = 0;
                if (this.f156138a.m140338a(this.f156139b, this.f156140c, null, false)) {
                    connection2 = this.f156140c.m139451d();
                    Intrinsics.m151741g(connection2);
                    i20 i20Var8 = this.f156141d;
                    oh1 call8 = this.f156140c;
                    i20Var8.getClass();
                    Intrinsics.m151744j(call8, "call");
                    Intrinsics.m151744j(connection2, "connection");
                } else {
                    gm1VarM137805c = this.f156147j;
                    if (gm1VarM137805c != null) {
                        Intrinsics.m151741g(gm1VarM137805c);
                        this.f156147j = null;
                    } else {
                        c21877b = this.f156142e;
                        if (c21877b != null) {
                            Intrinsics.m151741g(c21877b);
                            if (c21877b.m137804b()) {
                                jm1.C21877b c21877b4 = this.f156142e;
                                Intrinsics.m151741g(c21877b4);
                                gm1VarM137805c = c21877b4.m137805c();
                            }
                        }
                        jm1Var = this.f156143f;
                        if (jm1Var == null) {
                            jm1Var = new jm1(this.f156139b, this.f156140c.m139450c().m138062n(), this.f156140c, this.f156141d);
                            this.f156143f = jm1Var;
                        }
                        c21877bM137801b = jm1Var.m137801b();
                        this.f156142e = c21877bM137801b;
                        listM137803a = c21877bM137801b.m137803a();
                        if (!this.f156140c.m139457j()) {
                            throw new IOException("Canceled");
                        }
                        if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, false)) {
                            connection2 = this.f156140c.m139451d();
                            Intrinsics.m151741g(connection2);
                            i20 i20Var9 = this.f156141d;
                            oh1 call9 = this.f156140c;
                            i20Var9.getClass();
                            Intrinsics.m151744j(call9, "call");
                            Intrinsics.m151744j(connection2, "connection");
                        } else {
                            gm1VarM137805c = c21877bM137801b.m137805c();
                            connection = new ph1(this.f156138a, gm1VarM137805c);
                            this.f156140c.m139449b(connection);
                            connection.m139813a(i3, i4, i5, z2, this.f156140c, this.f156141d);
                            this.f156140c.m139449b((ph1) null);
                            this.f156140c.m139450c().m138062n().m137060a(connection.m139827k());
                            if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, true)) {
                                ph1 connection5 = this.f156140c.m139451d();
                                Intrinsics.m151741g(connection5);
                                this.f156147j = gm1VarM137805c;
                                v12.m141844a(connection.m139829m());
                                i20 i20Var10 = this.f156141d;
                                oh1 call10 = this.f156140c;
                                i20Var10.getClass();
                                Intrinsics.m151744j(call10, "call");
                                Intrinsics.m151744j(connection5, "connection");
                                connection2 = connection5;
                            } else {
                                synchronized (connection) {
                                    this.f156138a.m140339b(connection);
                                    this.f156140c.m139444a(connection);
                                    Unit unit4 = Unit.f175455a;
                                    i20 i20Var11 = this.f156141d;
                                    oh1 call11 = this.f156140c;
                                    i20Var11.getClass();
                                    Intrinsics.m151744j(call11, "call");
                                    Intrinsics.m151744j(connection, "connection");
                                    connection2 = connection;
                                }
                            }
                        }
                    }
                    listM137803a = null;
                    connection = new ph1(this.f156138a, gm1VarM137805c);
                    this.f156140c.m139449b(connection);
                    connection.m139813a(i3, i4, i5, z2, this.f156140c, this.f156141d);
                    this.f156140c.m139449b((ph1) null);
                    this.f156140c.m139450c().m138062n().m137060a(connection.m139827k());
                    if (this.f156138a.m140338a(this.f156139b, this.f156140c, listM137803a, true)) {
                        ph1 connection6 = this.f156140c.m139451d();
                        Intrinsics.m151741g(connection6);
                        this.f156147j = gm1VarM137805c;
                        v12.m141844a(connection.m139829m());
                        i20 i20Var12 = this.f156141d;
                        oh1 call12 = this.f156140c;
                        i20Var12.getClass();
                        Intrinsics.m151744j(call12, "call");
                        Intrinsics.m151744j(connection6, "connection");
                        connection2 = connection6;
                    } else {
                        synchronized (connection) {
                            this.f156138a.m140339b(connection);
                            this.f156140c.m139444a(connection);
                            Unit unit5 = Unit.f175455a;
                            i20 i20Var13 = this.f156141d;
                            oh1 call13 = this.f156140c;
                            i20Var13.getClass();
                            Intrinsics.m151744j(call13, "call");
                            Intrinsics.m151744j(connection, "connection");
                            connection2 = connection;
                        }
                    }
                }
            }
            if (connection2.m139817a(z3)) {
                return connection2;
            }
            connection2.m139826j();
            if (this.f156147j == null && (c21877b2 = this.f156142e) != null && !c21877b2.m137804b() && (jm1Var2 = this.f156143f) != null && !jm1Var2.m137800a()) {
                throw new IOException("exhausted all routes");
            }
        }
        throw new IOException("Canceled");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final n20 m139334a(@NotNull k81 client, @NotNull sh1 chain) {
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(chain, "chain");
        try {
            int iM140735c = chain.m140735c();
            int iM140737e = chain.m140737e();
            int iM140739g = chain.m140739g();
            client.getClass();
            return m139333a(iM140735c, iM140737e, iM140739g, client.m138070v(), !Intrinsics.m151739e(chain.m140738f().m138600f(), C13293am.f99294a)).m139811a(client, chain);
        } catch (im1 e3) {
            m139336a(e3.m137547b());
            throw e3;
        } catch (IOException e4) {
            m139336a(e4);
            throw new im1(e4);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22620v9 m139335a() {
        return this.f156139b;
    }

    /* JADX INFO: renamed from: a */
    public final void m139336a(@NotNull IOException e3) {
        Intrinsics.m151744j(e3, "e");
        this.f156147j = null;
        if ((e3 instanceof wv1) && ((wv1) e3).f160672b == g20.f152619h) {
            this.f156144g++;
        } else if (e3 instanceof C21561ep) {
            this.f156145h++;
        } else {
            this.f156146i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139337a(@NotNull be0 url) {
        Intrinsics.m151744j(url, "url");
        be0 be0VarM141964k = this.f156139b.m141964k();
        return url.m134368i() == be0VarM141964k.m134368i() && Intrinsics.m151739e(url.m134366g(), be0VarM141964k.m134366g());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139338b() {
        jm1 jm1Var;
        ph1 ph1VarM139451d;
        int i3 = this.f156144g;
        if (i3 == 0 && this.f156145h == 0 && this.f156146i == 0) {
            return false;
        }
        if (this.f156147j != null) {
            return true;
        }
        gm1 gm1VarM139827k = null;
        if (i3 <= 1 && this.f156145h <= 1 && this.f156146i <= 0 && (ph1VarM139451d = this.f156140c.m139451d()) != null) {
            synchronized (ph1VarM139451d) {
                if (ph1VarM139451d.m139821e() == 0) {
                    be0 be0VarM141964k = ph1VarM139451d.m139827k().m136764a().m141964k();
                    be0 other = this.f156139b.m141964k();
                    byte[] bArr = v12.f159682a;
                    Intrinsics.m151744j(be0VarM141964k, "<this>");
                    Intrinsics.m151744j(other, "other");
                    if (Intrinsics.m151739e(be0VarM141964k.m134366g(), other.m134366g()) && be0VarM141964k.m134368i() == other.m134368i() && Intrinsics.m151739e(be0VarM141964k.m134370k(), other.m134370k())) {
                        gm1VarM139827k = ph1VarM139451d.m139827k();
                    }
                }
            }
        }
        if (gm1VarM139827k != null) {
            this.f156147j = gm1VarM139827k;
            return true;
        }
        jm1.C21877b c21877b = this.f156142e;
        if ((c21877b == null || !c21877b.m137804b()) && (jm1Var = this.f156143f) != null) {
            return jm1Var.m137800a();
        }
        return true;
    }
}
