package com.kursx.smartbook.known.words.component;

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
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002ABB\u0093\u0001\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012;\u0010\r\u001a7\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\f0\u0005\u00129\u0010\u0010\u001a5\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\u000f0\u0005¢\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!RI\u0010\r\u001a7\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#RG\u0010\u0010\u001a5\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\u000f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R'\u0010/\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00180*0)8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u0002048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u00105R\u0014\u00109\u001a\u0002078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u00108R\u0014\u0010<\u001a\u00020:8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010=8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "", "initialLanguage", "componentContext", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "language", "Lkotlin/Function1;", "Lcom/kursx/smartbook/known/words/component/KnownWordsComponent$Output;", "", "Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;", "knownWords", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "addKnownWords", "<init>", "(Ljava/lang/String;Lcom/arkivanov/decompose/ComponentContext;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "(Ljava/lang/String;Lcom/arkivanov/decompose/ComponentContext;Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;", "configuration", "Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", "l", "(Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;Lcom/arkivanov/decompose/ComponentContext;)Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", "output", "o", "(Lcom/kursx/smartbook/known/words/component/KnownWordsComponent$Output;)V", C13832nb.f102296q, "(Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/decompose/router/stack/StackNavigation;", "e", "Lcom/arkivanov/decompose/router/stack/StackNavigation;", NotificationCompat.CATEGORY_NAVIGATION, "Lcom/arkivanov/decompose/value/Value;", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "f", "Lcom/arkivanov/decompose/value/Value;", "m", "()Lcom/arkivanov/decompose/value/Value;", "childStack", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instanceKeeper", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lcom/arkivanov/decompose/ComponentContextFactory;", "a", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "componentContextFactory", "Configuration", "Child", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RootComponent implements ComponentContext {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ ComponentContext f110776a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String initialLanguage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function3 knownWords;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function3 addKnownWords;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final StackNavigation navigation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Value childStack;

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", "", "<init>", "()V", "KnownWords", "AddKnownWords", "Lcom/kursx/smartbook/known/words/component/RootComponent$Child$AddKnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Child$KnownWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Child {

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Child$AddKnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "component", "<init>", "(Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "()Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class AddKnownWords extends Child {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final AddKnownWordsComponent component;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddKnownWords(AddKnownWordsComponent component) {
                super(null);
                Intrinsics.m151744j(component, "component");
                this.component = component;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final AddKnownWordsComponent getComponent() {
                return this.component;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AddKnownWords) && Intrinsics.m151739e(this.component, ((AddKnownWords) other).component);
            }

            public int hashCode() {
                return this.component.hashCode();
            }

            public String toString() {
                return "AddKnownWords(component=" + this.component + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Child$KnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", "Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;", "component", "<init>", "(Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;", "()Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class KnownWords extends Child {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final KnownWordsComponent component;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KnownWords(KnownWordsComponent component) {
                super(null);
                Intrinsics.m151744j(component, "component");
                this.component = component;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final KnownWordsComponent getComponent() {
                return this.component;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof KnownWords) && Intrinsics.m151739e(this.component, ((KnownWords) other).component);
            }

            public int hashCode() {
                return this.component.hashCode();
            }

            public String toString() {
                return "KnownWords(component=" + this.component + ")";
            }
        }

        private Child() {
        }

        public /* synthetic */ Child(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;", "", "<init>", "()V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Companion", "KnownWords", "AddKnownWords", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$AddKnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @Serializable
    static abstract class Configuration {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a */
        private static final Lazy f110784a = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.kursx.smartbook.known.words.component.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootComponent.Configuration.m103797b();
            }
        });

        /* JADX INFO: loaded from: classes12.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$AddKnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;", "", "language", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$AddKnownWords;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Companion", "$serializer", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        @Serializable
        public static final class AddKnownWords extends Configuration {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: loaded from: classes4.dex */
            @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$AddKnownWords$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$AddKnownWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<AddKnownWords> serializer() {
                    return RootComponent$Configuration$AddKnownWords$$serializer.f110786a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AddKnownWords(int i3, String str, SerializationConstructorMarker serializationConstructorMarker) {
                super(i3, serializationConstructorMarker);
                if (1 != (i3 & 1)) {
                    PluginExceptionsKt.m160228a(i3, 1, RootComponent$Configuration$AddKnownWords$$serializer.f110786a.getDescriptor());
                }
                this.language = str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddKnownWords(String language) {
                super(null);
                Intrinsics.m151744j(language, "language");
                this.language = language;
            }

            /* JADX INFO: renamed from: f */
            public static final /* synthetic */ void m103800f(AddKnownWords self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Configuration.m103799d(self, output, serialDesc);
                output.mo160001p(serialDesc, 0, self.language);
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            private final /* synthetic */ KSerializer m103804a() {
                return (KSerializer) Configuration.f110784a.getValue();
            }

            @NotNull
            public final KSerializer<Configuration> serializer() {
                return m103804a();
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;", "", "language", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Companion", "$serializer", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        @Serializable
        public static final class KnownWords extends Configuration {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String language;

            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<KnownWords> serializer() {
                    return RootComponent$Configuration$KnownWords$$serializer.f110790a;
                }
            }

            public /* synthetic */ KnownWords(int i3, String str, SerializationConstructorMarker serializationConstructorMarker) {
                super(i3, serializationConstructorMarker);
                if ((i3 & 1) == 0) {
                    this.language = null;
                } else {
                    this.language = str;
                }
            }

            public KnownWords(String str) {
                super(null);
                this.language = str;
            }

            /* JADX INFO: renamed from: f */
            public static final /* synthetic */ void m103805f(KnownWords self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Configuration.m103799d(self, output, serialDesc);
                if (!output.mo160002q(serialDesc, 0) && self.language == null) {
                    return;
                }
                output.mo160009y(serialDesc, 0, StringSerializer.f182747a, self.language);
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        private Configuration() {
        }

        public /* synthetic */ Configuration(int i3, SerializationConstructorMarker serializationConstructorMarker) {
        }

        public /* synthetic */ Configuration(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ KSerializer m103797b() {
            return new SealedClassSerializer("com.kursx.smartbook.known.words.component.RootComponent.Configuration", Reflection.m151767b(Configuration.class), new KClass[]{Reflection.m151767b(AddKnownWords.class), Reflection.m151767b(KnownWords.class)}, new KSerializer[]{RootComponent$Configuration$AddKnownWords$$serializer.f110786a, RootComponent$Configuration$KnownWords$$serializer.f110790a}, new Annotation[0]);
        }

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ void m103799d(Configuration self, CompositeEncoder output, SerialDescriptor serialDesc) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RootComponent(String str, ComponentContext componentContext, final StoreFactory storeFactory) {
        this(str, componentContext, new Function3() { // from class: com.kursx.smartbook.known.words.component.c
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RootComponent.m103785g(storeFactory, (String) obj, (ComponentContext) obj2, (Function1) obj3);
            }
        }, new Function3() { // from class: com.kursx.smartbook.known.words.component.d
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RootComponent.m103786h(storeFactory, (String) obj, (ComponentContext) obj2, (Function1) obj3);
            }
        });
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(storeFactory, "storeFactory");
    }

    public RootComponent(String str, ComponentContext componentContext, Function3 knownWords, Function3 addKnownWords) {
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(knownWords, "knownWords");
        Intrinsics.m151744j(addKnownWords, "addKnownWords");
        this.f110776a = componentContext;
        this.initialLanguage = str;
        this.knownWords = knownWords;
        this.addKnownWords = addKnownWords;
        StackNavigation stackNavigationM55037a = StackNavigationKt.m55037a();
        this.navigation = stackNavigationM55037a;
        this.childStack = ChildStackFactoryKt.m55021d(this, stackNavigationM55037a, Configuration.INSTANCE.serializer(), new Configuration.KnownWords(str), null, false, new RootComponent$childStack$1(this), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final KnownWordsComponent m103785g(StoreFactory storeFactory, String str, ComponentContext childContext, Function1 output) {
        Intrinsics.m151744j(childContext, "childContext");
        Intrinsics.m151744j(output, "output");
        return new KnownWordsComponent(str, childContext, storeFactory, output);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final AddKnownWordsComponent m103786h(StoreFactory storeFactory, String language, ComponentContext childContext, Function1 output) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(childContext, "childContext");
        Intrinsics.m151744j(output, "output");
        return new AddKnownWordsComponent(language, childContext, storeFactory, output);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Child m103790l(Configuration configuration, ComponentContext componentContext) {
        if (configuration instanceof Configuration.KnownWords) {
            return new Child.KnownWords((KnownWordsComponent) this.knownWords.invoke(((Configuration.KnownWords) configuration).getLanguage(), componentContext, new RootComponent$createChild$1(this)));
        }
        if (configuration instanceof Configuration.AddKnownWords) {
            return new Child.AddKnownWords((AddKnownWordsComponent) this.addKnownWords.invoke(((Configuration.AddKnownWords) configuration).getLanguage(), componentContext, new RootComponent$createChild$2(this)));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m103791n(AddKnownWordsComponent.Output output) {
        if (output instanceof AddKnownWordsComponent.Output.NavigateBack) {
            this.navigation.mo55032a(new Function1<List<? extends Configuration>, List<? extends Configuration>>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onAddKnownWordsOutput$$inlined$pop$default$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final List invoke(List stack) {
                    List listN0;
                    Intrinsics.m151744j(stack, "stack");
                    List list = stack.size() > 1 ? stack : null;
                    return (list == null || (listN0 = CollectionsKt.m151134n0(list, 1)) == null) ? stack : listN0;
                }
            }, new Function2<List<? extends Configuration>, List<? extends Configuration>, Unit>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onAddKnownWordsOutput$$inlined$pop$default$2
                /* JADX INFO: renamed from: b */
                public final void m103813b(List newStack, List oldStack) {
                    Intrinsics.m151744j(newStack, "newStack");
                    Intrinsics.m151744j(oldStack, "oldStack");
                    newStack.size();
                    oldStack.size();
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103813b((List) obj, (List) obj2);
                    return Unit.f175455a;
                }
            });
        } else {
            if (!(output instanceof AddKnownWordsComponent.Output.RefreshWords)) {
                throw new NoWhenBranchMatchedException();
            }
            StackNavigation stackNavigation = this.navigation;
            final Configuration.KnownWords knownWords = new Configuration.KnownWords(((AddKnownWordsComponent.Output.RefreshWords) output).getLanguage());
            stackNavigation.mo55032a(new Function1<List<? extends Configuration>, List<? extends Configuration>>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onAddKnownWordsOutput$$inlined$push$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final List invoke(List it) {
                    Intrinsics.m151744j(it, "it");
                    return CollectionsKt.m151107U0(it, knownWords);
                }
            }, new Function2<List<? extends Configuration>, List<? extends Configuration>, Unit>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onAddKnownWordsOutput$$inlined$push$default$2
                /* JADX INFO: renamed from: b */
                public final void m103815b(List list, List list2) {
                    Intrinsics.m151744j(list, "<anonymous parameter 0>");
                    Intrinsics.m151744j(list2, "<anonymous parameter 1>");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103815b((List) obj, (List) obj2);
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m103792o(KnownWordsComponent.Output output) {
        if (!(output instanceof KnownWordsComponent.Output.ShowInput)) {
            throw new NoWhenBranchMatchedException();
        }
        StackNavigation stackNavigation = this.navigation;
        final Configuration.AddKnownWords addKnownWords = new Configuration.AddKnownWords(((KnownWordsComponent.Output.ShowInput) output).getLanguage());
        stackNavigation.mo55032a(new Function1<List<? extends Configuration>, List<? extends Configuration>>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onKnownWordsOutput$$inlined$push$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(List it) {
                Intrinsics.m151744j(it, "it");
                return CollectionsKt.m151107U0(it, addKnownWords);
            }
        }, new Function2<List<? extends Configuration>, List<? extends Configuration>, Unit>() { // from class: com.kursx.smartbook.known.words.component.RootComponent$onKnownWordsOutput$$inlined$push$default$2
            /* JADX INFO: renamed from: b */
            public final void m103817b(List list, List list2) {
                Intrinsics.m151744j(list, "<anonymous parameter 0>");
                Intrinsics.m151744j(list2, "<anonymous parameter 1>");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m103817b((List) obj, (List) obj2);
                return Unit.f175455a;
            }
        });
    }

    @Override // com.arkivanov.decompose.ComponentContextFactoryOwner
    /* JADX INFO: renamed from: a */
    public ComponentContextFactory getComponentContextFactory() {
        return this.f110776a.getComponentContextFactory();
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperOwner
    /* JADX INFO: renamed from: b */
    public InstanceKeeper getInstanceKeeper() {
        return this.f110776a.getInstanceKeeper();
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperOwner
    /* JADX INFO: renamed from: c */
    public StateKeeper getStateKeeper() {
        return this.f110776a.getStateKeeper();
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandlerOwner
    /* JADX INFO: renamed from: d */
    public BackHandler getBackHandler() {
        return this.f110776a.getBackHandler();
    }

    @Override // com.arkivanov.essenty.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f110776a.getLifecycle();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Value getChildStack() {
        return this.childStack;
    }
}
