package org.koin.core.instance;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.InstanceCreationException;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u0000 \n*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0017B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lorg/koin/core/instance/InstanceFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lorg/koin/mp/Lockable;", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceContext;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "a", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lorg/koin/core/definition/BeanDefinition;", "c", "()Lorg/koin/core/definition/BeanDefinition;", "Companion", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class InstanceFactory<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BeanDefinition beanDefinition;

    public InstanceFactory(BeanDefinition beanDefinition) {
        Intrinsics.m151744j(beanDefinition, "beanDefinition");
        this.beanDefinition = beanDefinition;
    }

    /* JADX INFO: renamed from: a */
    public Object mo165029a(InstanceContext context) throws InstanceCreationException {
        Intrinsics.m151744j(context, "context");
        context.getLogger().m165039a("| (+) '" + this.beanDefinition + '\'');
        try {
            ParametersHolder parametersHolderM165027b = context.getParameters();
            if (parametersHolderM165027b == null) {
                parametersHolderM165027b = ParametersHolderKt.m165156a();
            }
            return this.beanDefinition.getDefinition().invoke(context.getScope(), parametersHolderM165027b);
        } catch (Exception e3) {
            String strM165220f = KoinPlatformTools.f187486a.m165220f(e3);
            context.getLogger().m165040c("* Instance creation error : could not create instance for '" + this.beanDefinition + "': " + strM165220f);
            throw new InstanceCreationException("Could not create instance for '" + this.beanDefinition + '\'', e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo165021b(InstanceContext context);

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BeanDefinition getBeanDefinition() {
        return this.beanDefinition;
    }

    public boolean equals(Object other) {
        InstanceFactory instanceFactory = other instanceof InstanceFactory ? (InstanceFactory) other : null;
        return Intrinsics.m151739e(this.beanDefinition, instanceFactory != null ? instanceFactory.beanDefinition : null);
    }

    public int hashCode() {
        return this.beanDefinition.hashCode();
    }
}
