package io.ktor.utils.p391io;

import com.google.android.gms.drive.DriveStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {DriveStatusCodes.DRIVE_RESOURCE_NOT_AVAILABLE}, m151443m = "write$suspendImpl")
final class ByteBufferChannel$write$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169608l;

    /* JADX INFO: renamed from: m */
    Object f169609m;

    /* JADX INFO: renamed from: n */
    int f169610n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169611o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169612p;

    /* JADX INFO: renamed from: q */
    int f169613q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$write$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169612p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169611o = obj;
        this.f169613q |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148352d2(this.f169612p, 0, null, this);
    }
}
