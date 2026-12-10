package com.kursx.smartbook.settings.language;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C14170v8;
import com.kursx.smartbook.common.Constants;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.databinding.FragmentLanguagePickerBinding;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "", "f0", "()Ljava/util/List;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/kursx/smartbook/settings/databinding/FragmentLanguagePickerBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "c0", "()Lcom/kursx/smartbook/settings/databinding/FragmentLanguagePickerBinding;", "binding", "Lcom/kursx/smartbook/shared/LanguageStorage;", "i", "Lcom/kursx/smartbook/shared/LanguageStorage;", "d0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "e0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "LanguagesAdapter", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class OldLanguagePickerFragment extends Hilt_OldLanguagePickerFragment {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ KProperty[] f116188k = {Reflection.m151775j(new PropertyReference1Impl(OldLanguagePickerFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentLanguagePickerBinding;", 0))};

    /* JADX INFO: renamed from: l */
    public static final int f116189l = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001cB\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0012\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R<\u0010\u001b\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00180\u0017j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0018`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter$LeftSpinnerItemHolder;", "Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment;", "", "filter", "", "topLanguages", "<init>", "(Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment;Ljava/lang/String;Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter$LeftSpinnerItemHolder;", "holder", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter$LeftSpinnerItemHolder;I)V", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "items", "LeftSpinnerItemHolder", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class LanguagesAdapter extends RecyclerView.Adapter<LeftSpinnerItemHolder> {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final ArrayList items;

        /* JADX INFO: renamed from: k */
        final /* synthetic */ OldLanguagePickerFragment f116194k;

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter$LeftSpinnerItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/settings/language/OldLanguagePickerFragment$LanguagesAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "j", "()Landroid/widget/TextView;", "textView", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public final class LeftSpinnerItemHolder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            private final TextView textView;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ LanguagesAdapter f116196m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LeftSpinnerItemHolder(final LanguagesAdapter languagesAdapter, ViewGroup parent) {
                super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f117454m, parent, false));
                Intrinsics.m151744j(parent, "parent");
                this.f116196m = languagesAdapter;
                View view = this.itemView;
                Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
                this.textView = (TextView) view;
                View view2 = this.itemView;
                final OldLanguagePickerFragment oldLanguagePickerFragment = languagesAdapter.f116194k;
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.language.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        OldLanguagePickerFragment.LanguagesAdapter.LeftSpinnerItemHolder.m107308h(this.f116216b, languagesAdapter, oldLanguagePickerFragment, view3);
                    }
                });
                View view3 = this.itemView;
                final OldLanguagePickerFragment oldLanguagePickerFragment2 = languagesAdapter.f116194k;
                view3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.settings.language.g
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view4) {
                        return OldLanguagePickerFragment.LanguagesAdapter.LeftSpinnerItemHolder.m107309i(this.f116219b, languagesAdapter, oldLanguagePickerFragment2, view4);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: h */
            public static final void m107308h(LeftSpinnerItemHolder leftSpinnerItemHolder, LanguagesAdapter languagesAdapter, OldLanguagePickerFragment oldLanguagePickerFragment, View view) {
                Integer numM108801v = ViewExtensionsKt.m108801v(leftSpinnerItemHolder);
                if (numM108801v != null) {
                    String str = (String) ((Pair) languagesAdapter.items.get(numM108801v.intValue())).m150681e();
                    if (str.length() == 0) {
                        return;
                    }
                    FragmentActivity fragmentActivityRequireActivity = oldLanguagePickerFragment.requireActivity();
                    Intrinsics.m151741g(fragmentActivityRequireActivity);
                    BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(fragmentActivityRequireActivity), null, null, new C15448xe5a85d6f(oldLanguagePickerFragment, str, null), 3, null);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: i */
            public static final boolean m107309i(LeftSpinnerItemHolder leftSpinnerItemHolder, LanguagesAdapter languagesAdapter, OldLanguagePickerFragment oldLanguagePickerFragment, View view) {
                Integer numM108801v = ViewExtensionsKt.m108801v(leftSpinnerItemHolder);
                if (numM108801v == null) {
                    return false;
                }
                int iIntValue = numM108801v.intValue();
                String str = (String) ((Pair) languagesAdapter.items.get(iIntValue)).m150681e();
                if (str.length() == 0) {
                    return false;
                }
                List listM107299f0 = oldLanguagePickerFragment.m107299f0();
                if (iIntValue >= listM107299f0.size() || !listM107299f0.contains(str)) {
                    return true;
                }
                oldLanguagePickerFragment.m107302e0().m104931C(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151103Q0(oldLanguagePickerFragment.m107299f0(), str), StringUtils.COMMA, null, null, 0, null, null, 62, null));
                languagesAdapter.items.remove(iIntValue);
                languagesAdapter.notifyItemRemoved(iIntValue);
                return true;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final TextView getTextView() {
                return this.textView;
            }
        }

        public LanguagesAdapter(OldLanguagePickerFragment oldLanguagePickerFragment, String filter, List topLanguages) {
            Intrinsics.m151744j(filter, "filter");
            Intrinsics.m151744j(topLanguages, "topLanguages");
            this.f116194k = oldLanguagePickerFragment;
            this.items = new ArrayList();
            int i3 = 0;
            for (Object obj : oldLanguagePickerFragment.m107301d0().getValues()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                String str = (String) obj;
                if (filter.length() == 0 || StringsKt.m158003U(str, filter, true)) {
                    this.items.add(new Pair(oldLanguagePickerFragment.m107301d0().getKeys().get(i3), str));
                }
                i3 = i4;
            }
            if (topLanguages.isEmpty() || filter.length() != 0) {
                return;
            }
            this.items.add(0, TuplesKt.m150704a("", " "));
            List<String> list = topLanguages;
            OldLanguagePickerFragment oldLanguagePickerFragment2 = this.f116194k;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (String str2 : list) {
                arrayList.add(TuplesKt.m150704a(str2, oldLanguagePickerFragment2.m107301d0().mo104507a(str2)));
            }
            Iterator it = CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$LanguagesAdapter$special$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return ComparisonsKt.m151394d((String) ((Pair) obj3).m150682f(), (String) ((Pair) obj2).m150682f());
                }
            }).iterator();
            while (it.hasNext()) {
                this.items.add(0, (Pair) it.next());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(LeftSpinnerItemHolder holder, int position) {
            Intrinsics.m151744j(holder, "holder");
            holder.getTextView().setText((CharSequence) ((Pair) this.items.get(position)).m150682f());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public LeftSpinnerItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.m151744j(parent, "parent");
            return new LeftSpinnerItemHolder(this, parent);
        }
    }

    public OldLanguagePickerFragment() {
        super(com.kursx.smartbook.settings.R.layout.f115426m);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<OldLanguagePickerFragment, FragmentLanguagePickerBinding>() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentLanguagePickerBinding.m107212a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final FragmentLanguagePickerBinding m107298c0() {
        return (FragmentLanguagePickerBinding) this.binding.getValue(this, f116188k[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final List m107299f0() {
        List listO0 = StringsKt.m157995O0(m107302e0().m104947h(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151109W0(Constants.f107059a.m101028a()), StringUtils.COMMA, null, null, 0, null, null, 62, null)), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m151121g1(arrayList, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m107300g0(OldLanguagePickerFragment oldLanguagePickerFragment, View view) {
        oldLanguagePickerFragment.dismiss();
    }

    /* JADX INFO: renamed from: d0 */
    public final LanguageStorage m107301d0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final Preferences m107302e0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151741g(fragmentActivityRequireActivity);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(fragmentActivityRequireActivity), null, null, new OldLanguagePickerFragment$onDismiss$1$1(this, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = m107298c0().f116063d;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        m107298c0().f116063d.setAdapter(new LanguagesAdapter(this, "", m107299f0()));
        EditText edit = m107298c0().f116062c;
        Intrinsics.m151743i(edit, "edit");
        edit.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                String string;
                RecyclerView recyclerView2 = this.f116210b.m107298c0().f116063d;
                OldLanguagePickerFragment oldLanguagePickerFragment = this.f116210b;
                if (s2 == null || (string = s2.toString()) == null) {
                    string = "";
                }
                recyclerView2.setAdapter(new OldLanguagePickerFragment.LanguagesAdapter(oldLanguagePickerFragment, string, this.f116210b.m107299f0()));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m107298c0().f116061b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.language.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OldLanguagePickerFragment.m107300g0(this.f116215b, view2);
            }
        });
    }
}
