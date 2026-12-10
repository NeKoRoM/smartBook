package com.yandex.div.evaluable.function;

import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/GeneratedBuiltinFunctionProvider;", "Lcom/yandex/div/evaluable/FunctionProvider;", "<init>", "()V", "", "name", "", "Lcom/yandex/div/evaluable/EvaluableType;", "args", "Lcom/yandex/div/evaluable/Function;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "a", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class GeneratedBuiltinFunctionProvider implements FunctionProvider {

    /* JADX INFO: renamed from: a */
    public static final GeneratedBuiltinFunctionProvider f134678a = new GeneratedBuiltinFunctionProvider();

    private GeneratedBuiltinFunctionProvider() {
    }

    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: a */
    public Function mo122947a(String name, List args) throws Exception {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        if (Intrinsics.m151739e(name, "containsKey")) {
            return FunctionValidatorKt.m123002d(DictContainsKey.f134569c, args);
        }
        if (!Intrinsics.m151739e(name, "toString")) {
            throw new EvaluableException("Unknown method name: " + name + '.', null, 2, null);
        }
        ArrayToString arrayToString = ArrayToString.f134481c;
        Function.MatchResult matchResultM122937k = arrayToString.m122937k(args);
        Function.MatchResult.C19006Ok c19006Ok = Function.MatchResult.C19006Ok.f134459a;
        if (Intrinsics.m151739e(matchResultM122937k, c19006Ok)) {
            return arrayToString;
        }
        BooleanToString booleanToString = BooleanToString.f134491c;
        if (Intrinsics.m151739e(booleanToString.m122937k(args), c19006Ok)) {
            return booleanToString;
        }
        ColorToString colorToString = ColorToString.f134564c;
        if (Intrinsics.m151739e(colorToString.m122937k(args), c19006Ok)) {
            return colorToString;
        }
        DictToString dictToString = DictToString.f134575c;
        if (Intrinsics.m151739e(dictToString.m122937k(args), c19006Ok)) {
            return dictToString;
        }
        IntegerToString integerToString = IntegerToString.f135144c;
        if (Intrinsics.m151739e(integerToString.m122937k(args), c19006Ok)) {
            return integerToString;
        }
        NumberToString numberToString = NumberToString.f135159c;
        if (Intrinsics.m151739e(numberToString.m122937k(args), c19006Ok)) {
            return numberToString;
        }
        StringToString stringToString = StringToString.f135289c;
        if (Intrinsics.m151739e(stringToString.m122937k(args), c19006Ok)) {
            return stringToString;
        }
        UrlToString urlToString = UrlToString.f135329c;
        if (Intrinsics.m151739e(urlToString.m122937k(args), c19006Ok)) {
            return urlToString;
        }
        if (Intrinsics.m151739e(arrayToString.m122938l(args), c19006Ok)) {
            return arrayToString;
        }
        if (Intrinsics.m151739e(booleanToString.m122938l(args), c19006Ok)) {
            return booleanToString;
        }
        if (Intrinsics.m151739e(colorToString.m122938l(args), c19006Ok)) {
            return colorToString;
        }
        if (Intrinsics.m151739e(dictToString.m122938l(args), c19006Ok)) {
            return dictToString;
        }
        if (Intrinsics.m151739e(integerToString.m122938l(args), c19006Ok)) {
            return integerToString;
        }
        if (Intrinsics.m151739e(numberToString.m122938l(args), c19006Ok)) {
            return numberToString;
        }
        if (Intrinsics.m151739e(stringToString.m122938l(args), c19006Ok)) {
            return stringToString;
        }
        if (Intrinsics.m151739e(urlToString.m122938l(args), c19006Ok)) {
            return urlToString;
        }
        throw FunctionValidatorKt.m123001c(name, args);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: b */
    public Function mo122948b(String name, List args) throws Exception {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        switch (name.hashCode()) {
            case -2129095909:
                if (name.equals("getArrayInteger")) {
                    return FunctionValidatorKt.m123002d(GetArrayInteger.f134690f, args);
                }
                break;
            case -2096254100:
                if (name.equals("getArrayFromArray")) {
                    return FunctionValidatorKt.m123002d(GetArrayFromArray.f134683f, args);
                }
                break;
            case -2015731347:
                if (name.equals("formatDateAsUTCWithLocale")) {
                    return FunctionValidatorKt.m123002d(FormatDateAsUTCWithLocale.f134670c, args);
                }
                break;
            case -1930505522:
                if (name.equals("getOptIntegerFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptIntegerFromArray.f134959f, args);
                }
                break;
            case -1919300188:
                if (name.equals("toNumber")) {
                    IntegerToNumber integerToNumber = IntegerToNumber.f135139c;
                    Function.MatchResult matchResultM122937k = integerToNumber.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k, c19006Ok)) {
                        return integerToNumber;
                    }
                    StringToNumber stringToNumber = StringToNumber.f135284c;
                    if (Intrinsics.m151739e(stringToNumber.m122937k(args), c19006Ok)) {
                        return stringToNumber;
                    }
                    if (Intrinsics.m151739e(integerToNumber.m122938l(args), c19006Ok)) {
                        return integerToNumber;
                    }
                    if (Intrinsics.m151739e(stringToNumber.m122938l(args), c19006Ok)) {
                        return stringToNumber;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -1857218874:
                if (name.equals("getIntervalTotalHours")) {
                    return FunctionValidatorKt.m123002d(GetIntervalTotalHours.f134874c, args);
                }
                break;
            case -1843679562:
                if (name.equals("getIntervalTotalWeeks")) {
                    return FunctionValidatorKt.m123002d(GetIntervalTotalWeeks.f134889c, args);
                }
                break;
            case -1776922004:
                if (name.equals("toString")) {
                    ArrayToString arrayToString = ArrayToString.f134481c;
                    Function.MatchResult matchResultM122937k2 = arrayToString.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok2 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k2, c19006Ok2)) {
                        return arrayToString;
                    }
                    BooleanToString booleanToString = BooleanToString.f134491c;
                    if (Intrinsics.m151739e(booleanToString.m122937k(args), c19006Ok2)) {
                        return booleanToString;
                    }
                    ColorToString colorToString = ColorToString.f134564c;
                    if (Intrinsics.m151739e(colorToString.m122937k(args), c19006Ok2)) {
                        return colorToString;
                    }
                    DictToString dictToString = DictToString.f134575c;
                    if (Intrinsics.m151739e(dictToString.m122937k(args), c19006Ok2)) {
                        return dictToString;
                    }
                    IntegerToString integerToString = IntegerToString.f135144c;
                    if (Intrinsics.m151739e(integerToString.m122937k(args), c19006Ok2)) {
                        return integerToString;
                    }
                    NumberToString numberToString = NumberToString.f135159c;
                    if (Intrinsics.m151739e(numberToString.m122937k(args), c19006Ok2)) {
                        return numberToString;
                    }
                    StringToString stringToString = StringToString.f135289c;
                    if (Intrinsics.m151739e(stringToString.m122937k(args), c19006Ok2)) {
                        return stringToString;
                    }
                    UrlToString urlToString = UrlToString.f135329c;
                    if (Intrinsics.m151739e(urlToString.m122937k(args), c19006Ok2)) {
                        return urlToString;
                    }
                    if (Intrinsics.m151739e(arrayToString.m122938l(args), c19006Ok2)) {
                        return arrayToString;
                    }
                    if (Intrinsics.m151739e(booleanToString.m122938l(args), c19006Ok2)) {
                        return booleanToString;
                    }
                    if (Intrinsics.m151739e(colorToString.m122938l(args), c19006Ok2)) {
                        return colorToString;
                    }
                    if (Intrinsics.m151739e(dictToString.m122938l(args), c19006Ok2)) {
                        return dictToString;
                    }
                    if (Intrinsics.m151739e(integerToString.m122938l(args), c19006Ok2)) {
                        return integerToString;
                    }
                    if (Intrinsics.m151739e(numberToString.m122938l(args), c19006Ok2)) {
                        return numberToString;
                    }
                    if (Intrinsics.m151739e(stringToString.m122938l(args), c19006Ok2)) {
                        return stringToString;
                    }
                    if (Intrinsics.m151739e(urlToString.m122938l(args), c19006Ok2)) {
                        return urlToString;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -1730341801:
                if (name.equals("getDictOptInteger")) {
                    return FunctionValidatorKt.m123002d(GetDictOptInteger.f134802c, args);
                }
                break;
            case -1603949422:
                if (name.equals("getBooleanFromDict")) {
                    return FunctionValidatorKt.m123002d(GetBooleanFromDict.f134723c, args);
                }
                break;
            case -1601021533:
                if (name.equals("getDictUrl")) {
                    return FunctionValidatorKt.m123002d(GetDictUrl.f134832c, args);
                }
                break;
            case -1598503635:
                if (name.equals("toBoolean")) {
                    IntegerToBoolean integerToBoolean = IntegerToBoolean.f135134c;
                    Function.MatchResult matchResultM122937k3 = integerToBoolean.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok3 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k3, c19006Ok3)) {
                        return integerToBoolean;
                    }
                    StringToBoolean stringToBoolean = StringToBoolean.f135269c;
                    if (Intrinsics.m151739e(stringToBoolean.m122937k(args), c19006Ok3)) {
                        return stringToBoolean;
                    }
                    if (Intrinsics.m151739e(integerToBoolean.m122938l(args), c19006Ok3)) {
                        return integerToBoolean;
                    }
                    if (Intrinsics.m151739e(stringToBoolean.m122938l(args), c19006Ok3)) {
                        return stringToBoolean;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -1586214751:
                if (name.equals("getOptIntegerFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptIntegerFromDict.f134961c, args);
                }
                break;
            case -1544450268:
                if (name.equals("getOptBooleanFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptBooleanFromArray.f134929f, args);
                }
                break;
            case -1536224128:
                if (name.equals("getArrayColor")) {
                    return FunctionValidatorKt.m123002d(GetArrayColor.f134681f, args);
                }
                break;
            case -1506310026:
                if (name.equals("getIntervalTotalSeconds")) {
                    return FunctionValidatorKt.m123002d(GetIntervalTotalSeconds.f134884c, args);
                }
                break;
            case -1436100668:
                if (name.equals("getIntervalSeconds")) {
                    return FunctionValidatorKt.m123002d(GetIntervalSeconds.f134864c, args);
                }
                break;
            case -1288010167:
                if (name.equals("getSeconds")) {
                    return FunctionValidatorKt.m123002d(GetSeconds.f134995c, args);
                }
                break;
            case -1249364890:
                if (name.equals("getDay")) {
                    return FunctionValidatorKt.m123002d(GetDay.f134750c, args);
                }
                break;
            case -1233067443:
                if (name.equals("replaceAll")) {
                    return FunctionValidatorKt.m123002d(StringReplaceAll.f135259c, args);
                }
                break;
            case -1223509624:
                if (name.equals("getStringFromArray")) {
                    return FunctionValidatorKt.m123002d(GetStringFromArray.f135040f, args);
                }
                break;
            case -1192573227:
                if (name.equals("testRegex")) {
                    return FunctionValidatorKt.m123002d(TestRegex.f135299c, args);
                }
                break;
            case -1180629592:
                if (name.equals("toColor")) {
                    return FunctionValidatorKt.m123002d(StringToColor.f135274c, args);
                }
                break;
            case -1168421440:
                if (name.equals("getIntervalTotalDays")) {
                    return FunctionValidatorKt.m123002d(GetIntervalTotalDays.f134869c, args);
                }
                break;
            case -1162978502:
                if (name.equals("maxInteger")) {
                    return FunctionValidatorKt.m123002d(IntegerMaxValue.f135094c, args);
                }
                break;
            case -1148047119:
                if (name.equals("parseUnixTimeAsLocal")) {
                    return FunctionValidatorKt.m123002d(ParseUnixTimeAsLocal.f135189c, args);
                }
                break;
            case -1137582698:
                if (name.equals("toLowerCase")) {
                    return FunctionValidatorKt.m123002d(ToLowerCase.f135304c, args);
                }
                break;
            case -1133026611:
                if (name.equals("formatDateAsUTC")) {
                    return FunctionValidatorKt.m123002d(FormatDateAsUTC.f134665c, args);
                }
                break;
            case -1131397482:
                if (name.equals("getUrlFromArray")) {
                    return FunctionValidatorKt.m123002d(GetUrlFromArray.f135052f, args);
                }
                break;
            case -1077888264:
                if (name.equals("getArrayOptBoolean")) {
                    return FunctionValidatorKt.m123002d(GetArrayOptBoolean.f134699f, args);
                }
                break;
            case -1072121784:
                if (name.equals("parseUnixTime")) {
                    return FunctionValidatorKt.m123002d(ParseUnixTime.f135184c, args);
                }
                break;
            case -1071222151:
                if (name.equals("getArrayOptNumber")) {
                    return FunctionValidatorKt.m123002d(GetArrayOptNumber.f134708f, args);
                }
                break;
            case -1013579358:
                if (name.equals("getColorFromArray")) {
                    return FunctionValidatorKt.m123002d(GetColorFromArray.f134733f, args);
                }
                break;
            case -1000110441:
                if (name.equals("getDictColor")) {
                    return FunctionValidatorKt.m123002d(GetDictColor.f134765c, args);
                }
                break;
            case -995871928:
                if (name.equals("padEnd")) {
                    PadEndInteger padEndInteger = PadEndInteger.f135164c;
                    Function.MatchResult matchResultM122937k4 = padEndInteger.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok4 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k4, c19006Ok4)) {
                        return padEndInteger;
                    }
                    PadEndString padEndString = PadEndString.f135169c;
                    if (Intrinsics.m151739e(padEndString.m122937k(args), c19006Ok4)) {
                        return padEndString;
                    }
                    if (Intrinsics.m151739e(padEndInteger.m122938l(args), c19006Ok4)) {
                        return padEndInteger;
                    }
                    if (Intrinsics.m151739e(padEndString.m122938l(args), c19006Ok4)) {
                        return padEndString;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -962804868:
                if (name.equals("getOptArrayFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptArrayFromDict.f134924c, args);
                }
                break;
            case -928843967:
                if (name.equals("getArrayOptString")) {
                    return FunctionValidatorKt.m123002d(GetArrayOptString.f134710f, args);
                }
                break;
            case -905815078:
                if (name.equals("setDay")) {
                    return FunctionValidatorKt.m123002d(SetDay.f135194c, args);
                }
                break;
            case -902467307:
                if (name.equals("signum")) {
                    DoubleSignum doubleSignum = DoubleSignum.f134640c;
                    Function.MatchResult matchResultM122937k5 = doubleSignum.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok5 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k5, c19006Ok5)) {
                        return doubleSignum;
                    }
                    IntegerSignum integerSignum = IntegerSignum.f135119c;
                    if (Intrinsics.m151739e(integerSignum.m122937k(args), c19006Ok5)) {
                        return integerSignum;
                    }
                    if (Intrinsics.m151739e(doubleSignum.m122938l(args), c19006Ok5)) {
                        return doubleSignum;
                    }
                    if (Intrinsics.m151739e(integerSignum.m122938l(args), c19006Ok5)) {
                        return integerSignum;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -863899827:
                if (name.equals("getColorFromDict")) {
                    return FunctionValidatorKt.m123002d(GetColorFromDict.f134735c, args);
                }
                break;
            case -823914681:
                if (name.equals("getStoredColorValue")) {
                    GetStoredColorValue getStoredColorValue = GetStoredColorValue.f135005c;
                    Function.MatchResult matchResultM122937k6 = getStoredColorValue.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok6 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k6, c19006Ok6)) {
                        return getStoredColorValue;
                    }
                    GetStoredColorValueString getStoredColorValueString = GetStoredColorValueString.f135010c;
                    if (Intrinsics.m151739e(getStoredColorValueString.m122937k(args), c19006Ok6)) {
                        return getStoredColorValueString;
                    }
                    if (Intrinsics.m151739e(getStoredColorValue.m122938l(args), c19006Ok6)) {
                        return getStoredColorValue;
                    }
                    if (Intrinsics.m151739e(getStoredColorValueString.m122938l(args), c19006Ok6)) {
                        return getStoredColorValueString;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -792903165:
                if (name.equals("getDictFromArray")) {
                    return FunctionValidatorKt.m123002d(GetDictFromArray.f134770f, args);
                }
                break;
            case -775185381:
                if (name.equals("setColorBlue")) {
                    ColorBlueComponentSetter colorBlueComponentSetter = ColorBlueComponentSetter.f134512g;
                    Function.MatchResult matchResultM122937k7 = colorBlueComponentSetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok7 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k7, c19006Ok7)) {
                        return colorBlueComponentSetter;
                    }
                    ColorStringBlueComponentSetter colorStringBlueComponentSetter = ColorStringBlueComponentSetter.f134546g;
                    if (Intrinsics.m151739e(colorStringBlueComponentSetter.m122937k(args), c19006Ok7)) {
                        return colorStringBlueComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorBlueComponentSetter.m122938l(args), c19006Ok7)) {
                        return colorBlueComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorStringBlueComponentSetter.m122938l(args), c19006Ok7)) {
                        return colorStringBlueComponentSetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -757068958:
                if (name.equals("getStoredBooleanValue")) {
                    return FunctionValidatorKt.m123002d(GetStoredBooleanValue.f135000c, args);
                }
                break;
            case -740156815:
                if (name.equals("getDayOfWeek")) {
                    return FunctionValidatorKt.m123002d(GetDayOfWeek.f134755c, args);
                }
                break;
            case -719400499:
                if (name.equals("maxNumber")) {
                    return FunctionValidatorKt.m123002d(DoubleMaxValue.f134610c, args);
                }
                break;
            case -718233908:
                if (name.equals("getDictFromDict")) {
                    return FunctionValidatorKt.m123002d(GetDictFromDict.f134772c, args);
                }
                break;
            case -711609332:
                if (name.equals("getStoredIntegerValue")) {
                    return FunctionValidatorKt.m123002d(GetStoredIntegerValue.f135015c, args);
                }
                break;
            case -637295986:
                if (name.equals("getOptStringFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptStringFromDict.f134975c, args);
                }
                break;
            case -618173803:
                if (name.equals("getDictNumber")) {
                    return FunctionValidatorKt.m123002d(GetDictNumber.f134782c, args);
                }
                break;
            case -593965816:
                if (name.equals("getDictOptUrl")) {
                    GetDictOptUrlWithStringFallback getDictOptUrlWithStringFallback = GetDictOptUrlWithStringFallback.f134817c;
                    Function.MatchResult matchResultM122937k8 = getDictOptUrlWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok8 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k8, c19006Ok8)) {
                        return getDictOptUrlWithStringFallback;
                    }
                    GetDictOptUrlWithUrlFallback getDictOptUrlWithUrlFallback = GetDictOptUrlWithUrlFallback.f134822c;
                    if (Intrinsics.m151739e(getDictOptUrlWithUrlFallback.m122937k(args), c19006Ok8)) {
                        return getDictOptUrlWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getDictOptUrlWithStringFallback.m122938l(args), c19006Ok8)) {
                        return getDictOptUrlWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getDictOptUrlWithUrlFallback.m122938l(args), c19006Ok8)) {
                        return getDictOptUrlWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -567445985:
                if (name.equals("contains")) {
                    return FunctionValidatorKt.m123002d(StringContains.f135229c, args);
                }
                break;
            case -505987374:
                if (name.equals("copySign")) {
                    DoubleCopySign doubleCopySign = DoubleCopySign.f134590c;
                    Function.MatchResult matchResultM122937k9 = doubleCopySign.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok9 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k9, c19006Ok9)) {
                        return doubleCopySign;
                    }
                    IntegerCopySign integerCopySign = IntegerCopySign.f135079c;
                    if (Intrinsics.m151739e(integerCopySign.m122937k(args), c19006Ok9)) {
                        return integerCopySign;
                    }
                    if (Intrinsics.m151739e(doubleCopySign.m122938l(args), c19006Ok9)) {
                        return doubleCopySign;
                    }
                    if (Intrinsics.m151739e(integerCopySign.m122938l(args), c19006Ok9)) {
                        return integerCopySign;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case -496262374:
                if (name.equals("trimRight")) {
                    return FunctionValidatorKt.m123002d(TrimRight.f135324c, args);
                }
                break;
            case -475795619:
                if (name.equals("getDictString")) {
                    return FunctionValidatorKt.m123002d(GetDictString.f134827c, args);
                }
                break;
            case -399551817:
                if (name.equals("toUpperCase")) {
                    return FunctionValidatorKt.m123002d(ToUpperCase.f135309c, args);
                }
                break;
            case -342730167:
                if (name.equals("getOptNumberFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptNumberFromArray.f134966f, args);
                }
                break;
            case -288070202:
                if (name.equals("getOptNumberFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptNumberFromDict.f134968c, args);
                }
                break;
            case -256399843:
                if (name.equals("setMinutes")) {
                    return FunctionValidatorKt.m123002d(SetMinutes.f135209c, args);
                }
                break;
            case -230929496:
                if (name.equals("getIntegerFromDict")) {
                    return FunctionValidatorKt.m123002d(GetIntegerFromDict.f134844c, args);
                }
                break;
            case -181255609:
                if (name.equals("addMillis")) {
                    return FunctionValidatorKt.m123002d(AddMillis.f134469c, args);
                }
                break;
            case -174963751:
                if (name.equals("getUrlFromDict")) {
                    return FunctionValidatorKt.m123002d(GetUrlFromDict.f135054c, args);
                }
                break;
            case -92937393:
                if (name.equals("getStoredNumberValue")) {
                    return FunctionValidatorKt.m123002d(GetStoredNumberValue.f135020c, args);
                }
                break;
            case -74977101:
                if (name.equals("getYear")) {
                    return FunctionValidatorKt.m123002d(GetYear.f135069c, args);
                }
                break;
            case -57828916:
                if (name.equals("getArrayNumber")) {
                    return FunctionValidatorKt.m123002d(GetArrayNumber.f134697f, args);
                }
                break;
            case -33620929:
                if (name.equals("getArrayOptUrl")) {
                    GetArrayOptUrlWithStringFallback getArrayOptUrlWithStringFallback = GetArrayOptUrlWithStringFallback.f134712f;
                    Function.MatchResult matchResultM122937k10 = getArrayOptUrlWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok10 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k10, c19006Ok10)) {
                        return getArrayOptUrlWithStringFallback;
                    }
                    GetArrayOptUrlWithUrlFallback getArrayOptUrlWithUrlFallback = GetArrayOptUrlWithUrlFallback.f134715f;
                    if (Intrinsics.m151739e(getArrayOptUrlWithUrlFallback.m122937k(args), c19006Ok10)) {
                        return getArrayOptUrlWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getArrayOptUrlWithStringFallback.m122938l(args), c19006Ok10)) {
                        return getArrayOptUrlWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getArrayOptUrlWithUrlFallback.m122938l(args), c19006Ok10)) {
                        return getArrayOptUrlWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 96370:
                if (name.equals("abs")) {
                    DoubleAbs doubleAbs = DoubleAbs.f134580c;
                    Function.MatchResult matchResultM122937k11 = doubleAbs.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok11 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k11, c19006Ok11)) {
                        return doubleAbs;
                    }
                    IntegerAbs integerAbs = IntegerAbs.f135074c;
                    if (Intrinsics.m151739e(integerAbs.m122937k(args), c19006Ok11)) {
                        return integerAbs;
                    }
                    if (Intrinsics.m151739e(doubleAbs.m122938l(args), c19006Ok11)) {
                        return doubleAbs;
                    }
                    if (Intrinsics.m151739e(integerAbs.m122938l(args), c19006Ok11)) {
                        return integerAbs;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 99473:
                if (name.equals(TtmlNode.TAG_DIV)) {
                    DoubleDiv doubleDiv = DoubleDiv.f134595c;
                    Function.MatchResult matchResultM122937k12 = doubleDiv.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok12 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k12, c19006Ok12)) {
                        return doubleDiv;
                    }
                    IntegerDiv integerDiv = IntegerDiv.f135084c;
                    if (Intrinsics.m151739e(integerDiv.m122937k(args), c19006Ok12)) {
                        return integerDiv;
                    }
                    if (Intrinsics.m151739e(doubleDiv.m122938l(args), c19006Ok12)) {
                        return doubleDiv;
                    }
                    if (Intrinsics.m151739e(integerDiv.m122938l(args), c19006Ok12)) {
                        return integerDiv;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 107029:
                if (name.equals("len")) {
                    GetArrayLength getArrayLength = GetArrayLength.f134692c;
                    Function.MatchResult matchResultM122937k13 = getArrayLength.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok13 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k13, c19006Ok13)) {
                        return getArrayLength;
                    }
                    StringLength stringLength = StringLength.f135254c;
                    if (Intrinsics.m151739e(stringLength.m122937k(args), c19006Ok13)) {
                        return stringLength;
                    }
                    if (Intrinsics.m151739e(getArrayLength.m122938l(args), c19006Ok13)) {
                        return getArrayLength;
                    }
                    if (Intrinsics.m151739e(stringLength.m122938l(args), c19006Ok13)) {
                        return stringLength;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 107876:
                if (name.equals(AppLovinMediationProvider.MAX)) {
                    DoubleMax doubleMax = DoubleMax.f134605c;
                    Function.MatchResult matchResultM122937k14 = doubleMax.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok14 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k14, c19006Ok14)) {
                        return doubleMax;
                    }
                    IntegerMax integerMax = IntegerMax.f135089c;
                    if (Intrinsics.m151739e(integerMax.m122937k(args), c19006Ok14)) {
                        return integerMax;
                    }
                    if (Intrinsics.m151739e(doubleMax.m122938l(args), c19006Ok14)) {
                        return doubleMax;
                    }
                    if (Intrinsics.m151739e(integerMax.m122938l(args), c19006Ok14)) {
                        return integerMax;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 108114:
                if (name.equals("min")) {
                    DoubleMin doubleMin = DoubleMin.f134615c;
                    Function.MatchResult matchResultM122937k15 = doubleMin.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok15 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k15, c19006Ok15)) {
                        return doubleMin;
                    }
                    IntegerMin integerMin = IntegerMin.f135099c;
                    if (Intrinsics.m151739e(integerMin.m122937k(args), c19006Ok15)) {
                        return integerMin;
                    }
                    if (Intrinsics.m151739e(doubleMin.m122938l(args), c19006Ok15)) {
                        return doubleMin;
                    }
                    if (Intrinsics.m151739e(integerMin.m122938l(args), c19006Ok15)) {
                        return integerMin;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 108290:
                if (name.equals("mod")) {
                    DoubleMod doubleMod = DoubleMod.f134625c;
                    Function.MatchResult matchResultM122937k16 = doubleMod.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok16 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k16, c19006Ok16)) {
                        return doubleMod;
                    }
                    IntegerMod integerMod = IntegerMod.f135109c;
                    if (Intrinsics.m151739e(integerMod.m122937k(args), c19006Ok16)) {
                        return integerMod;
                    }
                    if (Intrinsics.m151739e(doubleMod.m122938l(args), c19006Ok16)) {
                        return doubleMod;
                    }
                    if (Intrinsics.m151739e(integerMod.m122938l(args), c19006Ok16)) {
                        return integerMod;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 108484:
                if (name.equals("mul")) {
                    DoubleMul doubleMul = DoubleMul.f134630c;
                    Function.MatchResult matchResultM122937k17 = doubleMul.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok17 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k17, c19006Ok17)) {
                        return doubleMul;
                    }
                    IntegerMul integerMul = IntegerMul.f135114c;
                    if (Intrinsics.m151739e(integerMul.m122937k(args), c19006Ok17)) {
                        return integerMul;
                    }
                    if (Intrinsics.m151739e(doubleMul.m122938l(args), c19006Ok17)) {
                        return doubleMul;
                    }
                    if (Intrinsics.m151739e(integerMul.m122938l(args), c19006Ok17)) {
                        return integerMul;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 112845:
                if (name.equals("rgb")) {
                    return FunctionValidatorKt.m123002d(ColorRgb.f134535c, args);
                }
                break;
            case 114240:
                if (name.equals("sub")) {
                    DoubleSub doubleSub = DoubleSub.f134645c;
                    Function.MatchResult matchResultM122937k18 = doubleSub.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok18 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k18, c19006Ok18)) {
                        return doubleSub;
                    }
                    IntegerSub integerSub = IntegerSub.f135124c;
                    if (Intrinsics.m151739e(integerSub.m122937k(args), c19006Ok18)) {
                        return integerSub;
                    }
                    if (Intrinsics.m151739e(doubleSub.m122938l(args), c19006Ok18)) {
                        return doubleSub;
                    }
                    if (Intrinsics.m151739e(integerSub.m122938l(args), c19006Ok18)) {
                        return integerSub;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 114251:
                if (name.equals("sum")) {
                    DoubleSum doubleSum = DoubleSum.f134650c;
                    Function.MatchResult matchResultM122937k19 = doubleSum.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok19 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k19, c19006Ok19)) {
                        return doubleSum;
                    }
                    IntegerSum integerSum = IntegerSum.f135129c;
                    if (Intrinsics.m151739e(integerSum.m122937k(args), c19006Ok19)) {
                        return integerSum;
                    }
                    if (Intrinsics.m151739e(doubleSum.m122938l(args), c19006Ok19)) {
                        return doubleSum;
                    }
                    if (Intrinsics.m151739e(integerSum.m122938l(args), c19006Ok19)) {
                        return integerSum;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 3002572:
                if (name.equals("argb")) {
                    return FunctionValidatorKt.m123002d(ColorArgb.f134504c, args);
                }
                break;
            case 3049733:
                if (name.equals("ceil")) {
                    return FunctionValidatorKt.m123002d(DoubleCeil.f134585c, args);
                }
                break;
            case 3568674:
                if (name.equals("trim")) {
                    return FunctionValidatorKt.m123002d(Trim.f135314c, args);
                }
                break;
            case 53078075:
                if (name.equals("minNumber")) {
                    return FunctionValidatorKt.m123002d(DoubleMinValue.f134620c, args);
                }
                break;
            case 81708636:
                if (name.equals("getDictBoolean")) {
                    return FunctionValidatorKt.m123002d(GetDictBoolean.f134760c, args);
                }
                break;
            case 84549268:
                if (name.equals("getArrayString")) {
                    return FunctionValidatorKt.m123002d(GetArrayString.f134717f, args);
                }
                break;
            case 88715890:
                if (name.equals("getNumberValue")) {
                    return FunctionValidatorKt.m123002d(GetNumberValue.f134916c, args);
                }
                break;
            case 97526796:
                if (name.equals("floor")) {
                    return FunctionValidatorKt.m123002d(DoubleFloor.f134600c, args);
                }
                break;
            case 100346066:
                if (name.equals("index")) {
                    return FunctionValidatorKt.m123002d(StringIndex.f135244c, args);
                }
                break;
            case 108704142:
                if (name.equals("round")) {
                    return FunctionValidatorKt.m123002d(DoubleRound.f134635c, args);
                }
                break;
            case 110520564:
                if (name.equals("toUrl")) {
                    return FunctionValidatorKt.m123002d(StringToUrl.f135294c, args);
                }
                break;
            case 181165108:
                if (name.equals("formatDateAsLocalWithLocale")) {
                    return FunctionValidatorKt.m123002d(FormatDateAsLocalWithLocale.f134660c, args);
                }
                break;
            case 215331667:
                if (name.equals("getOptArrayFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptArrayFromArray.f134921f, args);
                }
                break;
            case 232128784:
                if (name.equals("getDictOptNumber")) {
                    return FunctionValidatorKt.m123002d(GetDictOptNumber.f134807c, args);
                }
                break;
            case 272530949:
                if (name.equals("getArrayBoolean")) {
                    return FunctionValidatorKt.m123002d(GetArrayBoolean.f134679f, args);
                }
                break;
            case 294836803:
                if (name.equals("toInteger")) {
                    BooleanToInteger booleanToInteger = BooleanToInteger.f134486c;
                    Function.MatchResult matchResultM122937k20 = booleanToInteger.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok20 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k20, c19006Ok20)) {
                        return booleanToInteger;
                    }
                    NumberToInteger numberToInteger = NumberToInteger.f135154c;
                    if (Intrinsics.m151739e(numberToInteger.m122937k(args), c19006Ok20)) {
                        return numberToInteger;
                    }
                    StringToInteger stringToInteger = StringToInteger.f135279c;
                    if (Intrinsics.m151739e(stringToInteger.m122937k(args), c19006Ok20)) {
                        return stringToInteger;
                    }
                    if (Intrinsics.m151739e(booleanToInteger.m122938l(args), c19006Ok20)) {
                        return booleanToInteger;
                    }
                    if (Intrinsics.m151739e(numberToInteger.m122938l(args), c19006Ok20)) {
                        return numberToInteger;
                    }
                    if (Intrinsics.m151739e(stringToInteger.m122938l(args), c19006Ok20)) {
                        return stringToInteger;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 374506968:
                if (name.equals("getDictOptString")) {
                    return FunctionValidatorKt.m123002d(GetDictOptString.f134812c, args);
                }
                break;
            case 407302472:
                if (name.equals("setMillis")) {
                    return FunctionValidatorKt.m123002d(SetMillis.f135204c, args);
                }
                break;
            case 412791996:
                if (name.equals("getDictOptColor")) {
                    GetDictOptColorWithColorFallback getDictOptColorWithColorFallback = GetDictOptColorWithColorFallback.f134792c;
                    Function.MatchResult matchResultM122937k21 = getDictOptColorWithColorFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok21 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k21, c19006Ok21)) {
                        return getDictOptColorWithColorFallback;
                    }
                    GetDictOptColorWithStringFallback getDictOptColorWithStringFallback = GetDictOptColorWithStringFallback.f134797c;
                    if (Intrinsics.m151739e(getDictOptColorWithStringFallback.m122937k(args), c19006Ok21)) {
                        return getDictOptColorWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getDictOptColorWithColorFallback.m122938l(args), c19006Ok21)) {
                        return getDictOptColorWithColorFallback;
                    }
                    if (Intrinsics.m151739e(getDictOptColorWithStringFallback.m122938l(args), c19006Ok21)) {
                        return getDictOptColorWithStringFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 515198110:
                if (name.equals("decodeUri")) {
                    return FunctionValidatorKt.m123002d(StringDecodeUri.f135234c, args);
                }
                break;
            case 530542161:
                if (name.equals("substring")) {
                    return FunctionValidatorKt.m123002d(StringSubstring.f135264c, args);
                }
                break;
            case 579215519:
                if (name.equals("getBooleanValue")) {
                    return FunctionValidatorKt.m123002d(GetBooleanValue.f134728c, args);
                }
                break;
            case 609553469:
                if (name.equals("getOptUrlFromArray")) {
                    GetOptUrlFromArrayWithStringFallback getOptUrlFromArrayWithStringFallback = GetOptUrlFromArrayWithStringFallback.f134980f;
                    Function.MatchResult matchResultM122937k22 = getOptUrlFromArrayWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok22 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k22, c19006Ok22)) {
                        return getOptUrlFromArrayWithStringFallback;
                    }
                    GetOptUrlFromArrayWithUrlFallback getOptUrlFromArrayWithUrlFallback = GetOptUrlFromArrayWithUrlFallback.f134983f;
                    if (Intrinsics.m151739e(getOptUrlFromArrayWithUrlFallback.m122937k(args), c19006Ok22)) {
                        return getOptUrlFromArrayWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getOptUrlFromArrayWithStringFallback.m122938l(args), c19006Ok22)) {
                        return getOptUrlFromArrayWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getOptUrlFromArrayWithUrlFallback.m122938l(args), c19006Ok22)) {
                        return getOptUrlFromArrayWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 621919548:
                if (name.equals("getMillis")) {
                    return FunctionValidatorKt.m123002d(GetMillis.f134894c, args);
                }
                break;
            case 624675145:
                if (name.equals("getIntegerValue")) {
                    return FunctionValidatorKt.m123002d(GetIntegerValue.f134849c, args);
                }
                break;
            case 648795069:
                if (name.equals("setSeconds")) {
                    return FunctionValidatorKt.m123002d(SetSeconds.f135219c, args);
                }
                break;
            case 671285057:
                if (name.equals("getDictOptBoolean")) {
                    return FunctionValidatorKt.m123002d(GetDictOptBoolean.f134787c, args);
                }
                break;
            case 757893007:
                if (name.equals("padStart")) {
                    PadStartInteger padStartInteger = PadStartInteger.f135174c;
                    Function.MatchResult matchResultM122937k23 = padStartInteger.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok23 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k23, c19006Ok23)) {
                        return padStartInteger;
                    }
                    PadStartString padStartString = PadStartString.f135179c;
                    if (Intrinsics.m151739e(padStartString.m122937k(args), c19006Ok23)) {
                        return padStartString;
                    }
                    if (Intrinsics.m151739e(padStartInteger.m122938l(args), c19006Ok23)) {
                        return padStartInteger;
                    }
                    if (Intrinsics.m151739e(padStartString.m122938l(args), c19006Ok23)) {
                        return padStartString;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 785010124:
                if (name.equals("getArrayUrl")) {
                    return FunctionValidatorKt.m123002d(GetArrayUrl.f134719f, args);
                }
                break;
            case 815452174:
                if (name.equals("getArrayOptInteger")) {
                    return FunctionValidatorKt.m123002d(GetArrayOptInteger.f134706f, args);
                }
                break;
            case 833284859:
                if (name.equals("getStoredUrlValue")) {
                    GetStoredUrlValueWithStringFallback getStoredUrlValueWithStringFallback = GetStoredUrlValueWithStringFallback.f135030c;
                    Function.MatchResult matchResultM122937k24 = getStoredUrlValueWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok24 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k24, c19006Ok24)) {
                        return getStoredUrlValueWithStringFallback;
                    }
                    GetStoredUrlValueWithUrlFallback getStoredUrlValueWithUrlFallback = GetStoredUrlValueWithUrlFallback.f135035c;
                    if (Intrinsics.m151739e(getStoredUrlValueWithUrlFallback.m122937k(args), c19006Ok24)) {
                        return getStoredUrlValueWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getStoredUrlValueWithStringFallback.m122938l(args), c19006Ok24)) {
                        return getStoredUrlValueWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getStoredUrlValueWithUrlFallback.m122938l(args), c19006Ok24)) {
                        return getStoredUrlValueWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 851027282:
                if (name.equals("getOptUrlFromDict")) {
                    GetOptUrlFromDictWithStringFallback getOptUrlFromDictWithStringFallback = GetOptUrlFromDictWithStringFallback.f134985c;
                    Function.MatchResult matchResultM122937k25 = getOptUrlFromDictWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok25 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k25, c19006Ok25)) {
                        return getOptUrlFromDictWithStringFallback;
                    }
                    GetOptUrlFromDictWithUrlFallback getOptUrlFromDictWithUrlFallback = GetOptUrlFromDictWithUrlFallback.f134990c;
                    if (Intrinsics.m151739e(getOptUrlFromDictWithUrlFallback.m122937k(args), c19006Ok25)) {
                        return getOptUrlFromDictWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getOptUrlFromDictWithStringFallback.m122938l(args), c19006Ok25)) {
                        return getOptUrlFromDictWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getOptUrlFromDictWithUrlFallback.m122938l(args), c19006Ok25)) {
                        return getOptUrlFromDictWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 902290499:
                if (name.equals("getArrayFromDict")) {
                    return FunctionValidatorKt.m123002d(GetArrayFromDict.f134685c, args);
                }
                break;
            case 963997617:
                if (name.equals("getColorAlpha")) {
                    ColorAlphaComponentGetter colorAlphaComponentGetter = ColorAlphaComponentGetter.f134498g;
                    Function.MatchResult matchResultM122937k26 = colorAlphaComponentGetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok26 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k26, c19006Ok26)) {
                        return colorAlphaComponentGetter;
                    }
                    ColorStringAlphaComponentGetter colorStringAlphaComponentGetter = ColorStringAlphaComponentGetter.f134540g;
                    if (Intrinsics.m151739e(colorStringAlphaComponentGetter.m122937k(args), c19006Ok26)) {
                        return colorStringAlphaComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorAlphaComponentGetter.m122938l(args), c19006Ok26)) {
                        return colorAlphaComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorStringAlphaComponentGetter.m122938l(args), c19006Ok26)) {
                        return colorStringAlphaComponentGetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 969706838:
                if (name.equals("getColorGreen")) {
                    ColorGreenComponentGetter colorGreenComponentGetter = ColorGreenComponentGetter.f134523g;
                    Function.MatchResult matchResultM122937k27 = colorGreenComponentGetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok27 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k27, c19006Ok27)) {
                        return colorGreenComponentGetter;
                    }
                    ColorStringGreenComponentGetter colorStringGreenComponentGetter = ColorStringGreenComponentGetter.f134556g;
                    if (Intrinsics.m151739e(colorStringGreenComponentGetter.m122937k(args), c19006Ok27)) {
                        return colorStringGreenComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorGreenComponentGetter.m122938l(args), c19006Ok27)) {
                        return colorGreenComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorStringGreenComponentGetter.m122938l(args), c19006Ok27)) {
                        return colorStringGreenComponentGetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 983060420:
                if (name.equals("getColorValue")) {
                    GetColorValue getColorValue = GetColorValue.f134740c;
                    Function.MatchResult matchResultM122937k28 = getColorValue.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok28 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k28, c19006Ok28)) {
                        return getColorValue;
                    }
                    GetColorValueString getColorValueString = GetColorValueString.f134745c;
                    if (Intrinsics.m151739e(getColorValueString.m122937k(args), c19006Ok28)) {
                        return getColorValueString;
                    }
                    if (Intrinsics.m151739e(getColorValue.m122938l(args), c19006Ok28)) {
                        return getColorValue;
                    }
                    if (Intrinsics.m151739e(getColorValueString.m122938l(args), c19006Ok28)) {
                        return getColorValueString;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1012555088:
                if (name.equals("getNumberFromArray")) {
                    return FunctionValidatorKt.m123002d(GetNumberFromArray.f134909f, args);
                }
                break;
            case 1022717043:
                if (name.equals("getOptDictFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptDictFromDict.f134954c, args);
                }
                break;
            case 1098852024:
                if (name.equals("getUrlValue")) {
                    GetUrlValueWithStringFallback getUrlValueWithStringFallback = GetUrlValueWithStringFallback.f135059c;
                    Function.MatchResult matchResultM122937k29 = getUrlValueWithStringFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok29 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k29, c19006Ok29)) {
                        return getUrlValueWithStringFallback;
                    }
                    GetUrlValueWithUrlFallback getUrlValueWithUrlFallback = GetUrlValueWithUrlFallback.f135064c;
                    if (Intrinsics.m151739e(getUrlValueWithUrlFallback.m122937k(args), c19006Ok29)) {
                        return getUrlValueWithUrlFallback;
                    }
                    if (Intrinsics.m151739e(getUrlValueWithStringFallback.m122938l(args), c19006Ok29)) {
                        return getUrlValueWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getUrlValueWithUrlFallback.m122938l(args), c19006Ok29)) {
                        return getUrlValueWithUrlFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1298006409:
                if (name.equals("getOptColorFromArray")) {
                    GetOptColorFromArrayWithColorFallback getOptColorFromArrayWithColorFallback = GetOptColorFromArrayWithColorFallback.f134936f;
                    Function.MatchResult matchResultM122937k30 = getOptColorFromArrayWithColorFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok30 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k30, c19006Ok30)) {
                        return getOptColorFromArrayWithColorFallback;
                    }
                    GetOptColorFromArrayWithStringFallback getOptColorFromArrayWithStringFallback = GetOptColorFromArrayWithStringFallback.f134938f;
                    if (Intrinsics.m151739e(getOptColorFromArrayWithStringFallback.m122937k(args), c19006Ok30)) {
                        return getOptColorFromArrayWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getOptColorFromArrayWithColorFallback.m122938l(args), c19006Ok30)) {
                        return getOptColorFromArrayWithColorFallback;
                    }
                    if (Intrinsics.m151739e(getOptColorFromArrayWithStringFallback.m122938l(args), c19006Ok30)) {
                        return getOptColorFromArrayWithStringFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1309020812:
                if (name.equals("minInteger")) {
                    return FunctionValidatorKt.m123002d(IntegerMinValue.f135104c, args);
                }
                break;
            case 1335732619:
                if (name.equals("getOptBooleanFromDict")) {
                    return FunctionValidatorKt.m123002d(GetOptBooleanFromDict.f134931c, args);
                }
                break;
            case 1346085543:
                if (name.equals("getStringFromDict")) {
                    return FunctionValidatorKt.m123002d(GetStringFromDict.f135042c, args);
                }
                break;
            case 1360482480:
                if (name.equals("setColorRed")) {
                    ColorRedComponentSetter colorRedComponentSetter = ColorRedComponentSetter.f134532g;
                    Function.MatchResult matchResultM122937k31 = colorRedComponentSetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok31 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k31, c19006Ok31)) {
                        return colorRedComponentSetter;
                    }
                    ColorStringRedComponentSetter colorStringRedComponentSetter = ColorStringRedComponentSetter.f134562g;
                    if (Intrinsics.m151739e(colorStringRedComponentSetter.m122937k(args), c19006Ok31)) {
                        return colorStringRedComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorRedComponentSetter.m122938l(args), c19006Ok31)) {
                        return colorRedComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorStringRedComponentSetter.m122938l(args), c19006Ok31)) {
                        return colorStringRedComponentSetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1394182093:
                if (name.equals("setHours")) {
                    return FunctionValidatorKt.m123002d(SetHours.f135199c, args);
                }
                break;
            case 1398793022:
                if (name.equals("setMonth")) {
                    return FunctionValidatorKt.m123002d(SetMonth.f135214c, args);
                }
                break;
            case 1428631719:
                if (name.equals("getIntegerFromArray")) {
                    return FunctionValidatorKt.m123002d(GetIntegerFromArray.f134842f, args);
                }
                break;
            case 1449062308:
                if (name.equals("getColorRed")) {
                    ColorRedComponentGetter colorRedComponentGetter = ColorRedComponentGetter.f134529g;
                    Function.MatchResult matchResultM122937k32 = colorRedComponentGetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok32 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k32, c19006Ok32)) {
                        return colorRedComponentGetter;
                    }
                    ColorStringRedComponentGetter colorStringRedComponentGetter = ColorStringRedComponentGetter.f134560g;
                    if (Intrinsics.m151739e(colorStringRedComponentGetter.m122937k(args), c19006Ok32)) {
                        return colorStringRedComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorRedComponentGetter.m122938l(args), c19006Ok32)) {
                        return colorRedComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorStringRedComponentGetter.m122938l(args), c19006Ok32)) {
                        return colorStringRedComponentGetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1507829577:
                if (name.equals("trimLeft")) {
                    return FunctionValidatorKt.m123002d(TrimLeft.f135319c, args);
                }
                break;
            case 1508134774:
                if (name.equals("encodeUri")) {
                    return FunctionValidatorKt.m123002d(StringEncodeUri.f135239c, args);
                }
                break;
            case 1565972102:
                if (name.equals("getOptColorFromDict")) {
                    GetOptColorFromDictWithColorFallback getOptColorFromDictWithColorFallback = GetOptColorFromDictWithColorFallback.f134941c;
                    Function.MatchResult matchResultM122937k33 = getOptColorFromDictWithColorFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok33 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k33, c19006Ok33)) {
                        return getOptColorFromDictWithColorFallback;
                    }
                    GetOptColorFromDictWithStringFallback getOptColorFromDictWithStringFallback = GetOptColorFromDictWithStringFallback.f134946c;
                    if (Intrinsics.m151739e(getOptColorFromDictWithStringFallback.m122937k(args), c19006Ok33)) {
                        return getOptColorFromDictWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getOptColorFromDictWithColorFallback.m122938l(args), c19006Ok33)) {
                        return getOptColorFromDictWithColorFallback;
                    }
                    if (Intrinsics.m151739e(getOptColorFromDictWithStringFallback.m122938l(args), c19006Ok33)) {
                        return getOptColorFromDictWithStringFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1636968764:
                if (name.equals("getOptDictFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptDictFromArray.f134951f, args);
                }
                break;
            case 1644730933:
                if (name.equals("nowLocal")) {
                    return FunctionValidatorKt.m123002d(NowLocal.f135149c, args);
                }
                break;
            case 1695311327:
                if (name.equals("getNumberFromDict")) {
                    return FunctionValidatorKt.m123002d(GetNumberFromDict.f134911c, args);
                }
                break;
            case 1716172417:
                if (name.equals("getOptStringFromArray")) {
                    return FunctionValidatorKt.m123002d(GetOptStringFromArray.f134973f, args);
                }
                break;
            case 1738128829:
                if (name.equals("setColorAlpha")) {
                    ColorAlphaComponentSetter colorAlphaComponentSetter = ColorAlphaComponentSetter.f134501g;
                    Function.MatchResult matchResultM122937k34 = colorAlphaComponentSetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok34 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k34, c19006Ok34)) {
                        return colorAlphaComponentSetter;
                    }
                    ColorStringAlphaComponentSetter colorStringAlphaComponentSetter = ColorStringAlphaComponentSetter.f134542g;
                    if (Intrinsics.m151739e(colorStringAlphaComponentSetter.m122937k(args), c19006Ok34)) {
                        return colorStringAlphaComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorAlphaComponentSetter.m122938l(args), c19006Ok34)) {
                        return colorAlphaComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorStringAlphaComponentSetter.m122938l(args), c19006Ok34)) {
                        return colorStringAlphaComponentSetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1743838050:
                if (name.equals("setColorGreen")) {
                    ColorGreenComponentSetter colorGreenComponentSetter = ColorGreenComponentSetter.f134526g;
                    Function.MatchResult matchResultM122937k35 = colorGreenComponentSetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok35 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k35, c19006Ok35)) {
                        return colorGreenComponentSetter;
                    }
                    ColorStringGreenComponentSetter colorStringGreenComponentSetter = ColorStringGreenComponentSetter.f134558g;
                    if (Intrinsics.m151739e(colorStringGreenComponentSetter.m122937k(args), c19006Ok35)) {
                        return colorStringGreenComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorGreenComponentSetter.m122938l(args), c19006Ok35)) {
                        return colorGreenComponentSetter;
                    }
                    if (Intrinsics.m151739e(colorStringGreenComponentSetter.m122938l(args), c19006Ok35)) {
                        return colorStringGreenComponentSetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1745084820:
                if (name.equals("getIntervalHours")) {
                    return FunctionValidatorKt.m123002d(GetIntervalHours.f134854c, args);
                }
                break;
            case 1814686973:
                if (name.equals("getBooleanFromArray")) {
                    return FunctionValidatorKt.m123002d(GetBooleanFromArray.f134721f, args);
                }
                break;
            case 1883462358:
                if (name.equals("getIntervalTotalMinutes")) {
                    return FunctionValidatorKt.m123002d(GetIntervalTotalMinutes.f134879c, args);
                }
                break;
            case 1953671716:
                if (name.equals("getIntervalMinutes")) {
                    return FunctionValidatorKt.m123002d(GetIntervalMinutes.f134859c, args);
                }
                break;
            case 1953831815:
                if (name.equals("getStoredStringValue")) {
                    return FunctionValidatorKt.m123002d(GetStoredStringValue.f135025c, args);
                }
                break;
            case 1955294553:
                if (name.equals("getHours")) {
                    return FunctionValidatorKt.m123002d(GetHours.f134837c, args);
                }
                break;
            case 1959905482:
                if (name.equals("getMonth")) {
                    return FunctionValidatorKt.m123002d(GetMonth.f134904c, args);
                }
                break;
            case 1970789287:
                if (name.equals("getColorBlue")) {
                    ColorBlueComponentGetter colorBlueComponentGetter = ColorBlueComponentGetter.f134509g;
                    Function.MatchResult matchResultM122937k36 = colorBlueComponentGetter.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok36 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k36, c19006Ok36)) {
                        return colorBlueComponentGetter;
                    }
                    ColorStringBlueComponentGetter colorStringBlueComponentGetter = ColorStringBlueComponentGetter.f134544g;
                    if (Intrinsics.m151739e(colorStringBlueComponentGetter.m122937k(args), c19006Ok36)) {
                        return colorStringBlueComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorBlueComponentGetter.m122938l(args), c19006Ok36)) {
                        return colorBlueComponentGetter;
                    }
                    if (Intrinsics.m151739e(colorStringBlueComponentGetter.m122938l(args), c19006Ok36)) {
                        return colorStringBlueComponentGetter;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 1975049074:
                if (name.equals("getDictInteger")) {
                    return FunctionValidatorKt.m123002d(GetDictInteger.f134777c, args);
                }
                break;
            case 1985132479:
                if (name.equals("setYear")) {
                    return FunctionValidatorKt.m123002d(SetYear.f135224c, args);
                }
                break;
            case 1992807388:
                if (name.equals("lastIndex")) {
                    return FunctionValidatorKt.m123002d(StringLastIndex.f135249c, args);
                }
                break;
            case 2033316403:
                if (name.equals("getArrayOptColor")) {
                    GetArrayOptColorWithColorFallback getArrayOptColorWithColorFallback = GetArrayOptColorWithColorFallback.f134701f;
                    Function.MatchResult matchResultM122937k37 = getArrayOptColorWithColorFallback.m122937k(args);
                    Function.MatchResult.C19006Ok c19006Ok37 = Function.MatchResult.C19006Ok.f134459a;
                    if (Intrinsics.m151739e(matchResultM122937k37, c19006Ok37)) {
                        return getArrayOptColorWithColorFallback;
                    }
                    GetArrayOptColorWithStringFallback getArrayOptColorWithStringFallback = GetArrayOptColorWithStringFallback.f134703f;
                    if (Intrinsics.m151739e(getArrayOptColorWithStringFallback.m122937k(args), c19006Ok37)) {
                        return getArrayOptColorWithStringFallback;
                    }
                    if (Intrinsics.m151739e(getArrayOptColorWithColorFallback.m122938l(args), c19006Ok37)) {
                        return getArrayOptColorWithColorFallback;
                    }
                    if (Intrinsics.m151739e(getArrayOptColorWithStringFallback.m122938l(args), c19006Ok37)) {
                        return getArrayOptColorWithStringFallback;
                    }
                    throw FunctionValidatorKt.m123001c(name, args);
                }
                break;
            case 2075646548:
                if (name.equals("formatDateAsLocal")) {
                    return FunctionValidatorKt.m123002d(FormatDateAsLocal.f134655c, args);
                }
                break;
            case 2101762217:
                if (name.equals("getMinutes")) {
                    return FunctionValidatorKt.m123002d(GetMinutes.f134899c, args);
                }
                break;
            case 2135485098:
                if (name.equals("getStringValue")) {
                    return FunctionValidatorKt.m123002d(GetStringValue.f135047c, args);
                }
                break;
        }
        throw new EvaluableException("Unknown function name: " + name + '.', null, 2, null);
    }
}
