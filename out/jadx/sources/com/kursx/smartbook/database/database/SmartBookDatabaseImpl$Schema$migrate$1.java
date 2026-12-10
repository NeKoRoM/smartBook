package com.kursx.smartbook.database.database;

import app.cash.sqldelight.p011db.AfterVersion;
import app.cash.sqldelight.p011db.SqlDriver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.database.SmartBookDatabaseImpl$Schema$migrate$1", m151441f = "SmartBookDatabaseImpl.kt", m151442l = {321, 327}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SmartBookDatabaseImpl$Schema$migrate$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107444l;

    /* JADX INFO: renamed from: m */
    Object f107445m;

    /* JADX INFO: renamed from: n */
    Object f107446n;

    /* JADX INFO: renamed from: o */
    Object f107447o;

    /* JADX INFO: renamed from: p */
    int f107448p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f107449q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AfterVersion[] f107450r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ long f107451s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ SqlDriver f107452t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartBookDatabaseImpl$Schema$migrate$1(long j3, AfterVersion[] afterVersionArr, long j4, SqlDriver sqlDriver, Continuation continuation) {
        super(1, continuation);
        this.f107449q = j3;
        this.f107450r = afterVersionArr;
        this.f107451s = j4;
        this.f107452t = sqlDriver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SmartBookDatabaseImpl$Schema$migrate$1(this.f107449q, this.f107450r, this.f107451s, this.f107452t, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SmartBookDatabaseImpl$Schema$migrate$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a1 -> B:25:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.database.SmartBookDatabaseImpl$Schema$migrate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
