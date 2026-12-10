package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionProvider;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/BuiltinFunctionProvider;", "Lcom/yandex/div/evaluable/FunctionProvider;", "<init>", "()V", "", "name", "", "Lcom/yandex/div/evaluable/EvaluableType;", "args", "Lcom/yandex/div/evaluable/Function;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "a", "Lcom/yandex/div/evaluable/function/FunctionRegistry;", "Lcom/yandex/div/evaluable/function/FunctionRegistry;", "registry", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class BuiltinFunctionProvider implements FunctionProvider {

    /* JADX INFO: renamed from: a */
    public static final BuiltinFunctionProvider f134496a = new BuiltinFunctionProvider();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final FunctionRegistry registry;

    static {
        FunctionRegistry functionRegistry = new FunctionRegistry();
        registry = functionRegistry;
        functionRegistry.m122995d(IntegerSum.f135129c);
        functionRegistry.m122995d(DoubleSum.f134650c);
        functionRegistry.m122995d(IntegerSub.f135124c);
        functionRegistry.m122995d(DoubleSub.f134645c);
        functionRegistry.m122995d(IntegerMul.f135114c);
        functionRegistry.m122995d(DoubleMul.f134630c);
        functionRegistry.m122995d(IntegerDiv.f135084c);
        functionRegistry.m122995d(DoubleDiv.f134595c);
        functionRegistry.m122995d(IntegerMod.f135109c);
        functionRegistry.m122995d(DoubleMod.f134625c);
        functionRegistry.m122995d(IntegerMaxValue.f135094c);
        functionRegistry.m122995d(IntegerMinValue.f135104c);
        functionRegistry.m122995d(DoubleMaxValue.f134610c);
        functionRegistry.m122995d(DoubleMinValue.f134620c);
        functionRegistry.m122995d(IntegerMax.f135089c);
        functionRegistry.m122995d(DoubleMax.f134605c);
        functionRegistry.m122995d(IntegerMin.f135099c);
        functionRegistry.m122995d(DoubleMin.f134615c);
        functionRegistry.m122995d(IntegerAbs.f135074c);
        functionRegistry.m122995d(DoubleAbs.f134580c);
        functionRegistry.m122995d(IntegerSignum.f135119c);
        functionRegistry.m122995d(DoubleSignum.f134640c);
        functionRegistry.m122995d(IntegerCopySign.f135079c);
        functionRegistry.m122995d(DoubleCopySign.f134590c);
        functionRegistry.m122995d(DoubleCeil.f134585c);
        functionRegistry.m122995d(DoubleFloor.f134600c);
        functionRegistry.m122995d(DoubleRound.f134635c);
        functionRegistry.m122995d(ColorAlphaComponentGetter.f134498g);
        functionRegistry.m122995d(ColorStringAlphaComponentGetter.f134540g);
        functionRegistry.m122995d(ColorRedComponentGetter.f134529g);
        functionRegistry.m122995d(ColorStringRedComponentGetter.f134560g);
        functionRegistry.m122995d(ColorGreenComponentGetter.f134523g);
        functionRegistry.m122995d(ColorStringGreenComponentGetter.f134556g);
        functionRegistry.m122995d(ColorBlueComponentGetter.f134509g);
        functionRegistry.m122995d(ColorStringBlueComponentGetter.f134544g);
        functionRegistry.m122995d(ColorAlphaComponentSetter.f134501g);
        functionRegistry.m122995d(ColorStringAlphaComponentSetter.f134542g);
        functionRegistry.m122995d(ColorRedComponentSetter.f134532g);
        functionRegistry.m122995d(ColorStringRedComponentSetter.f134562g);
        functionRegistry.m122995d(ColorGreenComponentSetter.f134526g);
        functionRegistry.m122995d(ColorStringGreenComponentSetter.f134558g);
        functionRegistry.m122995d(ColorBlueComponentSetter.f134512g);
        functionRegistry.m122995d(ColorStringBlueComponentSetter.f134546g);
        functionRegistry.m122995d(ColorArgb.f134504c);
        functionRegistry.m122995d(ColorRgb.f134535c);
        functionRegistry.m122995d(ParseUnixTime.f135184c);
        functionRegistry.m122995d(ParseUnixTimeAsLocal.f135189c);
        functionRegistry.m122995d(NowLocal.f135149c);
        functionRegistry.m122995d(AddMillis.f134469c);
        functionRegistry.m122995d(SetYear.f135224c);
        functionRegistry.m122995d(SetMonth.f135214c);
        functionRegistry.m122995d(SetDay.f135194c);
        functionRegistry.m122995d(SetHours.f135199c);
        functionRegistry.m122995d(SetMinutes.f135209c);
        functionRegistry.m122995d(SetSeconds.f135219c);
        functionRegistry.m122995d(SetMillis.f135204c);
        functionRegistry.m122995d(GetYear.f135069c);
        functionRegistry.m122995d(GetMonth.f134904c);
        functionRegistry.m122995d(GetDay.f134750c);
        functionRegistry.m122995d(GetDayOfWeek.f134755c);
        functionRegistry.m122995d(GetHours.f134837c);
        functionRegistry.m122995d(GetMinutes.f134899c);
        functionRegistry.m122995d(GetSeconds.f134995c);
        functionRegistry.m122995d(GetMillis.f134894c);
        functionRegistry.m122995d(FormatDateAsLocal.f134655c);
        functionRegistry.m122995d(FormatDateAsUTC.f134665c);
        functionRegistry.m122995d(FormatDateAsLocalWithLocale.f134660c);
        functionRegistry.m122995d(FormatDateAsUTCWithLocale.f134670c);
        functionRegistry.m122995d(GetIntervalTotalWeeks.f134889c);
        functionRegistry.m122995d(GetIntervalTotalDays.f134869c);
        functionRegistry.m122995d(GetIntervalTotalHours.f134874c);
        functionRegistry.m122995d(GetIntervalHours.f134854c);
        functionRegistry.m122995d(GetIntervalTotalMinutes.f134879c);
        functionRegistry.m122995d(GetIntervalMinutes.f134859c);
        functionRegistry.m122995d(GetIntervalTotalSeconds.f134884c);
        functionRegistry.m122995d(GetIntervalSeconds.f134864c);
        functionRegistry.m122995d(StringLength.f135254c);
        functionRegistry.m122995d(StringContains.f135229c);
        functionRegistry.m122995d(StringSubstring.f135264c);
        functionRegistry.m122995d(StringReplaceAll.f135259c);
        functionRegistry.m122995d(StringIndex.f135244c);
        functionRegistry.m122995d(StringLastIndex.f135249c);
        functionRegistry.m122995d(StringEncodeUri.f135239c);
        functionRegistry.m122995d(StringDecodeUri.f135234c);
        functionRegistry.m122995d(TestRegex.f135299c);
        functionRegistry.m122995d(ToLowerCase.f135304c);
        functionRegistry.m122995d(ToUpperCase.f135309c);
        functionRegistry.m122995d(Trim.f135314c);
        functionRegistry.m122995d(TrimLeft.f135319c);
        functionRegistry.m122995d(TrimRight.f135324c);
        functionRegistry.m122995d(PadStartString.f135179c);
        functionRegistry.m122995d(PadStartInteger.f135174c);
        functionRegistry.m122995d(PadEndString.f135169c);
        functionRegistry.m122995d(PadEndInteger.f135164c);
        functionRegistry.m122995d(NumberToInteger.f135154c);
        functionRegistry.m122995d(BooleanToInteger.f134486c);
        functionRegistry.m122995d(StringToInteger.f135279c);
        functionRegistry.m122995d(IntegerToNumber.f135139c);
        functionRegistry.m122995d(StringToNumber.f135284c);
        functionRegistry.m122995d(IntegerToBoolean.f135134c);
        functionRegistry.m122995d(StringToBoolean.f135269c);
        IntegerToString integerToString = IntegerToString.f135144c;
        functionRegistry.m122995d(integerToString);
        NumberToString numberToString = NumberToString.f135159c;
        functionRegistry.m122995d(numberToString);
        BooleanToString booleanToString = BooleanToString.f134491c;
        functionRegistry.m122995d(booleanToString);
        ColorToString colorToString = ColorToString.f134564c;
        functionRegistry.m122995d(colorToString);
        UrlToString urlToString = UrlToString.f135329c;
        functionRegistry.m122995d(urlToString);
        StringToString stringToString = StringToString.f135289c;
        functionRegistry.m122995d(stringToString);
        functionRegistry.m122995d(StringToColor.f135274c);
        functionRegistry.m122995d(StringToUrl.f135294c);
        DictToString dictToString = DictToString.f134575c;
        functionRegistry.m122995d(dictToString);
        ArrayToString arrayToString = ArrayToString.f134481c;
        functionRegistry.m122995d(arrayToString);
        functionRegistry.m122996e(integerToString);
        functionRegistry.m122996e(numberToString);
        functionRegistry.m122996e(booleanToString);
        functionRegistry.m122996e(colorToString);
        functionRegistry.m122996e(urlToString);
        functionRegistry.m122996e(stringToString);
        functionRegistry.m122996e(dictToString);
        functionRegistry.m122996e(arrayToString);
        functionRegistry.m122995d(GetIntegerValue.f134849c);
        functionRegistry.m122995d(GetNumberValue.f134916c);
        functionRegistry.m122995d(GetStringValue.f135047c);
        functionRegistry.m122995d(GetColorValueString.f134745c);
        functionRegistry.m122995d(GetColorValue.f134740c);
        functionRegistry.m122995d(GetUrlValueWithStringFallback.f135059c);
        functionRegistry.m122995d(GetUrlValueWithUrlFallback.f135064c);
        functionRegistry.m122995d(GetBooleanValue.f134728c);
        functionRegistry.m122995d(GetStoredIntegerValue.f135015c);
        functionRegistry.m122995d(GetStoredNumberValue.f135020c);
        functionRegistry.m122995d(GetStoredStringValue.f135025c);
        functionRegistry.m122995d(GetStoredColorValueString.f135010c);
        functionRegistry.m122995d(GetStoredColorValue.f135005c);
        functionRegistry.m122995d(GetStoredBooleanValue.f135000c);
        functionRegistry.m122995d(GetStoredUrlValueWithStringFallback.f135030c);
        functionRegistry.m122995d(GetStoredUrlValueWithUrlFallback.f135035c);
        functionRegistry.m122995d(GetDictInteger.f134777c);
        functionRegistry.m122995d(GetDictNumber.f134782c);
        functionRegistry.m122995d(GetDictString.f134827c);
        functionRegistry.m122995d(GetDictColor.f134765c);
        functionRegistry.m122995d(GetDictUrl.f134832c);
        functionRegistry.m122995d(GetDictBoolean.f134760c);
        functionRegistry.m122995d(GetArrayFromDict.f134685c);
        functionRegistry.m122995d(GetDictFromDict.f134772c);
        functionRegistry.m122995d(GetDictOptInteger.f134802c);
        functionRegistry.m122995d(GetDictOptNumber.f134807c);
        functionRegistry.m122995d(GetDictOptString.f134812c);
        functionRegistry.m122995d(GetDictOptColorWithColorFallback.f134792c);
        functionRegistry.m122995d(GetDictOptColorWithStringFallback.f134797c);
        functionRegistry.m122995d(GetDictOptUrlWithStringFallback.f134817c);
        functionRegistry.m122995d(GetDictOptUrlWithUrlFallback.f134822c);
        functionRegistry.m122995d(GetDictOptBoolean.f134787c);
        functionRegistry.m122995d(GetOptArrayFromDict.f134924c);
        functionRegistry.m122995d(GetOptDictFromDict.f134954c);
        functionRegistry.m122995d(GetIntegerFromDict.f134844c);
        functionRegistry.m122995d(GetNumberFromDict.f134911c);
        functionRegistry.m122995d(GetStringFromDict.f135042c);
        functionRegistry.m122995d(GetColorFromDict.f134735c);
        functionRegistry.m122995d(GetUrlFromDict.f135054c);
        functionRegistry.m122995d(GetBooleanFromDict.f134723c);
        functionRegistry.m122995d(GetOptIntegerFromDict.f134961c);
        functionRegistry.m122995d(GetOptNumberFromDict.f134968c);
        functionRegistry.m122995d(GetOptStringFromDict.f134975c);
        functionRegistry.m122995d(GetOptColorFromDictWithColorFallback.f134941c);
        functionRegistry.m122995d(GetOptColorFromDictWithStringFallback.f134946c);
        functionRegistry.m122995d(GetOptUrlFromDictWithStringFallback.f134985c);
        functionRegistry.m122995d(GetOptUrlFromDictWithUrlFallback.f134990c);
        functionRegistry.m122995d(GetOptBooleanFromDict.f134931c);
        functionRegistry.m122996e(DictContainsKey.f134569c);
        functionRegistry.m122995d(GetArrayInteger.f134690f);
        functionRegistry.m122995d(GetArrayNumber.f134697f);
        functionRegistry.m122995d(GetArrayString.f134717f);
        functionRegistry.m122995d(GetArrayColor.f134681f);
        functionRegistry.m122995d(GetArrayUrl.f134719f);
        functionRegistry.m122995d(GetArrayBoolean.f134679f);
        functionRegistry.m122995d(GetArrayOptInteger.f134706f);
        functionRegistry.m122995d(GetArrayOptNumber.f134708f);
        functionRegistry.m122995d(GetArrayOptString.f134710f);
        functionRegistry.m122995d(GetArrayOptColorWithColorFallback.f134701f);
        functionRegistry.m122995d(GetArrayOptColorWithStringFallback.f134703f);
        functionRegistry.m122995d(GetArrayOptUrlWithUrlFallback.f134715f);
        functionRegistry.m122995d(GetArrayOptUrlWithStringFallback.f134712f);
        functionRegistry.m122995d(GetArrayOptBoolean.f134699f);
        functionRegistry.m122995d(GetIntegerFromArray.f134842f);
        functionRegistry.m122995d(GetNumberFromArray.f134909f);
        functionRegistry.m122995d(GetStringFromArray.f135040f);
        functionRegistry.m122995d(GetColorFromArray.f134733f);
        functionRegistry.m122995d(GetUrlFromArray.f135052f);
        functionRegistry.m122995d(GetBooleanFromArray.f134721f);
        functionRegistry.m122995d(GetArrayFromArray.f134683f);
        functionRegistry.m122995d(GetDictFromArray.f134770f);
        functionRegistry.m122995d(GetOptIntegerFromArray.f134959f);
        functionRegistry.m122995d(GetOptNumberFromArray.f134966f);
        functionRegistry.m122995d(GetOptStringFromArray.f134973f);
        functionRegistry.m122995d(GetOptColorFromArrayWithColorFallback.f134936f);
        functionRegistry.m122995d(GetOptColorFromArrayWithStringFallback.f134938f);
        functionRegistry.m122995d(GetOptUrlFromArrayWithUrlFallback.f134983f);
        functionRegistry.m122995d(GetOptUrlFromArrayWithStringFallback.f134980f);
        functionRegistry.m122995d(GetOptBooleanFromArray.f134929f);
        functionRegistry.m122995d(GetOptArrayFromArray.f134921f);
        functionRegistry.m122995d(GetOptDictFromArray.f134951f);
        functionRegistry.m122995d(GetArrayLength.f134692c);
    }

    private BuiltinFunctionProvider() {
    }

    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: a */
    public Function mo122947a(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        return registry.mo122947a(name, args);
    }

    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: b */
    public Function mo122948b(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        return registry.mo122948b(name, args);
    }
}
