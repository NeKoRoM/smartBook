package p000a;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: renamed from: a.h5 */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C0081h5 extends AbstractC0120l4<C0181r5> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0123l7 f466a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0087i1 f467b;

    public C0081h5(InterfaceC0123l7 pageTitleApi, InterfaceC0087i1 sPayDataContract) {
        Intrinsics.m151744j(pageTitleApi, "pageTitleApi");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        this.f466a = pageTitleApi;
        this.f467b = sPayDataContract;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        return m60d((C0181r5) obj, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:20:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0071
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m60d(p000a.C0181r5 r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000a.C0240x4
            if (r0 == 0) goto L13
            r0 = r9
            a.x4 r0 = (p000a.C0240x4) r0
            int r1 = r0.f1281r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1281r = r1
            goto L18
        L13:
            a.x4 r0 = new a.x4
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f1279p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f1281r
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.String r8 = r0.f1278o
            java.util.Iterator r2 = r0.f1277n
            java.util.Map r4 = r0.f1276m
            a.h5 r5 = r0.f1275l
            kotlin.ResultKt.m150695b(r9)
            goto L69
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.m150695b(r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.util.List r8 = r8.f991a
            java.util.Iterator r8 = r8.iterator()
            r5 = r7
            r2 = r8
            r4 = r9
        L4a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r2.next()
            java.lang.String r8 = (java.lang.String) r8
            a.l7 r9 = r5.f466a
            r0.f1275l = r5
            r0.f1276m = r4
            r0.f1277n = r2
            r0.f1278o = r8
            r0.f1281r = r3
            java.lang.Object r9 = r9.m114a(r8, r0)
            if (r9 != r1) goto L69
            return r1
        L69:
            retrofit2.Response r9 = (retrofit2.Response) r9
            boolean r6 = r9.m165521e()
            if (r6 == 0) goto L4a
            java.lang.Object r9 = r9.m165518a()
            a.l0 r9 = (p000a.C0116l0) r9
            if (r9 == 0) goto L82
            org.jsoup.nodes.Document r9 = r9.f647a
            if (r9 == 0) goto L82
            java.lang.String r9 = r9.m164209y1()
            goto L83
        L82:
            r9 = 0
        L83:
            if (r9 != 0) goto L87
            java.lang.String r9 = ""
        L87:
            r4.put(r8, r9)
            goto L4a
        L8b:
            a.i1 r8 = r5.f467b
            r8.mo75a(r4)
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.C0081h5.m60d(a.r5, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
