package com.kursx.smartbook.trial;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ComponentContext;
import com.arkivanov.decompose.ComponentContextFactory;
import com.arkivanov.decompose.router.stack.ChildStackFactoryKt;
import com.arkivanov.decompose.router.stack.StackNavigation;
import com.arkivanov.decompose.router.stack.StackNavigationKt;
import com.arkivanov.decompose.value.Value;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u000245B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R2\u0010\b\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\"\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00100\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010(R\u0014\u0010,\u001a\u00020*8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010+R\u0014\u0010/\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0001008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "componentContext", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/trial/TrialComponent$Output;", "", "Lcom/kursx/smartbook/trial/TrialComponent;", "onboarding", "<init>", "(Lcom/arkivanov/decompose/ComponentContext;Lkotlin/jvm/functions/Function2;)V", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "(Lcom/arkivanov/decompose/ComponentContext;Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;", "configuration", "Lcom/kursx/smartbook/trial/TrialRootComponent$Child;", "i", "(Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;Lcom/arkivanov/decompose/ComponentContext;)Lcom/kursx/smartbook/trial/TrialRootComponent$Child;", "output", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/trial/TrialComponent$Output;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "Lcom/arkivanov/decompose/router/stack/StackNavigation;", "c", "Lcom/arkivanov/decompose/router/stack/StackNavigation;", NotificationCompat.CATEGORY_NAVIGATION, "Lcom/arkivanov/decompose/value/Value;", "Lcom/arkivanov/decompose/router/stack/ChildStack;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/decompose/value/Value;", "j", "()Lcom/arkivanov/decompose/value/Value;", "childStack", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instanceKeeper", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lcom/arkivanov/decompose/ComponentContextFactory;", "a", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "componentContextFactory", "Configuration", "Child", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TrialRootComponent implements ComponentContext {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ ComponentContext f121107a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 onboarding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StackNavigation navigation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Value childStack;

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent$Child;", "", "<init>", "()V", "Trial", "Lcom/kursx/smartbook/trial/TrialRootComponent$Child$Trial;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Child {

        /* JADX INFO: loaded from: classes8.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent$Child$Trial;", "Lcom/kursx/smartbook/trial/TrialRootComponent$Child;", "Lcom/kursx/smartbook/trial/TrialComponent;", "component", "<init>", "(Lcom/kursx/smartbook/trial/TrialComponent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kursx/smartbook/trial/TrialComponent;", "()Lcom/kursx/smartbook/trial/TrialComponent;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class Trial extends Child {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final TrialComponent component;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Trial(TrialComponent component) {
                super(null);
                Intrinsics.m151744j(component, "component");
                this.component = component;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final TrialComponent getComponent() {
                return this.component;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Trial) && Intrinsics.m151739e(this.component, ((Trial) other).component);
            }

            public int hashCode() {
                return this.component.hashCode();
            }

            public String toString() {
                return "Trial(component=" + this.component + ")";
            }
        }

        private Child() {
        }

        public /* synthetic */ Child(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b3\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;", "", "<init>", "()V", "Companion", "Trial", "Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration$Trial;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @Serializable
    static abstract class Configuration {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a */
        private static final Lazy f121112a = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.kursx.smartbook.trial.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrialRootComponent.Configuration.m110943b();
            }
        });

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            private final /* synthetic */ KSerializer m110945a() {
                return (KSerializer) Configuration.f121112a.getValue();
            }

            @NotNull
            public final KSerializer<Configuration> serializer() {
                return m110945a();
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration$Trial;", "Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        @Serializable
        public static final /* data */ class Trial extends Configuration {

            @NotNull
            public static final Trial INSTANCE = new Trial();

            /* JADX INFO: renamed from: b */
            private static final /* synthetic */ Lazy f121113b = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.kursx.smartbook.trial.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrialRootComponent.Configuration.Trial.m110946b();
                }
            });

            private Trial() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ KSerializer m110946b() {
                return new ObjectSerializer("com.kursx.smartbook.trial.TrialRootComponent.Configuration.Trial", INSTANCE, new Annotation[0]);
            }

            /* JADX INFO: renamed from: e */
            private final /* synthetic */ KSerializer m110948e() {
                return (KSerializer) f121113b.getValue();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Trial);
            }

            public int hashCode() {
                return -2140251881;
            }

            @NotNull
            public final KSerializer<Trial> serializer() {
                return m110948e();
            }

            public String toString() {
                return "Trial";
            }
        }

        private Configuration() {
        }

        public /* synthetic */ Configuration(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ KSerializer m110943b() {
            return new SealedClassSerializer("com.kursx.smartbook.trial.TrialRootComponent.Configuration", Reflection.m151767b(Configuration.class), new KClass[]{Reflection.m151767b(Trial.class)}, new KSerializer[]{new ObjectSerializer("com.kursx.smartbook.trial.TrialRootComponent.Configuration.Trial", Trial.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrialRootComponent(ComponentContext componentContext, final StoreFactory storeFactory) {
        this(componentContext, new Function2() { // from class: com.kursx.smartbook.trial.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TrialRootComponent.m110935f(storeFactory, (ComponentContext) obj, (Function1) obj2);
            }
        });
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(storeFactory, "storeFactory");
    }

    public TrialRootComponent(ComponentContext componentContext, Function2 onboarding) {
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(onboarding, "onboarding");
        this.f121107a = componentContext;
        this.onboarding = onboarding;
        StackNavigation stackNavigationM55037a = StackNavigationKt.m55037a();
        this.navigation = stackNavigationM55037a;
        this.childStack = ChildStackFactoryKt.m55021d(this, stackNavigationM55037a, Configuration.INSTANCE.serializer(), Configuration.Trial.INSTANCE, null, false, new TrialRootComponent$childStack$1(this), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final TrialComponent m110935f(StoreFactory storeFactory, ComponentContext childContext, Function1 output) {
        Intrinsics.m151744j(childContext, "childContext");
        Intrinsics.m151744j(output, "output");
        return new TrialComponent(childContext, storeFactory, output);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final Child m110938i(Configuration configuration, ComponentContext componentContext) {
        if (configuration instanceof Configuration.Trial) {
            return new Child.Trial((TrialComponent) this.onboarding.invoke(componentContext, new TrialRootComponent$createChild$1(this)));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m110939k(TrialComponent.Output output) {
    }

    @Override // com.arkivanov.decompose.ComponentContextFactoryOwner
    /* JADX INFO: renamed from: a */
    public ComponentContextFactory getComponentContextFactory() {
        return this.f121107a.getComponentContextFactory();
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperOwner
    /* JADX INFO: renamed from: b */
    public InstanceKeeper getInstanceKeeper() {
        return this.f121107a.getInstanceKeeper();
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperOwner
    /* JADX INFO: renamed from: c */
    public StateKeeper getStateKeeper() {
        return this.f121107a.getStateKeeper();
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandlerOwner
    /* JADX INFO: renamed from: d */
    public BackHandler getBackHandler() {
        return this.f121107a.getBackHandler();
    }

    @Override // com.arkivanov.essenty.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f121107a.getLifecycle();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Value getChildStack() {
        return this.childStack;
    }
}
