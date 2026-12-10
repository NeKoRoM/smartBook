package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "writer", "", "forceQuoting", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Z)V", "", "v", "", "i", "(I)V", "", "j", "(J)V", "", "e", "(B)V", "", "l", "(S)V", "c", "Z", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SuppressAnimalSniffer
public final class ComposerForUnsignedNumbers extends Composer {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerForUnsignedNumbers(InternalJsonWriter writer, boolean z2) {
        super(writer);
        Intrinsics.m151744j(writer, "writer");
        this.forceQuoting = z2;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: e */
    public void mo160602e(byte v2) {
        boolean z2 = this.forceQuoting;
        String strM150709e = UByte.m150709e(UByte.m150706b(v2));
        if (z2) {
            mo160611n(strM150709e);
        } else {
            m160608k(strM150709e);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: i */
    public void mo160606i(int v2) {
        boolean z2 = this.forceQuoting;
        int iM150729b = UInt.m150729b(v2);
        if (z2) {
            mo160611n(Long.toString(((long) iM150729b) & 4294967295L, 10));
        } else {
            m160608k(Long.toString(((long) iM150729b) & 4294967295L, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: j */
    public void mo160607j(long v2) {
        boolean z2 = this.forceQuoting;
        long jM150752b = ULong.m150752b(v2);
        if (z2) {
            mo160611n(AbstractC25290j.m160756a(jM150752b, 10));
        } else {
            m160608k(AbstractC25291k.m160757a(jM150752b, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: l */
    public void mo160609l(short v2) {
        boolean z2 = this.forceQuoting;
        String strM150779e = UShort.m150779e(UShort.m150776b(v2));
        if (z2) {
            mo160611n(strM150779e);
        } else {
            m160608k(strM150779e);
        }
    }
}
