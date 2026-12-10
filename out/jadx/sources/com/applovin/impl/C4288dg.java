package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.applovin.impl.dg */
/* JADX INFO: loaded from: classes6.dex */
public class C4288dg {

    /* JADX INFO: renamed from: a */
    private final PriorityBlockingQueue f53958a = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: b */
    private final C5018j f53959b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.dg$b */
    /* JADX INFO: loaded from: classes7.dex */
    static class b extends Thread {

        /* JADX INFO: renamed from: a */
        private final BlockingQueue f53960a;

        /* JADX INFO: renamed from: b */
        private final C5018j f53961b;

        private b(BlockingQueue blockingQueue, int i3, C5018j c5018j) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (c5018j == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f53960a = blockingQueue;
            this.f53961b = c5018j;
            setPriority(((Integer) c5018j.m52027a(C5097sj.f58863U)).intValue());
        }

        /* JADX INFO: renamed from: a */
        private HttpURLConnection m47294a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(cVar.f53963a).openConnection()));
            httpURLConnection.setRequestMethod(cVar.f53964b);
            httpURLConnection.setConnectTimeout(cVar.f53967f);
            httpURLConnection.setReadTimeout(cVar.f53967f);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.f53965c.isEmpty()) {
                for (Map.Entry entry : cVar.f53965c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }

        /* JADX INFO: renamed from: a */
        private void m47295a() throws Throwable {
            m47297b((c) this.f53960a.take());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m47296a(c cVar, d dVar) {
            cVar.f53968g.accept(dVar);
        }

        /* JADX WARN: Code duplicated, block: B:131:0x024c A[Catch: all -> 0x0256, TRY_LEAVE, TryCatch #19 {all -> 0x0256, blocks: (B:129:0x0234, B:131:0x024c), top: B:190:0x0234 }] */
        /* JADX WARN: Code duplicated, block: B:150:0x02a1  */
        /* JADX WARN: Code duplicated, block: B:161:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:179:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:197:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x00e9 A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #7 {all -> 0x00f3, blocks: (B:59:0x00d1, B:61:0x00e9, B:85:0x0120), top: B:169:0x00d1 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x013b  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v0 */
        /* JADX WARN: Type inference failed for: r15v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r15v16 */
        /* JADX WARN: Type inference failed for: r15v17 */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v19 */
        /* JADX WARN: Type inference failed for: r15v2, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r15v20 */
        /* JADX WARN: Type inference failed for: r15v3 */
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
        /* JADX INFO: renamed from: b */
        private void m47297b(final c cVar) throws Throwable {
            Throwable th;
            HttpURLConnection httpURLConnectionM47294a;
            ?? r15;
            Throwable th2;
            InputStream inputStream;
            long jElapsedRealtime;
            InputStream inputStream2;
            InputStream errorStream;
            byte[] bArrM47464a;
            byte[] bArrM47464a2;
            ?? r16;
            InputStream inputStream3;
            Throwable th3;
            HttpURLConnection httpURLConnectionM47294a2;
            byte[] bArrM47464a3;
            long jElapsedRealtime2;
            byte[] bArrM47464a4;
            byte[] bArr;
            byte[] bArr2;
            InputStream errorStream2;
            int responseCode = 0;
            if (!((Boolean) this.f53961b.m52027a(C5097sj.f59102z)).booleanValue()) {
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                try {
                    httpURLConnectionM47294a = m47294a(cVar);
                    try {
                        if (cVar.f53966d != null && cVar.f53966d.length > 0) {
                            httpURLConnectionM47294a.setDoOutput(true);
                            httpURLConnectionM47294a.setFixedLengthStreamingMode(cVar.f53966d.length);
                            if (((Boolean) this.f53961b.m52027a(C5097sj.f58720A)).booleanValue()) {
                                try {
                                    OutputStream outputStream = httpURLConnectionM47294a.getOutputStream();
                                    outputStream.write(cVar.f53966d);
                                    outputStream.close();
                                } catch (Throwable th4) {
                                    CollectionUtils.putStringIfValid("details", "outputStream", new HashMap());
                                    this.f53961b.m51997D().m49517a("NetworkCommunicationThread", "processRequest", th4);
                                    throw th4;
                                }
                            } else {
                                OutputStream outputStream2 = httpURLConnectionM47294a.getOutputStream();
                                outputStream2.write(cVar.f53966d);
                                outputStream2.close();
                            }
                        }
                        jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        responseCode = httpURLConnectionM47294a.getResponseCode();
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (responseCode > 0) {
                            C5018j c5018j = this.f53961b;
                            C5097sj c5097sj = C5097sj.f58720A;
                            try {
                                if (((Boolean) c5018j.m52027a(c5097sj)).booleanValue()) {
                                    try {
                                        InputStream inputStream4 = httpURLConnectionM47294a.getInputStream();
                                        try {
                                            bArrM47464a = AbstractC4313e4.m47464a(inputStream4, this.f53961b);
                                            inputStream3 = inputStream4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            HashMap map = new HashMap();
                                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map);
                                            this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map);
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                } else {
                                    InputStream inputStream5 = httpURLConnectionM47294a.getInputStream();
                                    bArrM47464a = AbstractC4313e4.m47464a(inputStream5, this.f53961b);
                                    inputStream3 = inputStream5;
                                }
                                bArrM47464a2 = null;
                                errorStream = null;
                                th = null;
                                r16 = inputStream3;
                            } catch (Throwable th7) {
                                th = th7;
                                r15 = c5097sj;
                                try {
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th);
                                    this.f53961b.m52003I();
                                    if (C5030n.m52216a()) {
                                        this.f53961b.m52003I().m52232d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                    }
                                    if (httpURLConnectionM47294a != null) {
                                        try {
                                            errorStream = httpURLConnectionM47294a.getErrorStream();
                                            try {
                                                bArrM47464a2 = AbstractC4313e4.m47464a(errorStream, this.f53961b);
                                                bArrM47464a = null;
                                                r16 = r15;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                inputStream2 = errorStream;
                                                try {
                                                    Throwable th9 = th;
                                                    if (((Boolean) this.f53961b.m52027a(C5097sj.f58720A)).booleanValue()) {
                                                        HashMap map2 = new HashMap();
                                                        CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map2);
                                                        this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map2);
                                                    }
                                                    errorStream = inputStream2;
                                                    th = th9;
                                                    bArrM47464a = null;
                                                    bArrM47464a2 = null;
                                                    r16 = r15;
                                                } catch (Throwable th10) {
                                                    th2 = th10;
                                                    inputStream = inputStream2;
                                                    AbstractC5325yp.m54223a((Closeable) r15, this.f53961b);
                                                    AbstractC5325yp.m54223a(inputStream, this.f53961b);
                                                    AbstractC5325yp.m54232a(httpURLConnectionM47294a, this.f53961b);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            inputStream2 = null;
                                        }
                                    } else {
                                        bArrM47464a = null;
                                        bArrM47464a2 = null;
                                        errorStream = null;
                                        r16 = r15;
                                    }
                                } catch (Throwable th12) {
                                    th2 = th12;
                                    inputStream = null;
                                }
                            }
                        } else {
                            bArrM47464a = null;
                            bArrM47464a2 = null;
                            errorStream = null;
                            th = null;
                            r16 = 0;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        r15 = 0;
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th);
                        this.f53961b.m52003I();
                        if (C5030n.m52216a()) {
                            this.f53961b.m52003I().m52232d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                        }
                        if (httpURLConnectionM47294a != null) {
                            errorStream = httpURLConnectionM47294a.getErrorStream();
                            bArrM47464a2 = AbstractC4313e4.m47464a(errorStream, this.f53961b);
                            bArrM47464a = null;
                            r16 = r15;
                        } else {
                            bArrM47464a = null;
                            bArrM47464a2 = null;
                            errorStream = null;
                            r16 = r15;
                        }
                        AbstractC5325yp.m54223a((Closeable) r16, this.f53961b);
                        AbstractC5325yp.m54223a(errorStream, this.f53961b);
                        AbstractC5325yp.m54232a(httpURLConnectionM47294a, this.f53961b);
                        final d dVarM47340a = d.m47325a().m47336a(responseCode).m47339a(bArrM47464a).m47341b(bArrM47464a2).m47337a(jElapsedRealtime - jElapsedRealtime3).m47338a(th).m47340a();
                        cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.zu
                            @Override // java.lang.Runnable
                            public final void run() {
                                C4288dg.b.m47298b(cVar, dVarM47340a);
                            }
                        });
                        return;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    httpURLConnectionM47294a = null;
                }
                AbstractC5325yp.m54223a((Closeable) r16, this.f53961b);
                AbstractC5325yp.m54223a(errorStream, this.f53961b);
                AbstractC5325yp.m54232a(httpURLConnectionM47294a, this.f53961b);
                final d dVarM47340a2 = d.m47325a().m47336a(responseCode).m47339a(bArrM47464a).m47341b(bArrM47464a2).m47337a(jElapsedRealtime - jElapsedRealtime3).m47338a(th).m47340a();
                cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.zu
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4288dg.b.m47298b(cVar, dVarM47340a2);
                    }
                });
                return;
            }
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            try {
                httpURLConnectionM47294a2 = m47294a(cVar);
                try {
                    if (cVar.f53966d != null && cVar.f53966d.length > 0) {
                        httpURLConnectionM47294a2.setDoOutput(true);
                        httpURLConnectionM47294a2.setFixedLengthStreamingMode(cVar.f53966d.length);
                        try {
                            OutputStream outputStream3 = httpURLConnectionM47294a2.getOutputStream();
                            try {
                                outputStream3.write(cVar.f53966d);
                                outputStream3.close();
                            } catch (Throwable th15) {
                                if (outputStream3 == null) {
                                    throw th15;
                                }
                                try {
                                    outputStream3.close();
                                    throw th15;
                                } catch (Throwable th16) {
                                    th15.addSuppressed(th16);
                                    throw th15;
                                }
                            }
                        } catch (Throwable th17) {
                            CollectionUtils.putStringIfValid("details", "outputStream", new HashMap());
                            this.f53961b.m51997D().m49517a("NetworkCommunicationThread", "processRequest", th17);
                            throw th17;
                        }
                    }
                    jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    responseCode = httpURLConnectionM47294a2.getResponseCode();
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (responseCode > 0) {
                        try {
                            InputStream inputStream6 = httpURLConnectionM47294a2.getInputStream();
                            try {
                                bArrM47464a3 = AbstractC4313e4.m47464a(inputStream6, this.f53961b);
                                if (inputStream6 != null) {
                                    try {
                                        inputStream6.close();
                                    } catch (Throwable th18) {
                                        th = th18;
                                        try {
                                            HashMap map3 = new HashMap();
                                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map3);
                                            this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map3);
                                            throw th;
                                        } catch (Throwable th19) {
                                            th3 = th19;
                                            try {
                                                jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th3);
                                                this.f53961b.m52003I();
                                                if (C5030n.m52216a()) {
                                                    this.f53961b.m52003I().m52232d("NetworkCommunicationThread", "Failed to make HTTP request", th3);
                                                }
                                                if (httpURLConnectionM47294a2 != null) {
                                                    try {
                                                        errorStream2 = httpURLConnectionM47294a2.getErrorStream();
                                                        try {
                                                            bArrM47464a4 = AbstractC4313e4.m47464a(errorStream2, this.f53961b);
                                                            if (errorStream2 != null) {
                                                                try {
                                                                    errorStream2.close();
                                                                } catch (Throwable th20) {
                                                                    th = th20;
                                                                    this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th3);
                                                                    HashMap map4 = new HashMap();
                                                                    CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map4);
                                                                    this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map4);
                                                                    bArr = bArrM47464a4;
                                                                    bArr2 = bArrM47464a3;
                                                                    AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
                                                                    final d dVarM47340a3 = d.m47325a().m47336a(responseCode).m47339a(bArr2).m47341b(bArr).m47337a(jElapsedRealtime2 - jElapsedRealtime4).m47338a(th3).m47340a();
                                                                    cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.yu
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            C4288dg.b.m47296a(cVar, dVarM47340a3);
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        } catch (Throwable th21) {
                                                            if (errorStream2 == null) {
                                                                throw th21;
                                                            }
                                                            try {
                                                                errorStream2.close();
                                                                throw th21;
                                                            } catch (Throwable th22) {
                                                                th21.addSuppressed(th22);
                                                                throw th21;
                                                            }
                                                            th = th;
                                                            bArrM47464a4 = null;
                                                            this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th3);
                                                            HashMap map5 = new HashMap();
                                                            CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map5);
                                                            this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map5);
                                                            bArr = bArrM47464a4;
                                                            bArr2 = bArrM47464a3;
                                                            AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
                                                            final d dVarM47340a4 = d.m47325a().m47336a(responseCode).m47339a(bArr2).m47341b(bArr).m47337a(jElapsedRealtime2 - jElapsedRealtime4).m47338a(th3).m47340a();
                                                            cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.yu
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    C4288dg.b.m47296a(cVar, dVarM47340a4);
                                                                }
                                                            });
                                                        }
                                                    } catch (Throwable th23) {
                                                        th = th23;
                                                        bArrM47464a4 = null;
                                                    }
                                                    bArr = bArrM47464a4;
                                                    bArr2 = bArrM47464a3;
                                                } else {
                                                    bArr2 = bArrM47464a3;
                                                    bArr = null;
                                                }
                                                AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
                                                final d dVarM47340a5 = d.m47325a().m47336a(responseCode).m47339a(bArr2).m47341b(bArr).m47337a(jElapsedRealtime2 - jElapsedRealtime4).m47338a(th3).m47340a();
                                                cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.yu
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C4288dg.b.m47296a(cVar, dVarM47340a5);
                                                    }
                                                });
                                            } catch (Throwable th24) {
                                                AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
                                                throw th24;
                                            }
                                        }
                                    }
                                }
                                bArr2 = bArrM47464a3;
                                bArr = null;
                                th3 = null;
                            } catch (Throwable th25) {
                                if (inputStream6 == null) {
                                    throw th25;
                                }
                                try {
                                    inputStream6.close();
                                    throw th25;
                                } catch (Throwable th26) {
                                    th25.addSuppressed(th26);
                                    throw th25;
                                }
                                th = th;
                                bArrM47464a3 = null;
                                HashMap map6 = new HashMap();
                                CollectionUtils.putStringIfValid("details", "responseDataInputStream", map6);
                                this.f53961b.m51997D().m49518a("NetworkCommunicationThread", "processRequest", th, map6);
                                throw th;
                            }
                        } catch (Throwable th27) {
                            th = th27;
                            bArrM47464a3 = null;
                        }
                    } else {
                        bArr = null;
                        th3 = null;
                        bArr2 = null;
                    }
                } catch (Throwable th28) {
                    th3 = th28;
                    bArrM47464a3 = null;
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f53961b.m52003I().m52229a("NetworkCommunicationThread", th3);
                    this.f53961b.m52003I();
                    if (C5030n.m52216a()) {
                        this.f53961b.m52003I().m52232d("NetworkCommunicationThread", "Failed to make HTTP request", th3);
                    }
                    if (httpURLConnectionM47294a2 != null) {
                        errorStream2 = httpURLConnectionM47294a2.getErrorStream();
                        bArrM47464a4 = AbstractC4313e4.m47464a(errorStream2, this.f53961b);
                        if (errorStream2 != null) {
                            errorStream2.close();
                        }
                        bArr = bArrM47464a4;
                        bArr2 = bArrM47464a3;
                    } else {
                        bArr2 = bArrM47464a3;
                        bArr = null;
                    }
                    AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
                    final d dVarM47340a6 = d.m47325a().m47336a(responseCode).m47339a(bArr2).m47341b(bArr).m47337a(jElapsedRealtime2 - jElapsedRealtime4).m47338a(th3).m47340a();
                    cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.yu
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4288dg.b.m47296a(cVar, dVarM47340a6);
                        }
                    });
                }
            } catch (Throwable th29) {
                th3 = th29;
                httpURLConnectionM47294a2 = null;
            }
            AbstractC5325yp.m54232a(httpURLConnectionM47294a2, this.f53961b);
            final d dVarM47340a7 = d.m47325a().m47336a(responseCode).m47339a(bArr2).m47341b(bArr).m47337a(jElapsedRealtime2 - jElapsedRealtime4).m47338a(th3).m47340a();
            cVar.f53969h.execute(new Runnable() { // from class: com.applovin.impl.yu
                @Override // java.lang.Runnable
                public final void run() {
                    C4288dg.b.m47296a(cVar, dVarM47340a7);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m47298b(c cVar, d dVar) {
            cVar.f53968g.accept(dVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    m47295a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dg$c */
    /* JADX INFO: loaded from: classes2.dex */
    public static class c implements Comparable {

        /* JADX INFO: renamed from: j */
        private static final AtomicInteger f53962j = new AtomicInteger();

        /* JADX INFO: renamed from: a */
        private final String f53963a;

        /* JADX INFO: renamed from: b */
        private final String f53964b;

        /* JADX INFO: renamed from: c */
        private final Map f53965c;

        /* JADX INFO: renamed from: d */
        private final byte[] f53966d;

        /* JADX INFO: renamed from: f */
        private final int f53967f;

        /* JADX INFO: renamed from: g */
        private final Consumer f53968g;

        /* JADX INFO: renamed from: h */
        private final Executor f53969h;

        /* JADX INFO: renamed from: i */
        private final int f53970i;

        /* JADX INFO: renamed from: com.applovin.impl.dg$c$a */
        /* JADX INFO: loaded from: classes11.dex */
        public static class a {

            /* JADX INFO: renamed from: a */
            private String f53971a;

            /* JADX INFO: renamed from: b */
            private String f53972b;

            /* JADX INFO: renamed from: c */
            private Map f53973c = new HashMap();

            /* JADX INFO: renamed from: d */
            private byte[] f53974d;

            /* JADX INFO: renamed from: e */
            private int f53975e;

            /* JADX INFO: renamed from: f */
            private Consumer f53976f;

            /* JADX INFO: renamed from: g */
            private Executor f53977g;

            /* JADX INFO: renamed from: a */
            public a m47316a(int i3) {
                this.f53975e = i3;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47317a(Consumer consumer) {
                this.f53976f = consumer;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47318a(String str) {
                this.f53971a = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47319a(String str, String str2) {
                this.f53973c.put(str, str2);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47320a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.f53973c = map;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47321a(Executor executor) {
                this.f53977g = executor;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47322a(byte[] bArr) {
                this.f53974d = bArr;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public c m47323a() {
                return new c(this);
            }

            /* JADX INFO: renamed from: b */
            public a m47324b(String str) {
                this.f53972b = str;
                return this;
            }
        }

        private c(a aVar) {
            this.f53963a = aVar.f53971a;
            this.f53964b = aVar.f53972b;
            this.f53965c = aVar.f53973c != null ? aVar.f53973c : Collections.emptyMap();
            this.f53966d = aVar.f53974d;
            this.f53967f = aVar.f53975e;
            this.f53968g = aVar.f53976f;
            this.f53969h = aVar.f53977g;
            this.f53970i = f53962j.incrementAndGet();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f53970i - cVar.f53970i;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dg$d */
    /* JADX INFO: loaded from: classes11.dex */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final int f53978a;

        /* JADX INFO: renamed from: b */
        private final byte[] f53979b;

        /* JADX INFO: renamed from: c */
        private final byte[] f53980c;

        /* JADX INFO: renamed from: d */
        private final long f53981d;

        /* JADX INFO: renamed from: e */
        private final Throwable f53982e;

        /* JADX INFO: renamed from: com.applovin.impl.dg$d$a */
        /* JADX INFO: loaded from: classes3.dex */
        public static class a {

            /* JADX INFO: renamed from: a */
            private int f53983a;

            /* JADX INFO: renamed from: b */
            private byte[] f53984b;

            /* JADX INFO: renamed from: c */
            private byte[] f53985c;

            /* JADX INFO: renamed from: d */
            private long f53986d;

            /* JADX INFO: renamed from: e */
            private Throwable f53987e;

            /* JADX INFO: renamed from: a */
            public a m47336a(int i3) {
                this.f53983a = i3;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47337a(long j3) {
                this.f53986d = j3;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47338a(Throwable th) {
                this.f53987e = th;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m47339a(byte[] bArr) {
                this.f53984b = bArr;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public d m47340a() {
                return new d(this);
            }

            /* JADX INFO: renamed from: b */
            public a m47341b(byte[] bArr) {
                this.f53985c = bArr;
                return this;
            }
        }

        private d(a aVar) {
            this.f53978a = aVar.f53983a;
            this.f53979b = aVar.f53984b;
            this.f53980c = aVar.f53985c;
            this.f53981d = aVar.f53986d;
            this.f53982e = aVar.f53987e;
        }

        /* JADX INFO: renamed from: a */
        public static a m47325a() {
            return new a();
        }

        /* JADX INFO: renamed from: b */
        public int m47326b() {
            return this.f53978a;
        }

        /* JADX INFO: renamed from: c */
        public int m47327c() throws Throwable {
            Throwable th = this.f53982e;
            if (th == null) {
                return this.f53978a;
            }
            throw th;
        }

        /* JADX INFO: renamed from: d */
        public byte[] m47328d() throws Throwable {
            Throwable th = this.f53982e;
            if (th == null) {
                return this.f53979b;
            }
            throw th;
        }

        /* JADX INFO: renamed from: e */
        public long m47329e() {
            return this.f53981d;
        }

        /* JADX INFO: renamed from: f */
        public byte[] m47330f() {
            return this.f53980c;
        }
    }

    public C4288dg(C5018j c5018j) {
        this.f53959b = c5018j;
    }

    /* JADX INFO: renamed from: a */
    public void m47292a() {
        for (int i3 = 0; i3 < ((Integer) this.f53959b.m52027a(C5097sj.f58856T)).intValue(); i3++) {
            new b(this.f53958a, i3, this.f53959b).start();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47293a(c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.f53958a.add(cVar);
    }
}
