package org.koin.core.instance;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.definition.BeanDefinition;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lorg/koin/core/instance/SingleInstanceFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/instance/InstanceFactory;", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "e", "()Ljava/lang/Object;", "Lorg/koin/core/instance/InstanceContext;", "context", "", "f", "(Lorg/koin/core/instance/InstanceContext;)Z", "a", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/lang/Object;", "value", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class SingleInstanceFactory<T> extends InstanceFactory<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInstanceFactory(BeanDefinition beanDefinition) {
        super(beanDefinition);
        Intrinsics.m151744j(beanDefinition, "beanDefinition");
    }

    /* JADX INFO: renamed from: e */
    private final Object m165036e() {
        Object obj = this.value;
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }

    @Override // org.koin.core.instance.InstanceFactory
    /* JADX INFO: renamed from: a */
    public Object mo165029a(InstanceContext context) {
        Intrinsics.m151744j(context, "context");
        return this.value == null ? super.mo165029a(context) : m165036e();
    }

    @Override // org.koin.core.instance.InstanceFactory
    /* JADX INFO: renamed from: b */
    public Object mo165021b(final InstanceContext context) {
        Intrinsics.m151744j(context, "context");
        KoinPlatformTools.f187486a.m165222h(this, new Function0<Unit>() { // from class: org.koin.core.instance.SingleInstanceFactory$get$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168757invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168757invoke() {
                if (this.f187318g.m165037f(context)) {
                    return;
                }
                SingleInstanceFactory singleInstanceFactory = this.f187318g;
                singleInstanceFactory.value = singleInstanceFactory.mo165029a(context);
            }
        });
        return m165036e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m165037f(InstanceContext context) {
        return this.value != null;
    }
}
