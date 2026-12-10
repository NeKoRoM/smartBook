package com.kursx.smartbook.parallator;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.ParallatorActivity$chooser$1$1", m151441f = "ParallatorActivity.kt", m151442l = {336}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ParallatorActivity$chooser$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112314l;

    /* JADX INFO: renamed from: m */
    Object f112315m;

    /* JADX INFO: renamed from: n */
    Object f112316n;

    /* JADX INFO: renamed from: o */
    int f112317o;

    /* JADX INFO: renamed from: p */
    int f112318p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f112319q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ List f112320r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ParallatorActivity f112321s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ boolean f112322t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParallatorActivity$chooser$1$1(List list, ParallatorActivity parallatorActivity, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f112320r = list;
        this.f112321s = parallatorActivity;
        this.f112322t = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final File m104801i(ParallatorActivity parallatorActivity, String str) {
        return new File(parallatorActivity.getCacheDir(), str);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParallatorActivity$chooser$1$1 parallatorActivity$chooser$1$1 = new ParallatorActivity$chooser$1$1(this.f112320r, this.f112321s, this.f112322t, continuation);
        parallatorActivity$chooser$1$1.f112319q = obj;
        return parallatorActivity$chooser$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParallatorActivity$chooser$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e5 A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f3 A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fd A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0113 A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x012c A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0130 A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013b A[Catch: SecurityException -> 0x0125, IOException -> 0x0127, TryCatch #4 {IOException -> 0x0127, SecurityException -> 0x0125, blocks: (B:26:0x00e1, B:28:0x00e5, B:30:0x00f3, B:32:0x00fd, B:33:0x010d, B:35:0x0113, B:44:0x012c, B:45:0x0130, B:46:0x0137, B:48:0x013e, B:47:0x013b, B:23:0x00d8), top: B:60:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00de -> B:60:0x00e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x00e5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.parallator.ParallatorActivity$chooser$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
