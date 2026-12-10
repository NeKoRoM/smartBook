package org.koin.core.instance;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.scope.Scope;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0019\u001a\u00020\u000e2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR:\u0010\u001f\u001a&\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00028\u00000\u001bj\u0012\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00028\u0000`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lorg/koin/core/instance/ScopedInstanceFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/instance/InstanceFactory;", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceContext;", "context", "", "f", "(Lorg/koin/core/instance/InstanceContext;)Z", "Lorg/koin/core/scope/Scope;", "scope", "", "e", "(Lorg/koin/core/scope/Scope;)V", "a", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lorg/koin/core/scope/ScopeID;", "scopeID", "", C13467f5.f100128o, "g", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", "values", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ScopedInstanceFactory<T> extends InstanceFactory<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private HashMap values;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScopedInstanceFactory(BeanDefinition beanDefinition) {
        super(beanDefinition);
        Intrinsics.m151744j(beanDefinition, "beanDefinition");
        this.values = new HashMap();
    }

    @Override // org.koin.core.instance.InstanceFactory
    /* JADX INFO: renamed from: a */
    public Object mo165029a(InstanceContext context) {
        Intrinsics.m151744j(context, "context");
        if (this.values.get(context.getScope().getId()) == null) {
            return super.mo165029a(context);
        }
        Object obj = this.values.get(context.getScope().getId());
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException(("Scoped instance not found for " + context.getScope().getId() + " in " + getBeanDefinition()).toString());
    }

    @Override // org.koin.core.instance.InstanceFactory
    /* JADX INFO: renamed from: b */
    public Object mo165021b(final InstanceContext context) {
        Intrinsics.m151744j(context, "context");
        if (!Intrinsics.m151739e(context.getScope().getScopeQualifier(), getBeanDefinition().getScopeQualifier())) {
            throw new IllegalStateException(("Wrong Scope: trying to open instance for " + context.getScope().getId() + " in " + getBeanDefinition()).toString());
        }
        KoinPlatformTools.f187486a.m165222h(this, new Function0<Unit>() { // from class: org.koin.core.instance.ScopedInstanceFactory$get$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168756invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168756invoke() {
                if (this.f187315g.m165033f(context)) {
                    return;
                }
                this.f187315g.values.put(context.getScope().getId(), this.f187315g.mo165029a(context));
            }
        });
        Object obj = this.values.get(context.getScope().getId());
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException(("Scoped instance not found for " + context.getScope().getId() + " in " + getBeanDefinition()).toString());
    }

    /* JADX INFO: renamed from: e */
    public void m165032e(Scope scope) {
        if (scope != null) {
            Function1 onClose = getBeanDefinition().getCallbacks().getOnClose();
            if (onClose != null) {
                onClose.invoke(this.values.get(scope.getId()));
            }
            this.values.remove(scope.getId());
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m165033f(InstanceContext context) {
        Scope scope;
        return this.values.get((context == null || (scope = context.getScope()) == null) ? null : scope.getId()) != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m165034g(String scopeID, Object instance) {
        Intrinsics.m151744j(scopeID, "scopeID");
        Intrinsics.m151744j(instance, "instance");
        this.values.put(scopeID, instance);
    }
}
