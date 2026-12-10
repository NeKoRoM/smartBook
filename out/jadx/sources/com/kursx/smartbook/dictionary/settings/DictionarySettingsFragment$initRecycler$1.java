package com.kursx.smartbook.dictionary.settings;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment$initRecycler$1", m151441f = "DictionarySettingsFragment.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 156}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class DictionarySettingsFragment$initRecycler$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f108979l;

    /* JADX INFO: renamed from: m */
    Object f108980m;

    /* JADX INFO: renamed from: n */
    int f108981n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DictionarySettingsFragment f108982o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionarySettingsFragment$initRecycler$1(DictionarySettingsFragment dictionarySettingsFragment, Continuation continuation) {
        super(2, continuation);
        this.f108982o = dictionarySettingsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m102415A(DictionarySettingsFragment dictionarySettingsFragment, String str, boolean z2) {
        dictionarySettingsFragment.m102412e0().m102444h(str, z2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m102416C(DictionarySettingsFragment dictionarySettingsFragment, String str, boolean z2) {
        DictionarySettingsManager dictionarySettingsManagerM102412e0 = dictionarySettingsFragment.m102412e0();
        Intrinsics.m151741g(str);
        dictionarySettingsManagerM102412e0.m102441e(str, z2);
        dictionarySettingsFragment.m102409h0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m102421t(DictionarySettingsFragment dictionarySettingsFragment, int i3, boolean z2) {
        dictionarySettingsFragment.m102412e0().m102445i(i3, z2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m102422u(DictionarySettingsFragment dictionarySettingsFragment, String str, boolean z2) {
        dictionarySettingsFragment.m102412e0().m102442f(str, z2);
        dictionarySettingsFragment.m102409h0();
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DictionarySettingsFragment$initRecycler$1(this.f108982o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionarySettingsFragment$initRecycler$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:3: B:63:0x024b->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00f8 A[LOOP:7: B:26:0x00f2->B:28:0x00f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x012b  */
    /* JADX WARN: Code duplicated, block: B:34:0x014d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0166  */
    /* JADX WARN: Code duplicated, block: B:41:0x017c A[LOOP:0: B:39:0x0176->B:41:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x021b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0247  */
    /* JADX WARN: Code duplicated, block: B:65:0x0251  */
    /* JADX WARN: Code duplicated, block: B:72:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x0322  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0251, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x02f1, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object objMo101485l;
        Object objMo101486m;
        final DictionarySettingsFragment dictionarySettingsFragment;
        ArrayList arrayList2;
        HashMap map;
        Object objMo101487n;
        HashMap map2;
        ArrayList arrayList3;
        Iterator it;
        Set setT1;
        Iterator it2;
        final DictionarySettingsFragment dictionarySettingsFragment2;
        DictionarySettingsFragment dictionarySettingsFragment3;
        ArrayList<String> arrayList4;
        final DictionarySettingsFragment dictionarySettingsFragment4;
        List<String> list;
        HashSet disabledChapters;
        boolean z2;
        String str;
        DictionaryOrderAndFiltersDto sortAndFilters;
        List list2;
        Iterator it3;
        String str2;
        boolean z3;
        List listO0;
        String str3;
        Object objN;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108981n;
        if (i3 != 0) {
            if (i3 == 1) {
                arrayList = (ArrayList) this.f108979l;
                ResultKt.m150695b(obj);
                objMo101485l = obj;
            } else {
                if (i3 == 2) {
                    arrayList = (ArrayList) this.f108979l;
                    ResultKt.m150695b(obj);
                    objMo101486m = obj;
                    Iterable<String> iterable = (Iterable) objMo101486m;
                    dictionarySettingsFragment = this.f108982o;
                    arrayList2 = new ArrayList(CollectionsKt.m151055y(iterable, 10));
                    for (final String str4 : iterable) {
                        arrayList2.add(new DictionarySettingsItem.CheckBox(str4, !dictionarySettingsFragment.m102412e0().getSortAndFilters().getDisabledLanguages().contains(str4), false, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DictionarySettingsFragment$initRecycler$1.m102415A(dictionarySettingsFragment, str4, ((Boolean) obj2).booleanValue());
                            }
                        }, 4, null));
                    }
                    if (arrayList2.size() > 1) {
                        String string = this.f108982o.getString(R.string.f117864s4);
                        Intrinsics.m151743i(string, "getString(...)");
                        arrayList.add(new DictionarySettingsItem.Title(string));
                        arrayList.addAll(arrayList2);
                    }
                    if (this.f108982o.m102414k().getBooks()) {
                        map = new HashMap();
                        WordsDao wordsDaoM102413g0 = this.f108982o.m102413g0();
                        this.f108979l = arrayList;
                        this.f108980m = map;
                        this.f108981n = 3;
                        objMo101487n = wordsDaoM102413g0.mo101487n(this);
                        if (objMo101487n == objF) {
                            return objF;
                        }
                        map2 = map;
                    }
                    this.f108982o.m102407d0().f108818g.setAdapter(new DictionarySettingsAdapter(arrayList));
                    return Unit.f175455a;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map2 = (HashMap) this.f108980m;
                arrayList = (ArrayList) this.f108979l;
                ResultKt.m150695b(obj);
                objMo101487n = obj;
            }
            Iterable iterable2 = (Iterable) objMo101487n;
            arrayList3 = new ArrayList(CollectionsKt.m151055y(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList3.add(StringsKt.m157995O0((String) it.next(), new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null));
            }
            setT1 = CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList3));
            it2 = setT1.iterator();
            while (it2.hasNext()) {
                listO0 = StringsKt.m157995O0((String) it2.next(), new String[]{"::"}, false, 0, 6, null);
                if (listO0.size() == 2) {
                    str3 = (String) listO0.get(0);
                    String str5 = (String) listO0.get(1);
                    objN = map2.get(str3);
                    if (objN == null) {
                        objN = CollectionsKt.m151042n();
                        map2.put(str3, objN);
                    }
                    map2.put(str3, CollectionsKt.m151107U0((Collection) objN, str5));
                }
            }
            if (!setT1.isEmpty()) {
                String string2 = this.f108982o.getString(R.string.f117567M);
                Intrinsics.m151743i(string2, "getString(...)");
                arrayList.add(new DictionarySettingsItem.Title(string2));
            }
            Set<String> setKeySet = map2.keySet();
            Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
            dictionarySettingsFragment2 = this.f108982o;
            for (final String str6 : setKeySet) {
                List list3 = (List) MapsKt.m151207l(map2, str6);
                Intrinsics.m151741g(str6);
                boolean zM108635o = dictionarySettingsFragment2.m102412e0().getSortAndFilters().m108635o(str6);
                list2 = list3;
                if (!(list2 instanceof Collection) && list2.isEmpty()) {
                    z3 = true;
                    break;
                    break;
                }
                it3 = list2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z3 = true;
                        break;
                    }
                    str2 = (String) it3.next();
                    if (!dictionarySettingsFragment2.m102412e0().getSortAndFilters().m108637r(str6 + "::" + str2)) {
                        z3 = false;
                        break;
                    }
                }
                arrayList.add(new DictionarySettingsItem.CheckBox(str6, zM108635o, z3, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DictionarySettingsFragment$initRecycler$1.m102416C(dictionarySettingsFragment2, str6, ((Boolean) obj2).booleanValue());
                    }
                }));
            }
            Set setKeySet2 = map2.keySet();
            Intrinsics.m151743i(setKeySet2, "<get-keys>(...)");
            dictionarySettingsFragment3 = this.f108982o;
            arrayList4 = new ArrayList();
            for (Object obj2 : setKeySet2) {
                str = (String) obj2;
                sortAndFilters = dictionarySettingsFragment3.m102412e0().getSortAndFilters();
                Intrinsics.m151741g(str);
                if (sortAndFilters.m108635o(str)) {
                    arrayList4.add(obj2);
                }
            }
            dictionarySettingsFragment4 = this.f108982o;
            for (String str7 : arrayList4) {
                list = (List) MapsKt.m151207l(map2, str7);
                if (list.size() > 1) {
                    Intrinsics.m151741g(str7);
                    arrayList.add(new DictionarySettingsItem.Title(str7));
                    for (String str8 : list) {
                        final String str9 = str7 + "::" + str8;
                        disabledChapters = dictionarySettingsFragment4.m102412e0().getSortAndFilters().getDisabledChapters();
                        if (disabledChapters == null && disabledChapters.contains(str9)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(new DictionarySettingsItem.CheckBox(str8, !z2, false, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return DictionarySettingsFragment$initRecycler$1.m102422u(dictionarySettingsFragment4, str9, ((Boolean) obj3).booleanValue());
                            }
                        }, 4, null));
                    }
                }
            }
            this.f108982o.m102407d0().f108818g.setAdapter(new DictionarySettingsAdapter(arrayList));
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        arrayList = new ArrayList();
        WordsDao wordsDaoM102413g1 = this.f108982o.m102413g0();
        this.f108979l = arrayList;
        this.f108981n = 1;
        objMo101485l = wordsDaoM102413g1.mo101485l(this);
        if (objMo101485l == objF) {
            return objF;
        }
        Iterable iterable3 = (Iterable) objMo101485l;
        final DictionarySettingsFragment dictionarySettingsFragment5 = this.f108982o;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(iterable3, 10));
        Iterator it4 = iterable3.iterator();
        while (it4.hasNext()) {
            final int iIntValue = ((Number) it4.next()).intValue();
            arrayList5.add(new DictionarySettingsItem.CheckBox(Word.INSTANCE.getParts()[iIntValue], !dictionarySettingsFragment5.m102412e0().getSortAndFilters().getDisabledPartsOfSpeech().contains(Boxing.m151437e(iIntValue)), false, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return DictionarySettingsFragment$initRecycler$1.m102421t(dictionarySettingsFragment5, iIntValue, ((Boolean) obj3).booleanValue());
                }
            }, 4, null));
        }
        if (arrayList5.size() > 1) {
            String string3 = this.f108982o.getString(R.string.f117793k5);
            Intrinsics.m151743i(string3, "getString(...)");
            arrayList.add(new DictionarySettingsItem.Title(string3));
            arrayList.addAll(arrayList5);
        }
        WordsDao wordsDaoM102413g2 = this.f108982o.m102413g0();
        this.f108979l = arrayList;
        this.f108981n = 2;
        objMo101486m = wordsDaoM102413g2.mo101486m(this);
        if (objMo101486m == objF) {
            return objF;
        }
        Iterable<String> iterable4 = (Iterable) objMo101486m;
        dictionarySettingsFragment = this.f108982o;
        arrayList2 = new ArrayList(CollectionsKt.m151055y(iterable4, 10));
        while (r3.hasNext()) {
            arrayList2.add(new DictionarySettingsItem.CheckBox(str4, !dictionarySettingsFragment.m102412e0().getSortAndFilters().getDisabledLanguages().contains(str4), false, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return DictionarySettingsFragment$initRecycler$1.m102415A(dictionarySettingsFragment, str4, ((Boolean) obj3).booleanValue());
                }
            }, 4, null));
        }
        if (arrayList2.size() > 1) {
            String string4 = this.f108982o.getString(R.string.f117864s4);
            Intrinsics.m151743i(string4, "getString(...)");
            arrayList.add(new DictionarySettingsItem.Title(string4));
            arrayList.addAll(arrayList2);
        }
        if (this.f108982o.m102414k().getBooks()) {
            map = new HashMap();
            WordsDao wordsDaoM102413g3 = this.f108982o.m102413g0();
            this.f108979l = arrayList;
            this.f108980m = map;
            this.f108981n = 3;
            objMo101487n = wordsDaoM102413g3.mo101487n(this);
            if (objMo101487n == objF) {
                return objF;
            }
            map2 = map;
            Iterable iterable5 = (Iterable) objMo101487n;
            arrayList3 = new ArrayList(CollectionsKt.m151055y(iterable5, 10));
            it = iterable5.iterator();
            while (it.hasNext()) {
                arrayList3.add(StringsKt.m157995O0((String) it.next(), new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null));
            }
            setT1 = CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList3));
            it2 = setT1.iterator();
            while (it2.hasNext()) {
                listO0 = StringsKt.m157995O0((String) it2.next(), new String[]{"::"}, false, 0, 6, null);
                if (listO0.size() == 2) {
                    str3 = (String) listO0.get(0);
                    String str10 = (String) listO0.get(1);
                    objN = map2.get(str3);
                    if (objN == null) {
                        objN = CollectionsKt.m151042n();
                        map2.put(str3, objN);
                    }
                    map2.put(str3, CollectionsKt.m151107U0((Collection) objN, str10));
                }
            }
            if (!setT1.isEmpty()) {
                String string5 = this.f108982o.getString(R.string.f117567M);
                Intrinsics.m151743i(string5, "getString(...)");
                arrayList.add(new DictionarySettingsItem.Title(string5));
            }
            Set<String> setKeySet3 = map2.keySet();
            Intrinsics.m151743i(setKeySet3, "<get-keys>(...)");
            dictionarySettingsFragment2 = this.f108982o;
            while (r3.hasNext()) {
                List list4 = (List) MapsKt.m151207l(map2, str6);
                Intrinsics.m151741g(str6);
                boolean zM108635o2 = dictionarySettingsFragment2.m102412e0().getSortAndFilters().m108635o(str6);
                list2 = list4;
                if (!(list2 instanceof Collection)) {
                    it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z3 = true;
                            break;
                            break;
                        }
                        str2 = (String) it3.next();
                        if (!dictionarySettingsFragment2.m102412e0().getSortAndFilters().m108637r(str6 + "::" + str2)) {
                            z3 = false;
                            break;
                            break;
                        }
                    }
                } else {
                    it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z3 = true;
                            break;
                            break;
                        }
                        str2 = (String) it3.next();
                        if (!dictionarySettingsFragment2.m102412e0().getSortAndFilters().m108637r(str6 + "::" + str2)) {
                            z3 = false;
                            break;
                            break;
                        }
                    }
                }
                arrayList.add(new DictionarySettingsItem.CheckBox(str6, zM108635o2, z3, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return DictionarySettingsFragment$initRecycler$1.m102416C(dictionarySettingsFragment2, str6, ((Boolean) obj3).booleanValue());
                    }
                }));
            }
            Set setKeySet4 = map2.keySet();
            Intrinsics.m151743i(setKeySet4, "<get-keys>(...)");
            dictionarySettingsFragment3 = this.f108982o;
            arrayList4 = new ArrayList();
            while (r3.hasNext()) {
                str = (String) obj2;
                sortAndFilters = dictionarySettingsFragment3.m102412e0().getSortAndFilters();
                Intrinsics.m151741g(str);
                if (sortAndFilters.m108635o(str)) {
                    arrayList4.add(obj2);
                }
            }
            dictionarySettingsFragment4 = this.f108982o;
            while (r4.hasNext()) {
                list = (List) MapsKt.m151207l(map2, str7);
                if (list.size() > 1) {
                    Intrinsics.m151741g(str7);
                    arrayList.add(new DictionarySettingsItem.Title(str7));
                    while (r6.hasNext()) {
                        final String str11 = str7 + "::" + str8;
                        disabledChapters = dictionarySettingsFragment4.m102412e0().getSortAndFilters().getDisabledChapters();
                        if (disabledChapters == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(new DictionarySettingsItem.CheckBox(str8, !z2, false, new Function1() { // from class: com.kursx.smartbook.dictionary.settings.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return DictionarySettingsFragment$initRecycler$1.m102422u(dictionarySettingsFragment4, str11, ((Boolean) obj3).booleanValue());
                            }
                        }, 4, null));
                    }
                }
            }
        }
        this.f108982o.m102407d0().f108818g.setAdapter(new DictionarySettingsAdapter(arrayList));
        return Unit.f175455a;
    }
}
