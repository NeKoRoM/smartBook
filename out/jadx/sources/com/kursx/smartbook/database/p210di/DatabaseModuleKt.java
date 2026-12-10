package com.kursx.smartbook.database.p210di;

import app.cash.sqldelight.p011db.SqlDriver;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.Database_androidKt;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.database.dao.DelightBookStatisticsDao;
import com.kursx.smartbook.database.dao.DelightDividingDao;
import com.kursx.smartbook.database.dao.DelightEmphasisDao;
import com.kursx.smartbook.database.dao.DelightKnownWordsDao;
import com.kursx.smartbook.database.dao.DelightNotTranslatableDao;
import com.kursx.smartbook.database.dao.DelightNotificationDao;
import com.kursx.smartbook.database.dao.DelightOfflineTranslationDao;
import com.kursx.smartbook.database.dao.DelightReadingTimeDao;
import com.kursx.smartbook.database.dao.DelightRecommendationsDao;
import com.kursx.smartbook.database.dao.DelightRewordReferenceDao;
import com.kursx.smartbook.database.dao.DelightTextTranslationDao;
import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.database.dao.EmphasisDao;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.NotTranslatableDao;
import com.kursx.smartbook.database.dao.NotificationDao;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.database.dao.RewordReferenceDao;
import com.kursx.smartbook.database.dao.TextTranslationDao;
import com.kursx.smartbook.database.p210di.DatabaseModuleKt;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lapp/cash/sqldelight/db/SqlDriver;", "driver", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "t", "(Lapp/cash/sqldelight/db/SqlDriver;)Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lorg/koin/core/module/Module;", "a", "Lorg/koin/core/module/Module;", "N", "()Lorg/koin/core/module/Module;", "databaseModule", "database_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DatabaseModuleKt {

    /* JADX INFO: renamed from: a */
    private static final Module f107521a = ModuleDSLKt.m165203b(false, new Function1() { // from class: i0.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DatabaseModuleKt.m101283u((Module) obj);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final TextTranslationDao m101249A(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightTextTranslationDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final NotTranslatableRepository m101250B(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new NotTranslatableRepository((NotTranslatableDao) single.m165188e(Reflection.m151767b(NotTranslatableDao.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final TextTranslationRepository m101251C(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new TextTranslationRepository((TextTranslationDao) single.m165188e(Reflection.m151767b(TextTranslationDao.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final OfflineTranslationRepository m101252D(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new OfflineTranslationRepository((OfflineTranslationDao) single.m165188e(Reflection.m151767b(OfflineTranslationDao.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final KnownWordsRepository m101253E(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new KnownWordsRepositoryImpl((CoroutineScope) single.m165188e(Reflection.m151767b(CoroutineScope.class), null, null), (KnownWordsDao) single.m165188e(Reflection.m151767b(KnownWordsDao.class), null, null), (Preferences) single.m165188e(Reflection.m151767b(Preferences.class), null, null), (RemoteConfig) single.m165188e(Reflection.m151767b(RemoteConfig.class), null, null), (SqlDriver) single.m165188e(Reflection.m151767b(SqlDriver.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final CoroutineDispatcher m101254F(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return Dispatchers.m158454b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final NotificationDao m101255G(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightNotificationDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final BookStatisticsDao m101256H(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightBookStatisticsDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final DividingDao m101257I(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightDividingDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final EmphasisDao m101258J(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightEmphasisDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final KnownWordsDao m101259K(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightKnownWordsDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final NotTranslatableDao m101260L(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightNotTranslatableDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final OfflineTranslationDao m101261M(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightOfflineTranslationDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: renamed from: N */
    public static final Module m101262N() {
        return f107521a;
    }

    /* JADX INFO: renamed from: t */
    public static final SmartBookDatabase m101282t(SqlDriver driver) {
        Intrinsics.m151744j(driver, "driver");
        return SmartBookDatabase.INSTANCE.m101135b(driver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m101283u(Module module) {
        Intrinsics.m151744j(module, "$this$module");
        Function2 function2 = new Function2() { // from class: i0.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101284v((Scope) obj, (ParametersHolder) obj2);
            }
        };
        ScopeRegistry.Companion companion = ScopeRegistry.INSTANCE;
        InstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(SqlDriver.class), null, function2, Kind.Factory, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function3 = new Function2() { // from class: i0.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101285w((Scope) obj, (ParametersHolder) obj2);
            }
        };
        StringQualifier stringQualifierM165179a = companion.m165179a();
        Kind kind = Kind.Singleton;
        SingleInstanceFactory singleInstanceFactory = new SingleInstanceFactory(new BeanDefinition(stringQualifierM165179a, Reflection.m151767b(SmartBookDatabase.class), null, function3, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory);
        Function2 function4 = new Function2() { // from class: i0.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101254F((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(CoroutineDispatcher.class), null, function4, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory2);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function5 = new Function2() { // from class: i0.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101255G((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(NotificationDao.class), null, function5, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory3);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory3);
        Function2 function6 = new Function2() { // from class: i0.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101256H((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory4 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(BookStatisticsDao.class), null, function6, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory4);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function7 = new Function2() { // from class: i0.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101257I((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory5 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(DividingDao.class), null, function7, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory5);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory5);
        Function2 function8 = new Function2() { // from class: i0.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101258J((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory6 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(EmphasisDao.class), null, function8, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory6);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function9 = new Function2() { // from class: i0.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101259K((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory7 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(KnownWordsDao.class), null, function9, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory7);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory7);
        Function2 function10 = new Function2() { // from class: i0.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101260L((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory8 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(NotTranslatableDao.class), null, function10, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory8);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        Function2 function11 = new Function2() { // from class: i0.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101261M((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory9 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(OfflineTranslationDao.class), null, function11, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory9);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory9);
        Function2 function12 = new Function2() { // from class: i0.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101286x((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory10 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(ReadingTimeDao.class), null, function12, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory10);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        Function2 function13 = new Function2() { // from class: i0.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101287y((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory11 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(RecommendationsDao.class), null, function13, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory11);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory11);
        }
        new KoinDefinition(module, singleInstanceFactory11);
        Function2 function14 = new Function2() { // from class: i0.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101288z((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory12 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(RewordReferenceDao.class), null, function14, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory12);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory12);
        }
        new KoinDefinition(module, singleInstanceFactory12);
        Function2 function15 = new Function2() { // from class: i0.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101249A((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory13 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(TextTranslationDao.class), null, function15, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory13);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory13);
        }
        new KoinDefinition(module, singleInstanceFactory13);
        Function2 function16 = new Function2() { // from class: i0.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101250B((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory14 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(NotTranslatableRepository.class), null, function16, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory14);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory14);
        }
        new KoinDefinition(module, singleInstanceFactory14);
        Function2 function17 = new Function2() { // from class: i0.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101251C((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory15 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(TextTranslationRepository.class), null, function17, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory15);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory15);
        }
        new KoinDefinition(module, singleInstanceFactory15);
        Function2 function18 = new Function2() { // from class: i0.r
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101252D((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory16 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(OfflineTranslationRepository.class), null, function18, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory16);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory16);
        }
        new KoinDefinition(module, singleInstanceFactory16);
        Function2 function19 = new Function2() { // from class: i0.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DatabaseModuleKt.m101253E((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory17 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(KnownWordsRepository.class), null, function19, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory17);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory17);
        }
        new KoinDefinition(module, singleInstanceFactory17);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final SqlDriver m101284v(Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        return Database_androidKt.m101122a(factory, SmartBookDatabase.INSTANCE.m101134a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final SmartBookDatabase m101285w(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return m101282t((SqlDriver) single.m165188e(Reflection.m151767b(SqlDriver.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final ReadingTimeDao m101286x(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightReadingTimeDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final RecommendationsDao m101287y(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightRecommendationsDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final RewordReferenceDao m101288z(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new DelightRewordReferenceDao((SmartBookDatabase) single.m165188e(Reflection.m151767b(SmartBookDatabase.class), null, null), (CoroutineDispatcher) single.m165188e(Reflection.m151767b(CoroutineDispatcher.class), null, null));
    }
}
