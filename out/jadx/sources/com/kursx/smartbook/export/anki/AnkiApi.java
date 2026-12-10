package com.kursx.smartbook.export.anki;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.Scopes;
import com.ichi2.anki.FlashCardsContract;
import com.ichi2.anki.api.AddContentApi;
import com.ichi2.anki.api.NoteInfo;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.dto.WordCardKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 =2\u00020\u0001:\u0001jB3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u001aj\b\u0012\u0004\u0012\u00020\u000e`\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J/\u0010(\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n '*\u0004\u0018\u00010\u00150\u0015\u0012\f\u0012\n '*\u0004\u0018\u00010\u000e0\u000e0&0%¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150%¢\u0006\u0004\b,\u0010)J\r\u0010-\u001a\u00020!¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150%¢\u0006\u0004\b/\u0010)J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J;\u00106\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u00104\u001a\u0002032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d2\u0006\u00105\u001a\u00020!¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b9\u0010:J/\u0010=\u001a\u0004\u0018\u0001082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u0004\u0018\u0001082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b?\u0010@J'\u0010B\u001a\u0004\u0018\u0001082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\bB\u0010@J\u0015\u0010C\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bC\u0010DJ\u0015\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bH\u0010IJ+\u0010M\u001a\u0004\u0018\u00010\u00152\u0006\u0010J\u001a\u00020!2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020G0K¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020O¢\u0006\u0004\bP\u0010QR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\\R\u0014\u0010^\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010]R\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010`R\u001a\u0010d\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b?\u0010]\u001a\u0004\bb\u0010cR\u001d\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0&8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u001d\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0&8F¢\u0006\u0006\u001a\u0004\bh\u0010f¨\u0006k"}, m150671d2 = {"Lcom/kursx/smartbook/export/anki/AnkiApi;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "", "name", "", "fields", "cards", "qfmt", "afmt", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)J", "modelId", "deckId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "strArr", "", "tags", "c", "(JJLjava/util/ArrayList;Ljava/util/List;)Ljava/lang/Long;", "Lcom/kursx/smartbook/export/anki/DeckType;", "ankiModel", "e", "(Lcom/kursx/smartbook/export/anki/DeckType;)J", "Lkotlin/Result;", "", "kotlin.jvm.PlatformType", "l", "()Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Long;", "s", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/export/anki/DeckType;", "a", "", "r", "()Z", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "model", CampaignEx.JSON_KEY_AD_Q, "(JJLcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;Lcom/kursx/smartbook/export/anki/DeckType;)Z", "Landroid/database/Cursor;", "g", "(Landroid/content/Context;J)Landroid/database/Cursor;", "word", "partOfSpeech", "i", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)Landroid/database/Cursor;", "h", "(Landroid/content/Context;Ljava/lang/String;J)Landroid/database/Cursor;", AppLovinEventTypes.USER_EXECUTED_SEARCH, "j", "u", "(Landroid/content/Context;)Z", "Landroid/app/Activity;", "callbackActivity", "", "t", "(Landroid/app/Activity;)V", "deckType", "Lkotlin/Function1;", "onError", "f", "(Lcom/kursx/smartbook/export/anki/DeckType;Lkotlin/jvm/functions/Function1;)Ljava/lang/Long;", "", "m", "(Ljava/lang/Throwable;)Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/kursx/smartbook/shared/StringResource;", "getStringResource", "()Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/Profile;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Ljava/lang/String;", "deck", "Lcom/ichi2/anki/api/AddContentApi;", "Lcom/ichi2/anki/api/AddContentApi;", "api", "o", "()Ljava/lang/String;", "delimiter", C13832nb.f102296q, "()Ljava/util/Map;", "deckMap", TtmlNode.TAG_P, "modelList", "Companion", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnkiApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String deck;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AddContentApi api;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String delimiter;

    public AnkiApi(Context context, StringResource stringResource, Preferences prefs, Profile profile, FirebaseRemoteConfig remoteConfig) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.context = context;
        this.stringResource = stringResource;
        this.prefs = prefs;
        this.profile = profile;
        this.remoteConfig = remoteConfig;
        this.deck = stringResource.invoke(R.string.f117842q0, new Object[0]);
        this.api = new AddContentApi(context);
        this.delimiter = "\u001f";
    }

    /* JADX INFO: renamed from: b */
    private final long m102668b(String name, String[] fields, String[] cards, String[] qfmt, String[] afmt) {
        String sharing;
        UserDto userDto = (UserDto) this.profile.getUser().getValue();
        if (userDto == null || (sharing = userDto.getSharing()) == null) {
            sharing = "anki";
        }
        String str = this.remoteConfig.getUrl() + "/app/" + sharing;
        AddContentApi addContentApi = this.api;
        ArrayList arrayList = new ArrayList(afmt.length);
        for (String str2 : afmt) {
            arrayList.add(StringsKt.m157963J(str2, "https://smart-book.net/app", str, false, 4, null));
        }
        Long lM90614c = addContentApi.m90614c(name, fields, cards, qfmt, (String[]) arrayList.toArray(new String[0]), null, null, null);
        Intrinsics.m151743i(lM90614c, "addNewCustomModel(...)");
        return lM90614c.longValue();
    }

    /* JADX INFO: renamed from: c */
    private final Long m102669c(long modelId, long deckId, ArrayList strArr, List tags) {
        AddContentApi addContentApi = this.api;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(strArr, 10));
        Iterator it = strArr.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m157963J((String) it.next(), "\u001f", ".", false, 4, null));
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.m151793a(String.valueOf(deckId));
        List list = tags;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.m157963J((String) it2.next(), " ", "_", false, 4, null));
        }
        spreadBuilder.m151794b(arrayList2.toArray(new String[0]));
        return addContentApi.m90616e(modelId, deckId, strArr2, SetsKt.m151243f(spreadBuilder.m151796d(new String[spreadBuilder.m151795c()])));
    }

    /* JADX INFO: renamed from: e */
    private final long m102670e(DeckType ankiModel) {
        return m102668b(ankiModel.getName(), ankiModel.getBody(), new String[]{this.stringResource.invoke(R.string.f117796l, new Object[0])}, ankiModel.getFront(), ankiModel.getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public final Object m102671a() {
        String strInvoke = this.stringResource.invoke(R.string.f117796l, new Object[0]);
        try {
            Result.Companion companion = Result.INSTANCE;
            return Result.m150685b(this.api.m90615d(strInvoke));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    /* JADX INFO: renamed from: d */
    public final DeckType m102672d() {
        for (DeckType deckType : DeckType.INSTANCE.m102715a()) {
            if (Intrinsics.m151739e(deckType.getName(), this.prefs.m104947h(SBKey.ANKI_MODEL_NAME.f112570c, ""))) {
                return deckType;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public final Long m102673f(DeckType deckType, Function1 onError) {
        Object next;
        Object objM150685b;
        Long l2;
        Intrinsics.m151744j(deckType, "deckType");
        Intrinsics.m151744j(onError, "onError");
        Iterator it = this.api.m90621m().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((Map.Entry) next).getValue(), deckType.getName()));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (l2 = (Long) entry.getKey()) != null) {
            return l2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Long.valueOf(m102670e(deckType)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150691i(objM150685b)) {
            ((Number) objM150685b).longValue();
            this.prefs.m104931C(SBKey.ANKI_MODEL_NAME.f112570c, deckType.getName());
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            LoggerKt.m108356c(thM150688e, null, 2, null);
            onError.invoke("Deck type creating error: " + thM150688e.getClass().getSimpleName() + " " + thM150688e.getMessage());
        }
        return (Long) (Result.m150690g(objM150685b) ? null : objM150685b);
    }

    /* JADX INFO: renamed from: g */
    public final Cursor m102674g(Context context, long modelId) {
        Intrinsics.m151744j(context, "context");
        Long lM102678k = m102678k();
        if (lM102678k == null) {
            throw new IllegalStateException("Deck not found");
        }
        long jLongValue = lM102678k.longValue();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = FlashCardsContract.Note.f95299b;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "%s=%d AND (tags LIKE ? OR tags LIKE ? OR tags LIKE ? OR tags = '')", Arrays.copyOf(new Object[]{"mid", Long.valueOf(modelId)}, 2));
        Intrinsics.m151743i(str, "format(...)");
        return contentResolver.query(uri, null, str, new String[]{"%" + jLongValue + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + jLongValue + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + StringsKt.m157963J((String) MapsKt.m151207l(m102681n(), lM102678k), " ", "_", false, 4, null) + "%"}, null);
    }

    /* JADX INFO: renamed from: h */
    public final Cursor m102675h(Context context, String word, long modelId) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(word, "word");
        Long lM102678k = m102678k();
        if (lM102678k == null) {
            return null;
        }
        long jLongValue = lM102678k.longValue();
        return context.getContentResolver().query(FlashCardsContract.Note.f95299b, null, "mid = ? AND LOWER(flds) LIKE ? AND (tags LIKE ? OR tags LIKE ? OR tags LIKE ? OR tags = '')", new String[]{String.valueOf(modelId), "%" + StringExtensionsKt.m108762a(StringExtensionsKt.m108765d(word)) + this.delimiter + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + jLongValue + "%", "%" + jLongValue + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + StringsKt.m157963J((String) MapsKt.m151207l(m102681n(), lM102678k), " ", "_", false, 4, null) + "%"}, null);
    }

    /* JADX INFO: renamed from: i */
    public final Cursor m102676i(Context context, String word, String partOfSpeech, long modelId) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(partOfSpeech, "partOfSpeech");
        Long lM102678k = m102678k();
        if (lM102678k == null) {
            return null;
        }
        long jLongValue = lM102678k.longValue();
        return context.getContentResolver().query(FlashCardsContract.Note.f95299b, null, "mid = ? AND LOWER(flds) LIKE ? AND LOWER(flds) LIKE ? AND (tags LIKE ? OR tags LIKE ? OR tags LIKE ? OR tags = '')", new String[]{String.valueOf(modelId), "%" + StringExtensionsKt.m108762a(StringExtensionsKt.m108765d(word)) + this.delimiter + "%", StringExtensionsKt.m108765d(partOfSpeech), "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + jLongValue + "%", "%" + jLongValue + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + StringsKt.m157963J((String) MapsKt.m151207l(m102681n(), lM102678k), " ", "_", false, 4, null) + "%"}, null);
    }

    /* JADX INFO: renamed from: j */
    public final Cursor m102677j(Context context, String search, long modelId) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(search, "search");
        Long lM102678k = m102678k();
        if (lM102678k == null) {
            return null;
        }
        long jLongValue = lM102678k.longValue();
        return context.getContentResolver().query(FlashCardsContract.Note.f95299b, null, "mid = ? AND LOWER(flds) LIKE ? AND (tags LIKE ? OR tags LIKE ? OR tags LIKE ? OR tags = '')", new String[]{String.valueOf(modelId), "%" + StringExtensionsKt.m108762a(StringExtensionsKt.m108765d(search)) + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + jLongValue + "%", "%" + jLongValue + "%", "%" + this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + StringsKt.m157963J((String) MapsKt.m151207l(m102681n(), lM102678k), " ", "_", false, 4, null) + "%"}, null);
    }

    /* JADX INFO: renamed from: k */
    public final Long m102678k() {
        Preferences preferences = this.prefs;
        SBKey.ANKI_DECK anki_deck = SBKey.ANKI_DECK.f112569c;
        long jM104945f = preferences.m104945f(anki_deck, -1L);
        if (m102681n().containsKey(Long.valueOf(jM104945f))) {
            return Long.valueOf(jM104945f);
        }
        Object objM102671a = m102671a();
        if (!Result.m150691i(objM102671a)) {
            return null;
        }
        long jLongValue = ((Number) objM102671a).longValue();
        this.prefs.m104930B(anki_deck, jLongValue);
        return Long.valueOf(jLongValue);
    }

    /* JADX INFO: renamed from: l */
    public final Object m102679l() {
        try {
            Result.Companion companion = Result.INSTANCE;
            Map mapM90619k = this.api.m90619k();
            if (mapM90619k == null) {
                mapM90619k = MapsKt.m151206k();
            }
            return Result.m150685b(mapM90619k);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    /* JADX INFO: renamed from: m */
    public final String m102680m(Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        return "Default deck type creating error: " + e3.getClass().getSimpleName() + " " + e3.getMessage();
    }

    /* JADX INFO: renamed from: n */
    public final Map m102681n() {
        Object objM102679l = m102679l();
        if (Result.m150690g(objM102679l)) {
            objM102679l = null;
        }
        Map map = (Map) objM102679l;
        return map == null ? MapsKt.m151206k() : map;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getDelimiter() {
        return this.delimiter;
    }

    /* JADX INFO: renamed from: p */
    public final Map m102683p() {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(this.api.m90621m());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        Map map = (Map) objM150685b;
        return map == null ? MapsKt.m151206k() : map;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m102684q(long modelId, long deckId, WordCard wordCard, List tags, DeckType model) {
        Intrinsics.m151744j(wordCard, "wordCard");
        Intrinsics.m151744j(tags, "tags");
        Intrinsics.m151744j(model, "model");
        ArrayList arrayListM102709e = model.m102709e(wordCard);
        List listM90617h = this.api.m90617h(modelId, (String) arrayListM102709e.get(0));
        Intrinsics.m151743i(listM90617h, "findDuplicateNotes(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM90617h) {
            NoteInfo noteInfo = (NoteInfo) obj;
            Set tags2 = noteInfo.getTags();
            String str = this.deck;
            String str2 = (String) m102681n().get(Long.valueOf(deckId));
            if (!tags2.contains(str + StringUtils.PROCESS_POSTFIX_DELIMITER + (str2 != null ? StringsKt.m157963J(str2, " ", "_", false, 4, null) : null))) {
                if (noteInfo.getTags().contains(this.deck + StringUtils.PROCESS_POSTFIX_DELIMITER + deckId) || noteInfo.getTags().contains(String.valueOf(deckId))) {
                }
            }
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NoteInfo noteInfo2 = (NoteInfo) it.next();
            boolean z2 = true;
            int i3 = 0;
            for (Object obj2 : arrayListM102709e) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                String str3 = (String) obj2;
                String str4 = (String) ArraysKt.m151012y0(noteInfo2.getFields(), i3);
                Iterator it2 = it;
                if (i3 < 5 && str4 != null && !Intrinsics.m151739e(str3, str4)) {
                    z2 = false;
                }
                i3 = i4;
                it = it2;
            }
            Iterator it3 = it;
            if (!z2) {
                return m102669c(modelId, deckId, arrayListM102709e, CollectionsKt.m151107U0(tags, WordCardKt.m108693a(wordCard, this.context))) != null;
            }
            it = it3;
        }
        return arrayList.isEmpty() && m102669c(modelId, deckId, arrayListM102709e, CollectionsKt.m151107U0(tags, WordCardKt.m108693a(wordCard, this.context))) != null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m102685r() {
        return this.api.m90618i() > 1;
    }

    /* JADX INFO: renamed from: s */
    public final Object m102686s() {
        Object next;
        long jLongValue;
        try {
            Result.Companion companion = Result.INSTANCE;
            Map mapM102683p = m102683p();
            ArrayList arrayList = new ArrayList(mapM102683p.size());
            Iterator it = mapM102683p.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((Map.Entry) it.next());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (Intrinsics.m151739e(((Map.Entry) obj).getValue(), this.prefs.m104947h(SBKey.ANKI_MODEL_NAME.f112570c, ""))) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            Object obj2 = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jLongValue2 = ((Number) ((Map.Entry) next).getKey()).longValue();
                    do {
                        Object next2 = it2.next();
                        long jLongValue3 = ((Number) ((Map.Entry) next2).getKey()).longValue();
                        if (jLongValue2 < jLongValue3) {
                            next = next2;
                            jLongValue2 = jLongValue3;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry == null) {
                for (Object obj3 : DeckType.INSTANCE.m102715a()) {
                    if (Intrinsics.m151739e(((DeckType) obj3).getName(), this.prefs.m104947h(SBKey.ANKI_MODEL_NAME.f112570c, ""))) {
                        obj2 = obj3;
                        break;
                    }
                }
                DeckType deckType = (DeckType) obj2;
                if (deckType == null) {
                    deckType = (DeckType) CollectionsKt.m151148u0(DeckType.INSTANCE.m102715a());
                }
                jLongValue = m102670e(deckType);
                this.prefs.m104931C(SBKey.ANKI_MODEL_NAME.f112570c, deckType.getName());
            } else {
                jLongValue = ((Number) entry.getKey()).longValue();
            }
            return Result.m150685b(Long.valueOf(jLongValue));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m102687t(Activity callbackActivity) {
        Intrinsics.m151744j(callbackActivity, "callbackActivity");
        ActivityCompat.m26347g(callbackActivity, new String[]{"com.ichi2.anki.permission.READ_WRITE_DATABASE"}, 235);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m102688u(Context context) {
        Intrinsics.m151744j(context, "context");
        return Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(context, "com.ichi2.anki.permission.READ_WRITE_DATABASE") != 0;
    }
}
