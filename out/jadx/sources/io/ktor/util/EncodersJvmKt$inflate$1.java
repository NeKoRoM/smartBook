package io.ktor.util;

import com.json.InterfaceC13347c3;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.EncodersJvmKt$inflate$1", m151441f = "EncodersJvm.kt", m151442l = {68, 85, 163, 166, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 123}, m151443m = "invokeSuspend")
final class EncodersJvmKt$inflate$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f169183l;

    /* JADX INFO: renamed from: m */
    Object f169184m;

    /* JADX INFO: renamed from: n */
    Object f169185n;

    /* JADX INFO: renamed from: o */
    Object f169186o;

    /* JADX INFO: renamed from: p */
    Object f169187p;

    /* JADX INFO: renamed from: q */
    Object f169188q;

    /* JADX INFO: renamed from: r */
    short f169189r;

    /* JADX INFO: renamed from: s */
    byte f169190s;

    /* JADX INFO: renamed from: t */
    byte f169191t;

    /* JADX INFO: renamed from: u */
    long f169192u;

    /* JADX INFO: renamed from: v */
    int f169193v;

    /* JADX INFO: renamed from: w */
    int f169194w;

    /* JADX INFO: renamed from: x */
    private /* synthetic */ Object f169195x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ boolean f169196y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ ByteReadChannel f169197z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EncodersJvmKt$inflate$1(boolean z2, ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.f169196y = z2;
        this.f169197z = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EncodersJvmKt$inflate$1 encodersJvmKt$inflate$1 = new EncodersJvmKt$inflate$1(this.f169196y, this.f169197z, continuation);
        encodersJvmKt$inflate$1.f169195x = obj;
        return encodersJvmKt$inflate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((EncodersJvmKt$inflate$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x02b5 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:7:0x0036, B:104:0x0375, B:98:0x034d, B:100:0x0353, B:105:0x038d, B:107:0x0391, B:109:0x0399, B:111:0x03b7, B:114:0x03bc, B:115:0x03e0, B:116:0x03e1, B:117:0x03e8, B:118:0x03e9, B:119:0x040c, B:120:0x040d, B:124:0x0427, B:125:0x042e, B:12:0x0060, B:89:0x031b, B:81:0x02ea, B:83:0x02f0, B:85:0x02f6, B:90:0x0334, B:73:0x02ad, B:75:0x02b5, B:78:0x02d0, B:80:0x02d8, B:91:0x0339, B:93:0x033f, B:96:0x0346, B:97:0x0347, B:15:0x0082), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x02d8 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:7:0x0036, B:104:0x0375, B:98:0x034d, B:100:0x0353, B:105:0x038d, B:107:0x0391, B:109:0x0399, B:111:0x03b7, B:114:0x03bc, B:115:0x03e0, B:116:0x03e1, B:117:0x03e8, B:118:0x03e9, B:119:0x040c, B:120:0x040d, B:124:0x0427, B:125:0x042e, B:12:0x0060, B:89:0x031b, B:81:0x02ea, B:83:0x02f0, B:85:0x02f6, B:90:0x0334, B:73:0x02ad, B:75:0x02b5, B:78:0x02d0, B:80:0x02d8, B:91:0x0339, B:93:0x033f, B:96:0x0346, B:97:0x0347, B:15:0x0082), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02f0 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:7:0x0036, B:104:0x0375, B:98:0x034d, B:100:0x0353, B:105:0x038d, B:107:0x0391, B:109:0x0399, B:111:0x03b7, B:114:0x03bc, B:115:0x03e0, B:116:0x03e1, B:117:0x03e8, B:118:0x03e9, B:119:0x040c, B:120:0x040d, B:124:0x0427, B:125:0x042e, B:12:0x0060, B:89:0x031b, B:81:0x02ea, B:83:0x02f0, B:85:0x02f6, B:90:0x0334, B:73:0x02ad, B:75:0x02b5, B:78:0x02d0, B:80:0x02d8, B:91:0x0339, B:93:0x033f, B:96:0x0346, B:97:0x0347, B:15:0x0082), top: B:136:0x000d }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0373 -> B:104:0x0375). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x02d6 -> B:73:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02d8 -> B:81:0x02ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0316 -> B:89:0x031b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt$inflate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
