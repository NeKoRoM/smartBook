package androidx.content.preferences;

import androidx.content.migrations.SharedPreferencesView;
import androidx.content.preferences.core.MutablePreferences;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.core.PreferencesKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "sharedPrefs", "Landroidx/datastore/migrations/SharedPreferencesView;", "currentData"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", m151441f = "SharedPreferencesMigration.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SharedPreferencesMigrationKt$getMigrationFunction$1 extends SuspendLambda implements Function3<SharedPreferencesView, Preferences, Continuation<? super Preferences>, Object> {

    /* JADX INFO: renamed from: l */
    int f36546l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f36547m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f36548n;

    SharedPreferencesMigrationKt$getMigrationFunction$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(SharedPreferencesView sharedPreferencesView, Preferences preferences, Continuation continuation) {
        SharedPreferencesMigrationKt$getMigrationFunction$1 sharedPreferencesMigrationKt$getMigrationFunction$1 = new SharedPreferencesMigrationKt$getMigrationFunction$1(continuation);
        sharedPreferencesMigrationKt$getMigrationFunction$1.f36547m = sharedPreferencesView;
        sharedPreferencesMigrationKt$getMigrationFunction$1.f36548n = preferences;
        return sharedPreferencesMigrationKt$getMigrationFunction$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f36546l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        SharedPreferencesView sharedPreferencesView = (SharedPreferencesView) this.f36547m;
        Preferences preferences = (Preferences) this.f36548n;
        Set setKeySet = preferences.mo29080a().keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Preferences.Key) it.next()).getName());
        }
        Map mapM29018a = sharedPreferencesView.m29018a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM29018a.entrySet()) {
            if (Boxing.m151433a(!arrayList.contains((String) entry.getKey())).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MutablePreferences mutablePreferencesM29092c = preferences.m29092c();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Boolean) {
                mutablePreferencesM29092c.m29087j(PreferencesKeys.m29099a(str), value);
            } else if (value instanceof Float) {
                mutablePreferencesM29092c.m29087j(PreferencesKeys.m29101c(str), value);
            } else if (value instanceof Integer) {
                mutablePreferencesM29092c.m29087j(PreferencesKeys.m29102d(str), value);
            } else if (value instanceof Long) {
                mutablePreferencesM29092c.m29087j(PreferencesKeys.m29103e(str), value);
            } else if (value instanceof String) {
                mutablePreferencesM29092c.m29087j(PreferencesKeys.m29104f(str), value);
            } else if (value instanceof Set) {
                Preferences.Key keyM29105g = PreferencesKeys.m29105g(str);
                if (value == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                }
                mutablePreferencesM29092c.m29087j(keyM29105g, (Set) value);
            } else {
                continue;
            }
        }
        return mutablePreferencesM29092c.m29093d();
    }
}
