# Content review log — `hisnul_muslim_seed.json`

Editorial pass over the English fields (`title`, `transliteration`, `translation`) of all 290 adhkar. `arabicText`, `id`, `categoryId`, `orderIndex`, `repeatCount`, `tags`, `notes`, `sourceReference`, all categories and `seedVersion` (9) are byte-identical to the previous file (checked by script).

## Summary

- Entries changed: **218** of 290
- Field changes: title **53**, transliteration **186**, translation **137** (total 376)
- Entries touched per problem class (an entry can be in several classes):
  - 1. English narration / fragments inside `transliteration`: **61**
  - 2. Machine-generated (unreadable) transliteration: **65**
  - 3. Translation errors (punctuation, quotes, typos, mistranslations): **131**
  - 4. Titles: **53**
  - 5. Leftover encodings / style normalisation: **65**

### Conventions applied

- Transliteration style follows the existing good entries: ‘ for ʿayn, hyphen for hamza (`as-aluka`, `shay-in`), `th` for ث/ذ/ظ, long vowels as `ee`/`oo`/`a`, assimilated article (`ar-rahman`, `ash-shaytan`), `Allahumma…`, `sallal-lahu ‘alayhi wasallam` for ﷺ.
- Where the `arabicText` is itself a narration or instruction (e.g. `قال النبي ﷺ: …`, `عن ابن عمر…`, `إذا عطس أحدكم…`), the whole Arabic is transliterated. Where the Arabic is a supplication with only a short rubric such as `(ثلاثاً)` or `(يبدأ برجله اليمنى) ويقول:`, only the supplication is transliterated (as the existing good entries already did); counts stay in the translation.
- Old `/` and `'` hamza markers in transliterations were converted to hyphens so that `'` no longer competes with ‘ (ʿayn).
- "Allaah"/"Allah" and "Aboo"/"Abu" spelling differences were left as they are.

## Needs your decision

> **Update (seed v14):** the seed was checked against the printed Arabic book (see `BOOK_CHECK.md`) and fixed to match it. That settled items **1, 4, 5, 6, 7, 8, 9, 10, 11 and 13** below, and the tashkeel/base-letter/source lists further down where they overlap. Category titles (**14**) now use the English titles from the hisnulMuslimDB repo (seed v14). Still open: **2** (#249 narrator), **3**, **12**, **15** and **16**.

These were **left unchanged** (or only their punctuation was fixed) because they need a scholar's or Arabic reader's decision. Nothing below was guessed.

1. **#278 (The excellence of remembering Allah): the translation is a different hadith from the Arabic.** The Arabic is the *ten times* hadith (`…عشر مرار، كان كمن أعتق أربعة أنفس من ولد إسماعيل`, roughly: "…ten times, it is as if he freed four souls from the descendants of Ismaʿeel"), and `repeatCount` is 10. The English is the *hundred times* hadith ("…a hundred times during the day, has the reward of freeing ten slaves, a hundred good deeds…"). Only punctuation was fixed. Either replace the translation, or replace the Arabic if the hundred-times hadith was intended.
2. **#249: narrator name.** The Arabic says `عبد الله بن عُمَر` (Ibn ʿUmar), but the English says ʿAbdullah Ibn ʿAmr. That is the usual narrator of this hadith, so the Arabic may have a typo. `arabicText` is frozen, so the transliteration follows the Arabic (`‘Umara`) and the English keeps Ibn ‘Amr.
3. **#34 (evening): the translation still uses the morning wording.** The Arabic is `ما أمسى بي` (evening), and the transliteration now says `amsa`. The English still says "what blessing I or any of Your creation have *risen upon*" and adds a note on the evening variant. Rewording it ("…have reached the evening with…") would be a new translation, so it was left.
4. **#185: a second supplication is untranslated.** The Arabic continues `وإن قال: (أعظم الله أجرك، وأحسن عزاءك، وغفر لميتك) فحسن`, but neither the old transliteration nor the translation covers it. I added only `faltasbir waltahtasib`, which the translation's note already mentions.
5. **#188: number and missing phrase.** The Arabic has `أسألُ الله` ("**I** ask Allah"). I changed the transliteration from `nas-alul-laha` to `as-alul-laha`, but the translation still says "**we** ask Allah". The bracketed phrase `[ويرحم الله المستقدمين منا والمستأخرين]` is also in neither the transliteration nor the translation.
6. **#204: `rabbana` or `rabbuna`?** The Arabic is vowelled `ربَّنا` (vocative "O our Lord"). The transliteration (`rabbuna`) and translation ("He is our Lord") follow the other reading. Both readings are known, so this was left.
7. **#274: which part of the night?** The translation says "in the *middle* of the night". The Arabic `جوف الليل الآخر` is usually rendered "the *last part* of the night".
8. **#290: an extra closing line.** The translation ends with "Peace and blessing be upon our Prophet, Muhammad, and upon his family and his Companions, all of them." This is the book's closing formula, not part of this hadith's Arabic. Decide whether to keep it.
9. **#13 / #38 / #66: `shirk` or `sharak`?** The Arabic is vowelled `وشَرَكِهِ` (*sharakihi*, "his snares"). The transliteration (`washirkih`) and translation ("the evil and shirk of the devil") follow the *shirkihi* reading, which is also reported. This was left as is.
10. **#86: an untranslated instruction.** The Arabic ends with the instruction `ثُمَّ لِيُسَلِّم على أهلِهِ` ("then let him greet his family"), which is in neither the transliteration nor the translation. The policy above keeps rubrics out of the transliteration, but the English may want it.
11. **#62: word order.** The Arabic `أموت وأحيا` is "I die and I live", but the translation reads "I live and die".
12. **#2–4, #27–29, #137: no transliteration.** These Quran recitations and the bad-dream instructions have none (`null`). They were left empty, because filling empty fields was out of scope.
13. **#228: placeholder source.** `sourceReference` is the placeholder `[TO DO]`. This was out of scope and not touched.
14. **Category titles were not edited.** The brief said categories were done. These still have visible problems; the suggestions are only proposals:
    - cat 21 "Invocations during Ruki' (bowing in prayer)" and cat 22 "Invocations for rising from the Ruki'": "Ruku‘"
    - cat 28 "…the final Tash-ahhud…": "Tashahhud"
    - cat 37 "…or a powerful ruler.": drop the trailing "."
    - cat 41 "Invocations for if you are stricken by in your faith": "…stricken by doubt in your faith"
    - cat 42 "Invocations for the setting of a debt": "settling"
    - cat 52 "Invocations of the terminal ill": "terminally ill"
    - cat 63 "Invocation for when it thunder": "thunders"
    - cat 108 "…upon the Prophet pbuh": "(PBUH)", to match the dhikr titles
15. **Book cross-references.** "#198" in #178 and "#55 & #56" in #222 are numbers from the printed book, not dataset ids. In the app they point at unrelated entries. Remove them or remap them.
16. **Hamza spelling.** New text writes hamza + u as `-u` (`thana-uk`, `jaza-us`, `yaqra-u`). Older entries use `-o` (`thana-ol`, `qada-ok`, `tasha-o`). Both are readable; unifying them is a style choice.

### Changes made with more than punctuation impact — please double-check

- **New Quran transliterations:** Ayat al-Kursi (#1, #26, #53, #57), al-Baqarah 285–286 (#58), Al ʿImran 190–200 (#72) and the three Quls (#52, #56) were rewritten from scratch, because the old machine output was unreadable. Please have someone who reads Arabic proof them.
- **Other new transliterations:**
  - Replacing machine output: #62, 67, 77, 80, 90, 92, 94, 103, 111, 138, 148, 156, 157, 161, 163–166, 172, 196, 201, 208, 209, 212, 221–225, 233, 236, 237, 242–252, 254, 259, 261, 262, 264, 265, 267, 271, 272, 274–276, 289, 290. A script compared each with the old machine text (normalised for spelling) and found only vowel and case-ending differences. That check caught and fixed one error, in #275.
  - Narrations or text that previously had no usable transliteration: #134, 152, 153, 158, 168, 169, 174, 178, 181, 202, 211, 214, 218, 230, 240, 241, 257, 260, 266, 273, 277–287. These had nothing to compare against, so they need a read by eye.
- **Translations whose wording changed** (found by a word-level diff of every changed translation; pure typo fixes like angles→angels are not listed):
  - #14/#39 (All-Seeing → All-Hearing)
  - #33, #42, #43 (evening versions)
  - #64 ("and Lord of the earth")
  - #75 ("(the Exalted)" instead of the Arabic word تعالى)
  - #86 ("Allah, our Lord")
  - #99 (added "(three times)", from ثلاثاً)
  - #121 ("The word ‘al’")
  - #137 (dropped the last item)
  - #145 ("The Supreme")
  - #153 ("what I fear", "Glorious are")
  - #157 ("messengers")
  - #208 ("invited")
  - #220 (new)
  - #266 ("then supplicate")
  - #268 (new)
  - #288 (word order)
- **Transliteration content changes** (not just spelling):
  - #5, #30, #33, #34, #42, #43 (wrong morning/evening variant, or missing words)
  - #64, #86, #135, #175, #198 (restored missing words)
  - #150: `ajoolu` became `ahoolu` to match the Arabic أحول. `ajoolu` is a known variant reading, so revert it if you prefer that reading.
  - #162: `in` became `itha` (إذا)
  - #174: `lasakarat` became `sakarat`, to match the Arabic as written
  - #185 (added `faltasbir waltahtasib`)
  - #188 (`as-alul-laha`)
- **#220 (reply to "May Allah forgive you"):** the transliteration, translation and title were all copied from #221 ("Jazakal-lahu khayran…"), but this entry's Arabic is only `ولك`. It now reads `Walak` / "And you." / "And you".
- **#208:** "If you are **not** invited (to a meal), then answer" was changed to "If you are invited…" (`إذا دُعِيَ أحدكم فليجب`).
- **#14 / #39:** `السميع` was mistranslated as "The All-Seeing" and is now "The All-Hearing".
- **#145:** restored the dropped "the Magnificent" (`العظيم`). The old text read "except Allah Forbearing".
- **#64:** added "Lord of the earth" (`وربَّ الأرضِ`), which was missing from both the transliteration and the translation.
- **#157:** "His Messenger" was changed to "His messengers" (`رُسُله`, plural).
- **#33, #42, #43 (evening):** the Arabic is the evening version, but the transliteration and/or translation were the morning version. Both now follow the Arabic, and the evening title was already right.
- **#5:** the morning entry's transliteration had the evening wording (`hathihil-laylah`). It now follows the Arabic (`hathal-yawm`).
- **#137:** dropped the last item, "(Get up and pray if you so desire.)". It is not in this entry's Arabic and is the very next entry, #138.
- **#268:** the translation was empty. It now has the dataset's standard rendering of `لا إله إلا الله`.


## Changed entries

### #1 — Words of remembrance for morning

**title** — Stray space before colon

- **Before:** Recite Ayat-Al-Kursiy (Al-Baqarah :255)
- **After:** Recite Ayat-Al-Kursiy (Al-Baqarah: 255)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (includes the isti‘athah that opens the Arabic)

- **Before:** A'uwdhu bialllahi mina alshhaytaani alrrajiymi alllahu la iilaha iila huwa alhayyu alqayyuwmu la taakhudhuhu sinahun wala nawmun llahu maa fi alssamawaati wamaa fi alardi man dhaa alladhiy yashfa'u 'indahu iila biiidhnihi ya'lamu maa bayna aydiyhim wamaa khalfahum wala yuhiytuwna bishay'in mmin 'ilmihi iila bimaa shaa' wasi'a kursiyyuhu alssamawaati waalarda wala yauuwduhu hifzuhumaa wahuwa al'aliyyu al'aziymu
- **After:** A‘oothu billahi minash-shaytanir-rajeem. Allahu la ilaha illa huwal-hayyul-qayyoom, la ta-khuthuhu sinatun wala nawm, lahu ma fis-samawati wama fil-ard, man thal-lathee yashfa‘u ‘indahu illa bi-ithnih, ya‘lamu ma bayna aydeehim wama khalfahum, wala yuheetoona bishay-in min ‘ilmihi illa bima sha-a, wasi‘a kursiyyuhus-samawati wal-ard, wala ya-ooduhu hifthuhuma, wahuwal-‘aliyyul-‘atheem

### #5 — Words of remembrance for morning

**transliteration** — Transliteration used the evening wording (hathihil-laylah / ba‘daha) but the Arabic is the morning version (هذا اليوم / بعده); also added the missing 'ma fee' before the second 'hathal-yawm'

- **Before:** Asbahna wa-asbahal-mulku lillah walhamdu lillah la ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer, rabbi as-aluka khayra ma fee hathihil-laylah, wakhayra ma ba‘daha, wa-a‘oothu bika min sharri hathihil-laylah, washarri ma ba‘daha, rabbi a‘oothu bika minal-kasal, wasoo-il kibar, rabbi a‘oothu bika min ‘athabin fin-nar, wa‘athabin fil-qabr
- **After:** Asbahna wa-asbahal-mulku lillah walhamdu lillah la ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer, rabbi as-aluka khayra ma fee hathal-yawm, wakhayra ma ba‘dah, wa-a‘oothu bika min sharri ma fee hathal-yawm, washarri ma ba‘dah, rabbi a‘oothu bika minal-kasal, wasoo-il kibar, rabbi a‘oothu bika min ‘athabin fin-nar, wa‘athabin fil-qabr

**translation** — Removed wrapping ‘…’ quotes, stray comma after 'Allaah' and space before comma

- **Before:** ‘We have reached the morning and at this very time unto Allaah, belongs all sovereignty , and all praise is for Allaah. None has the right to be worshipped except Allaah, alone, without any partner, to Him belong all sovereignty and praise and He is over all things omnipotent. My Lord, I ask You for the good of this day and the good of what follows it and I take refuge in You from the evil of this day and the evil of what follows it. My Lord, I take refuge in You from laziness and senility. My Lord, I take refuge in You from torment in the Fire and punishment in the grave.’
- **After:** We have reached the morning and at this very time unto Allaah belongs all sovereignty, and all praise is for Allaah. None has the right to be worshipped except Allaah, alone, without any partner, to Him belong all sovereignty and praise and He is over all things omnipotent. My Lord, I ask You for the good of this day and the good of what follows it and I take refuge in You from the evil of this day and the evil of what follows it. My Lord, I take refuge in You from laziness and senility. My Lord, I take refuge in You from torment in the Fire and punishment in the grave.

### #6 — Words of remembrance for morning

**title** — Capitalised 'Your' to match the fixed translation

- **Before:** O Allah, by your leave we have reached...
- **After:** O Allah, by Your leave we have reached...

**transliteration** — Fixed misplaced comma

- **Before:** Allahumma bika asbahna wabika amsayna, wabika nahya ,wabika namootu wa-ilaykan-nushoor
- **After:** Allahumma bika asbahna wabika amsayna, wabika nahya, wabika namootu wa-ilaykan-nushoor

**translation** — Capitalised 'Your' (refers to Allah) and removed stray closing parenthesis

- **Before:** O Allah, by your leave we have reached the morning and by Your leave we have reached the evening, by Your leave we live and die and unto You is our resurrection. In the evening: O Allah, by Your leave we have reached the evening and by Your leave we have reached the morning, by Your leave we live and die and unto You is our return.)
- **After:** O Allah, by Your leave we have reached the morning and by Your leave we have reached the evening, by Your leave we live and die and unto You is our resurrection. In the evening: O Allah, by Your leave we have reached the evening and by Your leave we have reached the morning, by Your leave we live and die and unto You is our return.

### #8 — Words of remembrance for morning

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('.) instead of (asbahtu')

- **Before:** Allahumma innee asbahtu oshhiduk, wa-oshhidu hamalata ‘arshik, wamala-ikatak, wajamee‘a khalqik, annaka antal-lahu la ilaha illa ant, wahdaka la shareeka lak, wa-anna Muhammadan ‘abduka warasooluk .) instead of (asbahtu
- **After:** Allahumma innee asbahtu oshhiduk, wa-oshhidu hamalata ‘arshik, wamala-ikatak, wajamee‘a khalqik, annaka antal-lahu la ilaha illa ant, wahdaka la shareeka lak, wa-anna Muhammadan ‘abduka warasooluk

**translation** — Typo 'angles' -> 'angels'; fixed broken parentheses in the evening note

- **Before:** O Allah, verily I have reached the morning and call on You, the bearers of Your throne, Your angles, and all of Your creation to witness that You are Allah, none has the right to be worshipped except You, alone, without partner and that Muhammad is Your Servant and Messenger. (four times in the morning & evening)(Note: for the evening, one reads (amsaytu. instead of (asbahtu).)
- **After:** O Allah, verily I have reached the morning and call on You, the bearers of Your throne, Your angels, and all of Your creation to witness that You are Allah, none has the right to be worshipped except You, alone, without partner and that Muhammad is Your Servant and Messenger. (four times in the morning & evening) (Note: for the evening, one reads amsaytu instead of asbahtu.)

### #9 — Words of remembrance for morning

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('.) instead of (asbaha')

- **Before:** Allahumma ma asbaha bee min ni‘matin, aw bi-ahadin min khalqik, faminka wahdaka la shareeka lak, falakal-hamdu walakash-shukr.) instead of (asbaha
- **After:** Allahumma ma asbaha bee min ni‘matin, aw bi-ahadin min khalqik, faminka wahdaka la shareeka lak, falakal-hamdu walakash-shukr

**translation** — Fixed unbalanced parentheses / stray punctuation in the evening note

- **Before:** O Allah, what blessing I or any of Your creation have risen upon, is from You alone, without partner, so for You is all praise and unto You all thanks. (…whoever says this in the morning has indeed offered his day’s thanks and whoever says this in the evening has indeed offered his night’s thanks.)(Note: for the evening, one reads (amsa. instead of (asbaha).)
- **After:** O Allah, what blessing I or any of Your creation have risen upon, is from You alone, without partner, so for You is all praise and unto You all thanks. (…whoever says this in the morning has indeed offered his day’s thanks and whoever says this in the evening has indeed offered his night’s thanks.) (Note: for the evening, one reads amsa instead of asbaha.)

### #10 — Words of remembrance for morning

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('..)(')

- **Before:** Allahumma ‘afinee fee badanee, allahumma ‘afinee fee sam‘ee, allahumma ‘afinee fee basaree, la ilaha illa ant..)(Allahumma innee a‘oothu bika minal-kufr, walfaqr, wa-a‘oothu bika min ‘athabil-qabr, la ilaha illa ant
- **After:** Allahumma ‘afinee fee badanee, allahumma ‘afinee fee sam‘ee, allahumma ‘afinee fee basaree, la ilaha illa ant. Allahumma innee a‘oothu bika minal-kufr, walfaqr, wa-a‘oothu bika min ‘athabil-qabr, la ilaha illa ant

**translation** — Unwrapped the second supplication from parentheses (it is part of the dhikr, not a note) and removed the doubled closing parenthesis

- **Before:** O Allah, grant my body health, O Allah, grant my hearing health, O Allah, grant my sight health. None has the right to be worshipped except You. (three times) (O Allah, I take refuge with You from disbelief and poverty, and I take refuge with You from the punishment of the grave. None has the right to be worshipped except You. (three times))
- **After:** O Allah, grant my body health, O Allah, grant my hearing health, O Allah, grant my sight health. None has the right to be worshipped except You. (three times) O Allah, I take refuge with You from disbelief and poverty, and I take refuge with You from the punishment of the grave. None has the right to be worshipped except You. (three times)

### #11 — Words of remembrance for morning

**translation** — Removed stray closing quote

- **Before:** Allah is Sufficient for me, none has the right to be worshipped except Him, upon Him I rely and He is Lord of the exalted throne.’ (Recite seven times in Arabic.)
- **After:** Allah is Sufficient for me, none has the right to be worshipped except Him, upon Him I rely and He is Lord of the exalted throne. (Recite seven times in Arabic.)

### #13 — Words of remembrance for morning

**transliteration** — Hyphen convention (matches #66)

- **Before:** Allahumma ‘alimal-ghaybi washshahadah, fatiras-samawati wal-ard, rabba kulli shayin wamaleekah, ashhadu an la ilaha illa ant, a‘oothu bika min sharri nafsee wamin sharrish-shaytani washirkih, waan aqtarifa ‘ala nafsee soo-an aw ajurrahu ila muslim
- **After:** Allahumma ‘alimal-ghaybi washshahadah, fatiras-samawati wal-ard, rabba kulli shayin wamaleekah, ashhadu an la ilaha illa ant, a‘oothu bika min sharri nafsee wamin sharrish-shaytani washirkih, wa-an aqtarifa ‘ala nafsee soo-an aw ajurrahu ila muslim

### #14 — Words of remembrance for morning

**translation** — السميع is 'The All-Hearing', not 'The All-Seeing' (mistranslation); removed stray closing quote and added space

- **Before:** In the name of Allah with whose name nothing is harmed on earth nor in the heavens and He is The All-Seeing, The All-Knowing.’(three times)
- **After:** In the name of Allah with whose name nothing is harmed on earth nor in the heavens and He is The All-Hearing, The All-Knowing. (three times)

### #15 — Words of remembrance for morning

**translation** — Removed stray closing quote, added space

- **Before:** I am pleased with Allah as a Lord, and Islam as a religion and Muhammad as a Prophet.’(three times)
- **After:** I am pleased with Allah as a Lord, and Islam as a religion and Muhammad as a Prophet. (three times)

### #16 — Words of remembrance for morning

**transliteration** — '/' hamza marker -> hyphen, as used elsewhere (as-aluka, shay-in)

- **Before:** Ya hayyu ya qayyoom, birahmatika astagheeth, aslih lee sha/nee kullah, wala takilnee ila nafsee tarfata ‘ayn
- **After:** Ya hayyu ya qayyoom, birahmatika astagheeth, aslih lee sha-nee kullah, wala takilnee ila nafsee tarfata ‘ayn

### #17 — Words of remembrance for morning

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (the evening variant and 'For the evening, the supplication is read as follows:' are not in this entry's Arabic)

- **Before:** Asbahna wa-asbahal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathal-yawm, fat-hahu, wanasrahu, wanoorahu, wabarakatahu, wahudahu, wa-a‘oothu bika min sharri ma feehi, washarri ma ba‘dah.)For the evening, the supplication is read as follows: (Amsayna wa-amsal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathihil-laylah, fat-haha, wanasraha, wanooraha, wabarakataha, wahudaha, wa-a‘oothu bika min sharri ma feeha washarri ma ba‘daha
- **After:** Asbahna wa-asbahal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathal-yawm, fat-hahu, wanasrahu, wanoorahu, wabarakatahu, wahudahu, wa-a‘oothu bika min sharri ma feehi, washarri ma ba‘dah

**translation** — Removed stray closing parenthesis at the end

- **Before:** We have reached the morning and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of this day, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of this day and the evil that follows it. For the evening, the supplication is read as follows: We have reached the evening and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of tonight, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of tonight and the evil that follows it.)
- **After:** We have reached the morning and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of this day, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of this day and the evil that follows it. For the evening, the supplication is read as follows: We have reached the evening and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of tonight, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of tonight and the evil that follows it.

### #18 — Words of remembrance for morning

**translation** — Removed stray 'u' (leftover honorific glyph from the source font) and added space between notes

- **Before:** We rise upon the fitrah of Islam, and the word of pure faith, and upon the religion of our Prophet Muhammad and the religion of our forefather Ibraheem, who was a Muslim and of true faith and was not of those who associate others with Allah. (fitrah: the religion of Islam, the way of Ibraheem u.)(Note: for the evening, one reads amsayna instead of asbahna.)
- **After:** We rise upon the fitrah of Islam, and the word of pure faith, and upon the religion of our Prophet Muhammad and the religion of our forefather Ibraheem, who was a Muslim and of true faith and was not of those who associate others with Allah. (fitrah: the religion of Islam, the way of Ibraheem.) (Note: for the evening, one reads amsayna instead of asbahna.)

### #20 — Words of remembrance for morning

**translation** — Removed doubled brackets

- **Before:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. ([ten times or once if lazy])
- **After:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. (ten times, or once if lazy)

### #21 — Words of remembrance for morning

**translation** — Removed doubled parentheses

- **Before:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. ((one hundred times every day))
- **After:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. (one hundred times every day)

### #24 — Words of remembrance for morning

**transliteration** — Normalised to the dataset's romanisation style (was 'Astaghfirullaaha wa 'atoobu 'ilayhi', using ' for hamza which clashes with ‘ for ʿayn)

- **Before:** Astaghfirullaaha wa 'atoobu 'ilayhi
- **After:** Astaghfirul-laha wa-atoobu ilayh

**translation** — Removed wrapping quotes; count in ( ) like other entries

- **Before:** ‘I seek Allaah’s forgiveness and I turn to Him in repentance.’ [one hundred times a day]
- **After:** I seek Allaah’s forgiveness and I turn to Him in repentance. (one hundred times a day)

### #25 — Words of remembrance for morning

**transliteration** — Normalised to the dataset's romanisation style (was 'Allaahumma salli wa sallim 'alaa Nabiyyinaa Muhammadin' with ' for ʿayn)

- **Before:** Allaahumma salli wa sallim 'alaa Nabiyyinaa Muhammadin
- **After:** Allahumma salli wasallim ‘ala nabiyyina Muhammad

**translation** — Removed wrapping quotes; count in ( ) like other entries

- **Before:** ‘O Allaah, send prayers and peace upon our Prophet Muhammad.’ [ten times]
- **After:** O Allaah, send prayers and peace upon our Prophet Muhammad. (ten times)

### #26 — Words of remembrance for evening

**title** — Stray space before colon

- **Before:** Recite Ayat-Al-Kursiy (Al-Baqarah :255)
- **After:** Recite Ayat-Al-Kursiy (Al-Baqarah: 255)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (includes the isti‘athah that opens the Arabic)

- **Before:** A'uwdhu bialllahi mina alshhaytaani alrrajiymi alllahu la iilaha iila huwa alhayyu alqayyuwmu la taakhudhuhu sinahun wala nawmun llahu maa fi alssamawaati wamaa fi alardi man dhaa alladhiy yashfa'u 'indahu iila biiidhnihi ya'lamu maa bayna aydiyhim wamaa khalfahum wala yuhiytuwna bishay'in mmin 'ilmihi iila bimaa shaa' wasi'a kursiyyuhu alssamawaati waalarda wala yauuwduhu hifzuhumaa wahuwa al'aliyyu al'aziymu
- **After:** A‘oothu billahi minash-shaytanir-rajeem. Allahu la ilaha illa huwal-hayyul-qayyoom, la ta-khuthuhu sinatun wala nawm, lahu ma fis-samawati wama fil-ard, man thal-lathee yashfa‘u ‘indahu illa bi-ithnih, ya‘lamu ma bayna aydeehim wama khalfahum, wala yuheetoona bishay-in min ‘ilmihi illa bima sha-a, wasi‘a kursiyyuhus-samawati wal-ard, wala ya-ooduhu hifthuhuma, wahuwal-‘aliyyul-‘atheem

### #30 — Words of remembrance for evening

**transliteration** — Added missing 'ma fee' (Arabic: من شر ما في هذه الليلة)

- **Before:** Amsayna wa-amsal-mulku lillah walhamdu lillah la ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer, rabbi as-aluka khayra ma fee hathihil-laylah, wakhayra ma ba‘daha, wa-a‘oothu bika min sharri hathihil-laylah, washarri ma ba‘daha, rabbi a‘oothu bika minal-kasal, wasoo-il kibar, rabbi a‘oothu bika min ‘athabin fin-nar, wa‘athabin fil-qabr
- **After:** Amsayna wa-amsal-mulku lillah walhamdu lillah la ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer, rabbi as-aluka khayra ma fee hathihil-laylah, wakhayra ma ba‘daha, wa-a‘oothu bika min sharri ma fee hathihil-laylah, washarri ma ba‘daha, rabbi a‘oothu bika minal-kasal, wasoo-il kibar, rabbi a‘oothu bika min ‘athabin fin-nar, wa‘athabin fil-qabr

### #33 — Words of remembrance for evening

**transliteration** — Arabic is the evening version (أمسيت) but transliteration said 'asbahtu'; removed trailing fragment '.) instead of (asbahtu'

- **Before:** Allahumma innee asbahtu oshhiduk, wa-oshhidu hamalata ‘arshik, wamala-ikatak, wajamee‘a khalqik, annaka antal-lahu la ilaha illa ant, wahdaka la shareeka lak, wa-anna Muhammadan ‘abduka warasooluk .) instead of (asbahtu
- **After:** Allahumma innee amsaytu oshhiduk, wa-oshhidu hamalata ‘arshik, wamala-ikatak, wajamee‘a khalqik, annaka antal-lahu la ilaha illa ant, wahdaka la shareeka lak, wa-anna Muhammadan ‘abduka warasooluk

**translation** — Arabic (أمسيت) and title are the evening version but translation said 'morning'; typo 'angles' -> 'angels'; dropped the now-redundant, broken '(Note: for the evening, one reads (amsaytu. instead of (asbahtu).)'

- **Before:** O Allah, verily I have reached the morning and call on You, the bearers of Your throne, Your angles, and all of Your creation to witness that You are Allah, none has the right to be worshipped except You, alone, without partner and that Muhammad is Your Servant and Messenger. (four times in the morning & evening)(Note: for the evening, one reads (amsaytu. instead of (asbahtu).)
- **After:** O Allah, verily I have reached the evening and call on You, the bearers of Your throne, Your angels, and all of Your creation to witness that You are Allah, none has the right to be worshipped except You, alone, without partner and that Muhammad is Your Servant and Messenger. (four times in the morning & evening)

### #34 — Words of remembrance for evening

**transliteration** — Arabic is the evening version (ما أمسى) but transliteration said 'asbaha'; removed trailing fragment '.) instead of (asbaha'

- **Before:** Allahumma ma asbaha bee min ni‘matin, aw bi-ahadin min khalqik, faminka wahdaka la shareeka lak, falakal-hamdu walakash-shukr.) instead of (asbaha
- **After:** Allahumma ma amsa bee min ni‘matin, aw bi-ahadin min khalqik, faminka wahdaka la shareeka lak, falakal-hamdu walakash-shukr

**translation** — Fixed unbalanced parentheses / stray punctuation in the evening note (main sentence left as is - see Needs your decision)

- **Before:** O Allah, what blessing I or any of Your creation have risen upon, is from You alone, without partner, so for You is all praise and unto You all thanks. (…whoever says this in the morning has indeed offered his day’s thanks and whoever says this in the evening has indeed offered his night’s thanks.)(Note: for the evening, one reads (amsa. instead of (asbaha).)
- **After:** O Allah, what blessing I or any of Your creation have risen upon, is from You alone, without partner, so for You is all praise and unto You all thanks. (…whoever says this in the morning has indeed offered his day’s thanks and whoever says this in the evening has indeed offered his night’s thanks.) (Note: for the evening, one reads amsa instead of asbaha.)

### #35 — Words of remembrance for evening

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('..)(')

- **Before:** Allahumma ‘afinee fee badanee, allahumma ‘afinee fee sam‘ee, allahumma ‘afinee fee basaree, la ilaha illa ant..)(Allahumma innee a‘oothu bika minal-kufr, walfaqr, wa-a‘oothu bika min ‘athabil-qabr, la ilaha illa ant
- **After:** Allahumma ‘afinee fee badanee, allahumma ‘afinee fee sam‘ee, allahumma ‘afinee fee basaree, la ilaha illa ant. Allahumma innee a‘oothu bika minal-kufr, walfaqr, wa-a‘oothu bika min ‘athabil-qabr, la ilaha illa ant

**translation** — Unwrapped the second supplication from parentheses (it is part of the dhikr, not a note) and removed the doubled closing parenthesis

- **Before:** O Allah, grant my body health, O Allah, grant my hearing health, O Allah, grant my sight health. None has the right to be worshipped except You. (three times) (O Allah, I take refuge with You from disbelief and poverty, and I take refuge with You from the punishment of the grave. None has the right to be worshipped except You. (three times))
- **After:** O Allah, grant my body health, O Allah, grant my hearing health, O Allah, grant my sight health. None has the right to be worshipped except You. (three times) O Allah, I take refuge with You from disbelief and poverty, and I take refuge with You from the punishment of the grave. None has the right to be worshipped except You. (three times)

### #36 — Words of remembrance for evening

**translation** — Removed stray closing quote

- **Before:** Allah is Sufficient for me, none has the right to be worshipped except Him, upon Him I rely and He is Lord of the exalted throne.’ (Recite seven times in Arabic.)
- **After:** Allah is Sufficient for me, none has the right to be worshipped except Him, upon Him I rely and He is Lord of the exalted throne. (Recite seven times in Arabic.)

### #38 — Words of remembrance for evening

**transliteration** — Hyphen convention (matches #66)

- **Before:** Allahumma ‘alimal-ghaybi washshahadah, fatiras-samawati wal-ard, rabba kulli shayin wamaleekah, ashhadu an la ilaha illa ant, a‘oothu bika min sharri nafsee wamin sharrish-shaytani washirkih, waan aqtarifa ‘ala nafsee soo-an aw ajurrahu ila muslim
- **After:** Allahumma ‘alimal-ghaybi washshahadah, fatiras-samawati wal-ard, rabba kulli shayin wamaleekah, ashhadu an la ilaha illa ant, a‘oothu bika min sharri nafsee wamin sharrish-shaytani washirkih, wa-an aqtarifa ‘ala nafsee soo-an aw ajurrahu ila muslim

### #39 — Words of remembrance for evening

**translation** — السميع is 'The All-Hearing', not 'The All-Seeing' (mistranslation); removed stray closing quote and added space

- **Before:** In the name of Allah with whose name nothing is harmed on earth nor in the heavens and He is The All-Seeing, The All-Knowing.’(three times)
- **After:** In the name of Allah with whose name nothing is harmed on earth nor in the heavens and He is The All-Hearing, The All-Knowing. (three times)

### #40 — Words of remembrance for evening

**translation** — Removed stray closing quote, added space

- **Before:** I am pleased with Allah as a Lord, and Islam as a religion and Muhammad as a Prophet.’(three times)
- **After:** I am pleased with Allah as a Lord, and Islam as a religion and Muhammad as a Prophet. (three times)

### #41 — Words of remembrance for evening

**transliteration** — '/' hamza marker -> hyphen, as used elsewhere (as-aluka, shay-in)

- **Before:** Ya hayyu ya qayyoom, birahmatika astagheeth, aslih lee sha/nee kullah, wala takilnee ila nafsee tarfata ‘ayn
- **After:** Ya hayyu ya qayyoom, birahmatika astagheeth, aslih lee sha-nee kullah, wala takilnee ila nafsee tarfata ‘ayn

### #42 — Words of remembrance for evening

**transliteration** — Arabic is the evening version only; transliteration contained the morning version plus English narration. Kept only the (already present) evening transliteration

- **Before:** Asbahna wa-asbahal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathal-yawm, fat-hahu, wanasrahu, wanoorahu, wabarakatahu, wahudahu, wa-a‘oothu bika min sharri ma feehi, washarri ma ba‘dah.)For the evening, the supplication is read as follows: (Amsayna wa-amsal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathihil-laylah, fat-haha, wanasraha, wanooraha, wabarakataha, wahudaha, wa-a‘oothu bika min sharri ma feeha washarri ma ba‘daha
- **After:** Amsayna wa-amsal-mulku lillahi rabbil-‘alameen, allahumma innee as-aluka khayra hathihil-laylah, fat-haha, wanasraha, wanooraha, wabarakataha, wahudaha, wa-a‘oothu bika min sharri ma feeha washarri ma ba‘daha

**translation** — Arabic and title are the evening version; kept only the evening translation that was already in the text (dropped the morning version and the stray closing parenthesis)

- **Before:** We have reached the morning and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of this day, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of this day and the evil that follows it. For the evening, the supplication is read as follows: We have reached the evening and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of tonight, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of tonight and the evil that follows it.)
- **After:** We have reached the evening and at this very time all sovereignty belongs to Allah, Lord of the worlds. O Allah, I ask You for the good of tonight, its triumphs and its victories, its light and its blessings and its guidance, and I take refuge in You from the evil of tonight and the evil that follows it.

### #43 — Words of remembrance for evening

**transliteration** — Arabic is the evening version (أمسينا) but transliteration said 'Asbahna'

- **Before:** Asbahna ‘ala fitratil-islam, wa‘ala kalimatil-ikhlas, wa‘ala deeni nabiyyina Muhammad wa‘ala millati abeena Ibraheem, haneefan musliman wama kana minal-mushrikeen
- **After:** Amsayna ‘ala fitratil-islam, wa‘ala kalimatil-ikhlas, wa‘ala deeni nabiyyina Muhammad wa‘ala millati abeena Ibraheem, haneefan musliman wama kana minal-mushrikeen

**translation** — Arabic (أمسينا) and title are the evening version but translation said 'We rise upon'; removed stray 'u' glyph and the now-redundant evening note

- **Before:** We rise upon the fitrah of Islam, and the word of pure faith, and upon the religion of our Prophet Muhammad and the religion of our forefather Ibraheem, who was a Muslim and of true faith and was not of those who associate others with Allah. (fitrah: the religion of Islam, the way of Ibraheem u.)(Note: for the evening, one reads amsayna instead of asbahna.)
- **After:** We enter the evening upon the fitrah of Islam, and the word of pure faith, and upon the religion of our Prophet Muhammad and the religion of our forefather Ibraheem, who was a Muslim and of true faith and was not of those who associate others with Allah. (fitrah: the religion of Islam, the way of Ibraheem.)

### #45 — Words of remembrance for evening

**translation** — Removed doubled brackets

- **Before:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. ([ten times or once if lazy])
- **After:** None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise, and He is over all things omnipotent. (ten times, or once if lazy)

### #46 — Words of remembrance for evening

**transliteration** — Capitalised first letter

- **Before:** a‘oothu bikalimatil-lahit-tammati min sharri ma khalaq
- **After:** A‘oothu bikalimatil-lahit-tammati min sharri ma khalaq

### #47 — Words of remembrance for evening

**transliteration** — Normalised to the dataset's romanisation style (was 'Allaahumma salli wa sallim 'alaa Nabiyyinaa Muhammadin' with ' for ʿayn)

- **Before:** Allaahumma salli wa sallim 'alaa Nabiyyinaa Muhammadin
- **After:** Allahumma salli wasallim ‘ala nabiyyina Muhammad

**translation** — Removed wrapping quotes; count in ( ) like other entries

- **Before:** ‘O Allaah, send prayers and peace upon our Prophet Muhammad.’ [ten times]
- **After:** O Allaah, send prayers and peace upon our Prophet Muhammad. (ten times)

### #48 — What to say after completing the prayer

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (stray '(')

- **Before:** Astaghfirul-lah (Allahumma antas-salam waminkas-salam, tabarakta ya thal-jalali wal-ikram
- **After:** Astaghfirul-lah. Allahumma antas-salam waminkas-salam, tabarakta ya thal-jalali wal-ikram

**translation** — Unwrapped the supplication from parentheses (it is part of the dhikr), typo 'AS-Salam' -> 'As-Salam'

- **Before:** I ask Allah for forgiveness. (three times) (O Allah, You are As-Salam and from You is all peace, blessed are You, O Possessor of majesty and honour.) (AS-Salam: The One Who is free from all defects and deficiencies.)
- **After:** I ask Allah for forgiveness. (three times) O Allah, You are As-Salam and from You is all peace, blessed are You, O Possessor of majesty and honour. (As-Salam: The One Who is free from all defects and deficiencies.)

### #50 — What to say after completing the prayer

**transliteration** — Capitalised after full stop; Removed stray space

- **Before:** La ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer. la hawla wala quwwata illa billah, la ilaha illal-lah, wala na‘budu illa iyyah, lahun-ni‘matu walahul-fadl walahuth-thana-ol- hasan, la ilaha illal-lah mukhliseena lahud-deen walaw karihal-kafiroon
- **After:** La ilaha illal-lah, wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer. La hawla wala quwwata illa billah, la ilaha illal-lah, wala na‘budu illa iyyah, lahun-ni‘matu walahul-fadl walahuth-thana-ol-hasan, la ilaha illal-lah mukhliseena lahud-deen walaw karihal-kafiroon

### #51 — What to say after completing the prayer

**transliteration** — Transliteration was truncated ('…wallahu akbar (thirty-'); completed from the Arabic (second part uses the dataset's existing romanisation of the same formula)

- **Before:** Subhanal-lah walhamdu lillah, wallahu akbar (thirty-
- **After:** Subhanal-lah, walhamdu lillah, wallahu akbar. La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shay-in qadeer

**translation** — Unwrapped the closing formula from parentheses (it is part of the dhikr, not a note)

- **Before:** How perfect Allah is, all praise is for Allah, and Allah is the greatest. (thirty-three times) (None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise and He is over all things omnipotent.)
- **After:** How perfect Allah is, all praise is for Allah, and Allah is the greatest. (thirty-three times) None has the right to be worshipped except Allah, alone, without partner, to Him belongs all sovereignty and praise and He is over all things omnipotent.

### #52 — What to say after completing the prayer

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic; dropped trailing 'ba'da kulli salahin', which is not in the Arabic

- **Before:** Bsm Allah alrhmn alrhym qul huwa alllahu ahadun alllahu alssamadu lam yalid walam yuwlad walam yakun llahu kufuwaan ahadun, bsm Allah alrhmn alrhym qul a'uwdhu birabbi alfalaqi min sharri maa khalaqa wamin sharri ghaasiqin iidhaa waqaba wamin sharri alnnaffaathaati fi al'uqadi wamin sharri haasidin iidhaa hasada, bsm Allah alrhmn alrhym qul a'uwdhu birabbi alnnaasi maliki alnnaasi iilahi alnnaasi min sharri alwaswaasi alkhannaasi alladhiy yuwaswisu fi suduwri alnnaasi mina aljinnahi wa alnnaasi ba'da kulli salahin
- **After:** Bismil-lahir-rahmanir-raheem. Qul huwal-lahu ahad. Allahus-samad. Lam yalid walam yoolad. Walam yakun lahu kufuwan ahad. Bismil-lahir-rahmanir-raheem. Qul a‘oothu birabbil-falaq. Min sharri ma khalaq. Wamin sharri ghasiqin itha waqab. Wamin sharrin-naffathati fil-‘uqad. Wamin sharri hasidin itha hasad. Bismil-lahir-rahmanir-raheem. Qul a‘oothu birabbin-nas. Malikin-nas. Ilahin-nas. Min sharril-waswasil-khannas. Allathee yuwaswisu fee sudoorin-nas. Minal-jinnati wannas

**translation** — ' -> ‘ for ʿayn in ‘Asr/‘Ishaa; punctuated the list of soorahs

- **Before:** The following three Soorahs should be recited once after Zuhr, 'Asr and 'Ishaa prayers and thrice after the Fajr and Maghrib prayers. Soorah al-Ikhlaas Soorah al-Falaq Soorah an-Naas
- **After:** The following three Soorahs should be recited once after Zuhr, ‘Asr and ‘Ishaa prayers and thrice after the Fajr and Maghrib prayers: Soorah al-Ikhlaas, Soorah al-Falaq and Soorah an-Naas.

### #53 — What to say after completing the prayer

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic; also dropped the trailing 'aqiba klli salahin, which is not in the Arabic

- **Before:** Alllahu la iilaha iila huwa alhayyu alqayyuwmu la taakhudhuhu sinahun wala nawmun llahu maa fi alssamawaati wamaa fi alardi man dhaa alladhiy yashfa'u 'indahu iila biiidhnihi ya'lamu maa bayna aydiyhim wamaa khalfahum wala yuhiytuwna bishay'in mmin 'ilmihi iila bimaa shaa'a wasi'a kursiyyuhu alssamawaati waalarda wala yauuwduhu hifzuhumaa wahuwa al'aliyyu al'aziymu 'aqiba klli salahin
- **After:** A‘oothu billahi minash-shaytanir-rajeem. Allahu la ilaha illa huwal-hayyul-qayyoom, la ta-khuthuhu sinatun wala nawm, lahu ma fis-samawati wama fil-ard, man thal-lathee yashfa‘u ‘indahu illa bi-ithnih, ya‘lamu ma bayna aydeehim wama khalfahum, wala yuheetoona bishay-in min ‘ilmihi illa bima sha-a, wasi‘a kursiyyuhus-samawati wal-ard, wala ya-ooduhu hifthuhuma, wahuwal-‘aliyyul-‘atheem

**translation** — Added closing full stop

- **Before:** It is also from the Sunnah to recite Aayat ul-Kursee after each prayer: Soorah al-Baqarah, Aayah 255
- **After:** It is also from the Sunnah to recite Aayat ul-Kursee after each prayer: Soorah al-Baqarah, Aayah 255.

### #55 — What to say after completing the prayer

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('(after salam from fajr prayer'; the rubric is kept in the translation)

- **Before:** Allahumma innee as-aluka ‘ilman nafi‘an, warizqan tayyiban, wa‘amalan mutaqabbalan. (after salam from fajr prayer
- **After:** Allahumma innee as-aluka ‘ilman nafi‘an, warizqan tayyiban, wa‘amalan mutaqabbalan

### #56 — What to say before sleeping

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic; the Arabic narration around the soorahs is transliterated as written; dropped the trailing '(yf'lu dhlk thlatha mrraatin', which is not in the Arabic

- **Before:** yajma'u kaffayhi thumma yanfuthu fiyhimaa fayaqraau fiyhimaa:bsm Allah alrhmn alrhym qul huwa alllahu ahadun alllahu alssamadu lam yalid walam yuwlad walam yakun llahu kufuwaan ahadun. bsm Allah alrhmn alrhym qul a'uwdhu birabbi alfalaqi min sharri maa khalaqa wamin sharri ghaasiqin iidhaa waqaba wamin sharri alnnaffaathaati fi al'uqadi wamin sharri haasidin iidhaa hasada. bsm Allah alrhmn alrhym qul a'uwdhu birabbi alnnaasi maliki alnnaasi iilahi alnnaasi min sharri alwaswaasi alkhannaasi alladhiy yuwaswisu fi suduwri alnnaasi mina aljinnahi wa alnnaasi thumma yamsahu bihimaa maa astataa'a min jasadihi yabdaau bihimaa 'alaa raasihi wawajhihi wamaa aqbala min jasadihi)) (yf'lu dhlk thlatha mrraatin
- **After:** Yajma‘u kaffayhi thumma yanfuthu feehima fayaqra-u feehima: Bismil-lahir-rahmanir-raheem. Qul huwal-lahu ahad. Allahus-samad. Lam yalid walam yoolad. Walam yakun lahu kufuwan ahad. Bismil-lahir-rahmanir-raheem. Qul a‘oothu birabbil-falaq. Min sharri ma khalaq. Wamin sharri ghasiqin itha waqab. Wamin sharrin-naffathati fil-‘uqad. Wamin sharri hasidin itha hasad. Bismil-lahir-rahmanir-raheem. Qul a‘oothu birabbin-nas. Malikin-nas. Ilahin-nas. Min sharril-waswasil-khannas. Allathee yuwaswisu fee sudoorin-nas. Minal-jinnati wannas. Thumma yamsahu bihima mas-tata‘a min jasadih, yabda-u bihima ‘ala ra-sihi wawajhihi wama aqbala min jasadih

**translation** — '.' used where ')' was meant (twice) - parentheses were unbalanced

- **Before:** When retiring to his bed every night, the Prophet would hold his palms together, spit (A form of spitting comprising mainly of air with little spittle. in them, recite the last three chapters (Al-Ikhlas, Al-Falaq, An-Nas. of the Quran and then wipe over his entire body as much as possible with his hands, beginning with his head and face and then all parts of the body, he would do this three times.
- **After:** When retiring to his bed every night, the Prophet would hold his palms together, spit (a form of spitting comprising mainly of air with little spittle) in them, recite the last three chapters (Al-Ikhlas, Al-Falaq, An-Nas) of the Quran and then wipe over his entire body as much as possible with his hands, beginning with his head and face and then all parts of the body, he would do this three times.

### #57 — What to say before sleeping

**title** — Stray space before colon

- **Before:** Recite Ayat-Al-Kursiy (Al-Baqarah :255)
- **After:** Recite Ayat-Al-Kursiy (Al-Baqarah: 255)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (includes the isti‘athah that opens the Arabic)

- **Before:** Alllahu la iilaha iila huwa alhayyu alqayyuwmu la taakhudhuhu sinahun wala nawmun llahu maa fi alssamawaati wamaa fi alardi man dhaa alladhiy yashfa'u 'inـــــــــــdahu iila biiidhnihi ya'lamu maa bayna aydiyhim wamaa khalfahum wala yuhiytuwna bishay'in mmin 'ilmihi iila bimaa shaa' wasi'a kursiyyuhu alssamawaati waalarda wala yauuwduhu hifzuhumaa wahuwa al'aliyyu al'aziymu
- **After:** A‘oothu billahi minash-shaytanir-rajeem. Allahu la ilaha illa huwal-hayyul-qayyoom, la ta-khuthuhu sinatun wala nawm, lahu ma fis-samawati wama fil-ard, man thal-lathee yashfa‘u ‘indahu illa bi-ithnih, ya‘lamu ma bayna aydeehim wama khalfahum, wala yuheetoona bishay-in min ‘ilmihi illa bima sha-a, wasi‘a kursiyyuhus-samawati wal-ard, wala ya-ooduhu hifthuhuma, wahuwal-‘aliyyul-‘atheem

### #58 — What to say before sleeping

**title** — Soorah name was inside the parentheses with a stray space before the colon

- **Before:** Recite last two verses of Soorah (Al-Baqarah :285-286)
- **After:** Recite the last two verses of Soorah Al-Baqarah (285-286)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Amana alrrasuwlu bimaa aunzila iilayhi min rrabbihi waalmuuminuwna kullun amana bialllahi wamalaiikatihi wakutubihi warusulihi la nufarriqu bayna ahadin mmin rrusulihi waqaaluwa sami'naa waata'naa ghufraanaka rabbanaa waiilayka almasiyru la yukallifu alllahu nafsaan iila wus'ahaa lahaa maa kasabat wa'alayhaa maa aktasabat rabbanaa la tuuaakhidhnaa iin nnasiynaa aw akhtaanaa rabbanaa wala tahmil 'alaynaa iisraan kamaa hamaltahu 'alaa alladhiyna min qablinaa rabbanaa wala tuhammilnaa maa la taaqaha lanaa bihi waa'fu 'annaa waaghfir lanaa waarhamnaa anta mawlanaa faansurnaa 'alaa alqawmi alkaafiriyna
- **After:** Amanar-rasoolu bima onzila ilayhi min rabbihi wal-mu-minoon, kullun amana billahi wamala-ikatihi wakutubihi warusulih, la nufarriqu bayna ahadin min rusulih, waqaloo sami‘na wa-ata‘na ghufranaka rabbana wa-ilaykal-maseer. La yukalliful-lahu nafsan illa wus‘aha, laha ma kasabat wa‘alayha mak-tasabat, rabbana la tu-akhithna in naseena aw akhta-na, rabbana wala tahmil ‘alayna isran kama hamaltahu ‘alal-latheena min qablina, rabbana wala tuhammilna ma la taqata lana bih, wa‘fu ‘anna, waghfir lana, warhamna, anta mawlana fansurna ‘alal-qawmil-kafireen

### #60 — What to say before sleeping

**translation** — 'it’s' -> 'its' (x3)

- **Before:** O Allah, verily You have created my soul and You shall take it’s life, to You belongs it’s life and death. If You should keep my soul alive then protect it, and if You should take it’s life then forgive it. O Allah, I ask You to grant me good health.
- **After:** O Allah, verily You have created my soul and You shall take its life, to You belongs its life and death. If You should keep my soul alive then protect it, and if You should take its life then forgive it. O Allah, I ask You to grant me good health.

### #62 — What to say before sleeping

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Bismikal-lahumma amootu wa-ahya.
- **After:** In Your name O Allah, I live and die

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Biasmika Allahumma amwtu waahyaa'); the title already held the proper form

- **Before:** Biasmika Allahumma amwtu waahyaa
- **After:** Bismikal-lahumma amootu wa-ahya

### #63 — What to say before sleeping

**title** — Lowercase 'perfect' to match other titles; ellipsis since it is an excerpt

- **Before:** How Perfect Allah is
- **After:** How perfect Allah is...

**transliteration** — Transliteration was truncated ('Subhanal-lah. (thirty-'); completed from the Arabic (counts are in the translation)

- **Before:** Subhanal-lah. (thirty-
- **After:** Subhanal-lah, walhamdu lillah, wallahu akbar

**translation** — '.' used where ')' was meant (twice) - parentheses unbalanced; lowercased 'Perfect' to match the other entries

- **Before:** How Perfect Allah is. (thirty-three times. All praise is for Allah. (thirty-three times. Allah is the greatest. (thirty-four times)
- **After:** How perfect Allah is. (thirty-three times) All praise is for Allah. (thirty-three times) Allah is the greatest. (thirty-four times)

### #64 — What to say before sleeping

**transliteration** — 'shay/' hamza markers -> 'shay-in/shay-un'; added missing 'warabbal-ard' (Arabic: وربَّ الأرضِ); 'munazzil' -> 'munzil' to match the Arabic (ومُنزِلَ)

- **Before:** Allahumma rabbas-samawatis-sab‘, warabbal-‘arshil-‘atheem, rabbana warabba kulli shay/, faliqal-habbi wannawa, wamunazzilat-tawra, wal-injeel, walfurqan, a‘oothu bika min sharri kulli shayin anta akhithun binasiyatih. Allahumma antal-awwal, falaysa qablaka shay/, wa-antal-akhir, falaysa ba‘daka shay/, wa-antath-thahir falaysa fawqaka shay/, waantal-batin, falaysa doonaka shay/, iqdi ‘annad-dayna wa-aghnina minal-faqr
- **After:** Allahumma rabbas-samawatis-sab‘, warabbal-ard, warabbal-‘arshil-‘atheem, rabbana warabba kulli shay-in, faliqal-habbi wannawa, wamunzilat-tawrati wal-injeeli walfurqan, a‘oothu bika min sharri kulli shay-in anta akhithun binasiyatih. Allahumma antal-awwal, falaysa qablaka shay-un, wa-antal-akhir, falaysa ba‘daka shay-un, wa-antath-thahir falaysa fawqaka shay-un, wa-antal-batin, falaysa doonaka shay-un, iqdi ‘annad-dayna wa-aghnina minal-faqr

**translation** — Added the omitted 'and Lord of the earth' (Arabic: وربَّ الأرضِ); removed stray 'u' honorific glyphs; spaces between notes

- **Before:** O Allah, Lord of the seven heavens and the exalted throne, our Lord and Lord of all things, Splitter of the seed and the date stone, Revealer of the Tawrah, the Injeel and the Furqan, I take refuge in You from the evil of all things You shall seize by the forelock (i.e. You have total mastery over). O Allah, You are The First so there is nothing before You and You are The Last so there is nothing after You. You are Aththahir so there is nothing above You and You are Al-Batin so there is nothing closer than You. Settle our debt for us and spare us from poverty. (Tawrah: The book revealed to Moosa u.)(Injeel: The book revealed to Easa u.)(Furqan: One of the many names of the Quran, means: The Criterion which distinguishes between truth and falsehood.)(Aththahir: Indicates the greatness of His attributes and the insignificance of every single creation in respect to His greatness and Highness, for He is above all of His creation as regards His essence and attributes.)(Al-Batin: Indicates His awareness and knowledge of all secrets, of that which is in the hearts and the most intimate of things just as it indicates His closeness and nearness to all in a manner which befits His majesty.)
- **After:** O Allah, Lord of the seven heavens and Lord of the earth and the exalted throne, our Lord and Lord of all things, Splitter of the seed and the date stone, Revealer of the Tawrah, the Injeel and the Furqan, I take refuge in You from the evil of all things You shall seize by the forelock (i.e. You have total mastery over). O Allah, You are The First so there is nothing before You and You are The Last so there is nothing after You. You are Aththahir so there is nothing above You and You are Al-Batin so there is nothing closer than You. Settle our debt for us and spare us from poverty. (Tawrah: The book revealed to Moosa.) (Injeel: The book revealed to Easa.) (Furqan: One of the many names of the Quran, means: The Criterion which distinguishes between truth and falsehood.) (Aththahir: Indicates the greatness of His attributes and the insignificance of every single creation in respect to His greatness and Highness, for He is above all of His creation as regards His essence and attributes.) (Al-Batin: Indicates His awareness and knowledge of all secrets, of that which is in the hearts and the most intimate of things just as it indicates His closeness and nearness to all in a manner which befits His majesty.)

### #65 — What to say before sleeping

**transliteration** — ' hamza marker -> hyphen (avoids confusion with ‘ for ʿayn)

- **Before:** Alhamdu lillahil-lathee at‘amana wasaqana, wakafana, wa-awana, fakam mimman la kafiya lahu wala mu'wee
- **After:** Alhamdu lillahil-lathee at‘amana wasaqana, wakafana, wa-awana, fakam mimman la kafiya lahu wala mu-wee

### #67 — What to say before sleeping

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** yaqraau alm tanziyla alssajdah ِ, watabaaraka alladhy biyadihi almulku
- **After:** Yaqra-u Alif-Lam-Meem tanzeelas-sajdah, watabarakal-lathee biyadihil-mulk

### #68 — What to say before sleeping

**transliteration** — '/' hamza marker -> hyphen; Hamza marked with hyphen

- **Before:** Allahumma aslamtu nafsee ilayk, wafawwadtu amree ilayk, wawajjahtu wajhee ilayk, wa-alja/tu thahree ilayk, raghbatan warahbatan ilayk, la maljaa wala manja minka illa ilayk, amantu bikitabikal-lathee anzalt, wabinabiyyikal-lathee arsalt
- **After:** Allahumma aslamtu nafsee ilayk, wafawwadtu amree ilayk, wawajjahtu wajhee ilayk, wa-alja-tu thahree ilayk, raghbatan warahbatan ilayk, la malja-a wala manja minka illa ilayk, amantu bikitabikal-lathee anzalt, wabinabiyyikal-lathee arsalt

**translation** — Removed stray 'u' glyph, added space between notes

- **Before:** O Allah, I submit my soul unto You, and I entrust my affair unto You, and I turn my face towards You, and I totally rely on You, in hope and fear of You. Verily there is no refuge nor safe haven from You except with You. I believe in Your Book which You have revealed and in Your Prophet whom You have sent. (If you then die, you will die upon the fitrah.)(fitrah: the religion of Islam, the way of Ibraheem u.)
- **After:** O Allah, I submit my soul unto You, and I entrust my affair unto You, and I turn my face towards You, and I totally rely on You, in hope and fear of You. Verily there is no refuge nor safe haven from You except with You. I believe in Your Book which You have revealed and in Your Prophet whom You have sent. (If you then die, you will die upon the fitrah.) (fitrah: the religion of Islam, the way of Ibraheem.)

### #70 — Supplications for when you wake up

**transliteration** — Hyphen convention

- **Before:** La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shay-in qadeer, subhanal-lah, walhamdu lillah, wala ilaha illal-lah wallahu akbar, wala hawla wala quwwata illa billahil-‘aliyyil ‘atheem. Rabbigh-fir lee
- **After:** La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shay-in qadeer, subhanal-lah, walhamdu lillah, wala ilaha illal-lah wallahu akbar, wala hawla wala quwwata illa billahil-‘aliyyil-‘atheem. Rabbigh-fir lee

**translation** — Added missing comma/full stop

- **Before:** None has the right to be worshipped except Allah, alone without associate, to Him belongs sovereignty and praise and He is over all things wholly capable. How perfect Allah is, and all praise is for Allah, and none has the right to be worshipped except Allah, Allah is the greatest and there is no power nor might except with Allah, The Most High, The Supreme. O my Lord forgive me
- **After:** None has the right to be worshipped except Allah, alone without associate, to Him belongs sovereignty and praise and He is over all things wholly capable. How perfect Allah is, and all praise is for Allah, and none has the right to be worshipped except Allah, Allah is the greatest and there is no power nor might except with Allah, The Most High, The Supreme. O my Lord, forgive me.

### #72 — Supplications for when you wake up

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old text also ran 'alhisaabi' into 'yaa ayyuhaa', losing the start of the last verse)

- **Before:** Iinna fi khalqi alssamawaati waalardi waakhtilafi alllayli waalnnahaari laayaatin lauwliy alalbaabi alladhiyna yadhkuruwna alllaha qiyaamaan waqu'uwdaan wa'alaaa junuwbihim wayatafakkaruwna fi khalqi alssamawaati waalardi rabbanaa maa khalaqta hadha baatilaan subhaanaka faqinaa 'adhaaba alnnaari rabbanaa iinnaka man tudkhili alnnaara faqad akhzaytahu wamaa lilzzaalimiyna min ansaarin rrabbanaa iinnanaa sami'naa munaadiyaan yunaadiy liliiymaani an aminuwa birabbikum faamannaa rabbanaa faaghfir lanaa dhunuwbanaa wakaffir 'annaa sayyiiaatinaa watawaffanaa ma'a alabraari rabbanaa waatinaa maa wa'adttanaa 'alaa rusulika wala tukhzinaa yawma alqiyaamahi iinnaka la tukhlifu almiy'aada faastajaaba lahum rabbuhum anniy la audiy'u 'amala 'aamilin mminkum mmin dhakarin aw aunthaa ba'dukum mmin ba'din faalladhiyna haajaruwa waaukhrijuwa min diyaarihim waauwdhuwa fi sabiyliy waqaataluwa waqutiluwa laukaffiranna 'anhum sayyiiaatihim walaudkhilannahum jannaatin tajriy min tahtihaa alanhaaru thawaabaan mmin 'indi alllahi waalllahu 'indahu husnu althhawaabi la yaghurrannaka taqallubu alladhiyna kafaruwa fi albiladi mataa'un qaliylun thumma maawaahum jahannamu wabiisa almihaadu lakini alladhiyna attaqawa rabbahum lahum jannaatun tajriy min tahtihaa alanhaaru khaalidiyna fiyhaa nuzulaan mmin 'indi alllahi wamaa 'inda alllahi khayrun llilabraari waiinna min ahli alkitaabi laman yuuminu bialllahi wamaa aunzila iilaykum wamaa aunzila iilayhim khaashi'iyna lillahi la yashtaruwna biayaati alllahi thamanaan qaliylaan auwlaiika lahum ajruhum 'inda rabbihim iinna alllaha sariy'u alhisaabiyaa ayyuhaa alladhiyna amanuwa asbiruwa wasaabiruwa waraabituwa waattaquwa alllaha la'allakum tuflihuwna
- **After:** Inna fee khalqis-samawati wal-ardi wakhtilafil-layli wannahari la-ayatin li-olil-albab. Allatheena yathkuroonal-laha qiyaman waqu‘oodan wa‘ala junoobihim wayatafakkaroona fee khalqis-samawati wal-ard, rabbana ma khalaqta hatha batilan subhanaka faqina ‘athaban-nar. Rabbana innaka man tudkhilin-nara faqad akhzaytah, wama lith-thalimeena min ansar. Rabbana innana sami‘na munadiyan yunadee lil-eemani an aminoo birabbikum fa-amanna, rabbana faghfir lana thunoobana wakaffir ‘anna sayyi-atina watawaffana ma‘al-abrar. Rabbana wa-atina ma wa‘adtana ‘ala rusulika wala tukhzina yawmal-qiyamah, innaka la tukhliful-mee‘ad. Fastajaba lahum rabbuhum annee la odee‘u ‘amala ‘amilin minkum min thakarin aw untha, ba‘dukum min ba‘d, fallatheena hajaroo wa-okhrijoo min diyarihim wa-oothoo fee sabeelee waqataloo waqutiloo la-okaffiranna ‘anhum sayyi-atihim wala-odkhilannahum jannatin tajree min tahtihal-anhar, thawaban min ‘indil-lah, wallahu ‘indahu husnuth-thawab. La yaghurrannaka taqallubul-latheena kafaroo fil-bilad. Mata‘un qaleelun thumma ma-wahum jahannam, wabi-sal-mihad. Lakinil-latheenat-taqaw rabbahum lahum jannatun tajree min tahtihal-anharu khalideena feeha nuzulan min ‘indil-lah, wama ‘indal-lahi khayrun lil-abrar. Wa-inna min ahlil-kitabi laman yu-minu billahi wama onzila ilaykum wama onzila ilayhim khashi‘eena lillahi la yashtaroona bi-ayatil-lahi thamanan qaleela, ola-ika lahum ajruhum ‘inda rabbihim, innal-laha saree‘ul-hisab. Ya ayyuhal-latheena amanus-biroo wasabiroo warabitoo wattaqul-laha la‘allakum tuflihoon

### #75 — Invocations for someone who has put on new clothes

**title** — Title contained the Arabic word 'تعالى'; matched to fixed translation

- **Before:** May you wear it out and Allah تعالى...
- **After:** May you wear it out and Allah (the Exalted)...

**translation** — Arabic word 'تعالى' left inside the English replaced with '(the Exalted)'; removed stray closing quote

- **Before:** May you wear it out and Allah تعالى replace it (with another).’ The intended meaning: A supplication for long life.
- **After:** May you wear it out and Allah (the Exalted) replace it (with another). The intended meaning: A supplication for long life.

### #77 — What to say when undressing

**title** — Title held the transliteration ('Bismil-lah.'); replaced with the translation like other entries

- **Before:** Bismil-lah.
- **After:** In the name of Allah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Bismi allhi')

- **Before:** Bismi allhi
- **After:** Bismil-lah

### #78 — Invocation for entering the restroom

**transliteration** — Removed stray ')'

- **Before:** Bismil-lah) allahumma innee a‘oothu bika minal-khubthi wal-khaba-ith
- **After:** Bismil-lah, allahumma innee a‘oothu bika minal-khubthi wal-khaba-ith

**translation** — Capitalised 'You' (refers to Allah)

- **Before:** In the name of Allah. O Allah, I take refuge with you from all evil and evil-doers.
- **After:** In the name of Allah. O Allah, I take refuge with You from all evil and evil-doers.

### #79 — Invocation for leaving the restroom

**title** — Title held the transliteration ('Ghufranak.'); replaced with the translation like other entries

- **Before:** Ghufranak.
- **After:** I ask You (Allah) for forgiveness

**transliteration** — Style: long vowel 'aa' and final -a dropped as in the rest of the dataset (was 'Ghufraanaka'); matches the old title

- **Before:** Ghufraanaka
- **After:** Ghufranak

### #80 — What to say before performing ablution

**title** — Title held the transliteration ('Bismil-lah.'); replaced with the translation like other entries

- **Before:** Bismil-lah.
- **After:** In the name of Allah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Bismi allhi')

- **Before:** Bismi allhi
- **After:** Bismil-lah

### #86 — What to say when entering the home

**transliteration** — Added the missing word 'Allah' (Arabic: وعلى اللهِ ربِّنا توكَّلنا)

- **Before:** Bismil-lahi walajna, wabismil-lahi kharajna, wa‘ala rabbina tawakkalna
- **After:** Bismil-lahi walajna, wabismil-lahi kharajna, wa‘alal-lahi rabbina tawakkalna

**translation** — Added the omitted 'Allah' (Arabic: وعلى اللهِ ربِّنا)

- **Before:** In the name of Allah we enter and in the name of Allah we leave, and upon our Lord we place our trust.
- **After:** In the name of Allah we enter and in the name of Allah we leave, and upon Allah, our Lord, we place our trust.

### #87 — Invocation for going to the mosque

**transliteration** — Normalised to the dataset style (was using ' for both ʿayn and hamza); fixed typo 'a'tineje' -> 'a‘tinee'; second 'a'dhim' corrected to 'aththim' (Arabic has أَعظِم then عَظِّم)

- **Before:** Allaahummaj 'al fee qalbee nooran, wa fee lisaanee nooran, wa fee sam'ee nooran, wa fee basaree nooran, wa min fawqee nooran, wa min tahtee nooran, wa 'an yameenee nooran, wa 'an shimaalee nooran, wa min 'amaamee nooran, wa min khalfee nooran. Wa j'al fee nafsee nooran, wa 'a'dhim lee nooran, wa 'a'dhim lee nooran. Waj'al lee nooran, waj'alnee nooran. Allaahumma a'tineje nooran, waj'al fee 'asabee nooran, wa fee lahmee nooran, wa fee damee nooran, wa fee sha'ree nooran, wa fee basharee nooran. Allaahummaj'al lee nooran fee qabree, wa nooran fee 'idhaamee. Wa zidnee nooran, wa zidnee nooran, wa zidnee nooran. Wa hab lee nooran 'alaa noor
- **After:** Allahummaj-‘al fee qalbee nooran, wafee lisanee nooran, wafee sam‘ee nooran, wafee basaree nooran, wamin fawqee nooran, wamin tahtee nooran, wa‘an yameenee nooran, wa‘an shimalee nooran, wamin amamee nooran, wamin khalfee nooran, waj‘al fee nafsee nooran, wa-a‘thim lee nooran, wa‘aththim lee nooran, waj‘al lee nooran, waj‘alnee nooran, allahumma a‘tinee nooran, waj‘al fee ‘asabee nooran, wafee lahmee nooran, wafee damee nooran, wafee sha‘ree nooran, wafee basharee nooran. Allahummaj-‘al lee nooran fee qabree, wanooran fee ‘ithamee. Wazidnee nooran, wazidnee nooran, wazidnee nooran. Wahab lee nooran ‘ala noor

**translation** — Removed unbalanced ‘…’ quotes (one opening, two closing); 'and in light in my hair' -> 'and light in my hair'

- **Before:** ‘O Allaah, place within my heart light; and upon my tongue light; and within my ears light; and within my eyes light; and place above me light; and beneath me light; and on my right light; and on my left light; and in front of me light; and behind me light; and place light within my soul; and augment light for me; and greaten light for me; and grant me light and make me light. O Allaah, bestow upon me light; and place light in my tendons; and light in my flesh; and light in my blood; and in light in my hair and light in my skin.’ O Allaah, place light for me in my grave and light in my bones. And increase me with light and increase me with light and increase me with light. And grant me light upon light.’
- **After:** O Allaah, place within my heart light; and upon my tongue light; and within my ears light; and within my eyes light; and place above me light; and beneath me light; and on my right light; and on my left light; and in front of me light; and behind me light; and place light within my soul; and augment light for me; and greaten light for me; and grant me light and make me light. O Allaah, bestow upon me light; and place light in my tendons; and light in my flesh; and light in my blood; and light in my hair and light in my skin. O Allaah, place light for me in my grave and light in my bones. And increase me with light and increase me with light and increase me with light. And grant me light upon light.

### #88 — Invocation for entering the mosque

**transliteration** — Capitalised first letter; removed space before comma; 'allahumma iftah' -> 'allahummaf-tah' (elision, as in 'allahummagh-fir')

- **Before:** a‘oothu billahil-‘atheem wabiwajhihil-kareem wasultanihil-qadeem minash-shaytanir-rajeem, bismil-lah, wassalatu wassalamu ‘ala rasoolil-lah , allahumma iftah lee abwaba rahmatik
- **After:** A‘oothu billahil-‘atheem wabiwajhihil-kareem wasultanihil-qadeem minash-shaytanir-rajeem, bismil-lah, wassalatu wassalamu ‘ala rasoolil-lah, allahummaf-tah lee abwaba rahmatik

### #90 — What to say upon hearing the Athan (call to prayer)

**title** — Title cut off inside an open parenthesis

- **Before:** One repeats just as the mu-aththin (one who...
- **After:** One repeats just as the mu-aththin (one who calls to prayer) says...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the Arabic here is itself the instruction, so it is transliterated as written)

- **Before:** Yaquwlu mithla maa yaquwlu almuuadhhinu iila fi ((hayya 'alaa alssalaahi wahayya 'alaa alfalaahi)) fayquwlu: ((la hawla wala quwwaha iila bialllahi
- **After:** Yaqoolu mithla ma yaqoolul-mu-aththinu illa fee (hayya ‘alas-salah wahayya ‘alal-falah) fayaqool: (la hawla wala quwwata illa billah)

**translation** — '.' used where ')' was meant (twice) - parentheses unbalanced; removed stray opening quote; tidied the quoted glosses

- **Before:** ‘One repeats just as the mu-aththin (one who calls to prayer. says, except when he says: Hayya ‘alas-salah (or. hayya ‘alal-falah ‘come to prayer, come to success’ instead, one should say: La hawla wala quwwata illa billah. ‘There is no might nor power except with Allah.’
- **After:** One repeats just as the mu-aththin (one who calls to prayer) says, except when he says: Hayya ‘alas-salah or hayya ‘alal-falah (‘come to prayer, come to success’). Instead, one should say: La hawla wala quwwata illa billah (‘There is no might nor power except with Allah’).

### #91 — What to say upon hearing the Athan (call to prayer)

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('Immediately following the declaration of faith called by the mu-aththin, one says:')

- **Before:** Immediately following the declaration of faith called by the mu-aththin, one says: Wa-ana ashhadu an la ilaha illal-lahu wahdahu la shareeka lah, wa-anna Muhammadan ‘abduhu warasooluh, radeetu billahi rabban wabimuhammadin rasoolan wabil-islami deena
- **After:** Wa-ana ashhadu an la ilaha illal-lahu wahdahu la shareeka lah, wa-anna Muhammadan ‘abduhu warasooluh, radeetu billahi rabban wabiMuhammadin rasoolan wabil-islami deena

**translation** — Typo 'salve' -> 'slave'

- **Before:** Immediately following the declaration of faith called by the mu-aththin, one says: ‘And I too bear witness that none has the right to be worshipped except Allah, alone, without partner, and that Muhammad is His salve and Messenger. I am pleased with Allah as a Lord, and Muhammad as a Messenger and Islam as a religion.’
- **After:** Immediately following the declaration of faith called by the mu-aththin, one says: ‘And I too bear witness that none has the right to be worshipped except Allah, alone, without partner, and that Muhammad is His slave and Messenger. I am pleased with Allah as a Lord, and Muhammad as a Messenger and Islam as a religion.’

### #92 — What to say upon hearing the Athan (call to prayer)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Yusalliy 'alaa alnnabiy sla Allah 'lyh wslm…')

- **Before:** Yusalliy 'alaa alnnabiy sla Allah 'lyh wslm ba'da faraaghihi min iijaabahi almuuadhhini
- **After:** Yusallee ‘alan-nabiyyi sallal-lahu ‘alayhi wasallam ba‘da faraghihi min ijabatil-mu-aththin

**translation** — '.' used where ')' was meant; ' -> ‘ for ʿayn; 'mu.adhdhin' -> 'mu-aththin' (spelling used in the neighbouring entries); removed stray quotes

- **Before:** ‘One should then send prayers on the Prophet (sal-Allaahu 'alayhe wa sallam. after answering the call of the mu.adhdhin’.
- **After:** One should then send prayers on the Prophet (sal-Allaahu ‘alayhe wa sallam) after answering the call of the mu-aththin.

### #93 — What to say upon hearing the Athan (call to prayer)

**transliteration** — Added missing comma between phrases

- **Before:** Allahumma rabba hathihid-da‘watit-tammah, wassalatil-qa-imah ati Muhammadan alwaseelata wal-fadeelah, wab‘ath-hu maqaman mahmoodan allathee wa‘adtah, innaka la tukhliful-mee‘ad
- **After:** Allahumma rabba hathihid-da‘watit-tammah, wassalatil-qa-imah, ati Muhammadan alwaseelata wal-fadeelah, wab‘ath-hu maqaman mahmoodan allathee wa‘adtah, innaka la tukhliful-mee‘ad

**translation** — Glossary notes were run together without spaces ('promise.’al-waseelah… paradise.al-fadeelah…'); put each in ( ) like other entries and removed wrapping quotes

- **Before:** ‘O Allah, Owner of this perfect call and Owner of this prayer to be performed, bestow upon Muhammad al-waseelah and al-fadeelah and send him upon a praised platform which You have promised him. Verily, You never fail in Your promise.’al-waseelah: A station in paradise.al-fadeelah: A rank above the rest of creation.praised platform: One in which all of creation will praise him on, in order to bring about the account quickly and be relieved from the lengthy standing or the role of intercession.
- **After:** O Allah, Owner of this perfect call and Owner of this prayer to be performed, bestow upon Muhammad al-waseelah and al-fadeelah and send him upon a praised platform which You have promised him. Verily, You never fail in Your promise. (al-waseelah: A station in paradise.) (al-fadeelah: A rank above the rest of creation.) (praised platform: One in which all of creation will praise him on, in order to bring about the account quickly and be relieved from the lengthy standing or the role of intercession.)

### #94 — What to say upon hearing the Athan (call to prayer)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** yad'uw linafsihi bayna aladhaani waaliiqaamahi faiinna alddu'aa'a hiynaiidhin la yuraddu
- **After:** Yad‘oo linafsihi baynal-athani wal-iqamah, fa-innad-du‘a-a heena-ithin la yuradd

### #95 — Invocations for the beginning of the prayer

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Allahumma ba‘id baynee wabayna khatayaya kama ba‘adta baynal-mashriqi walmaghrib, allahumma naqqinee min khatayaya kama yunaqqath-thawbul-abyadu minad-danas, allahummagh-silnee min khatayaya biththalji walma/i walbarad
- **After:** Allahumma ba‘id baynee wabayna khatayaya kama ba‘adta baynal-mashriqi walmaghrib, allahumma naqqinee min khatayaya kama yunaqqath-thawbul-abyadu minad-danas, allahummagh-silnee min khatayaya biththalji walma-i walbarad

### #97 — Invocations for the beginning of the prayer

**transliteration** — Missing spaces after punctuation ('ant.wahdinee', 'wasa‘dayk,walkhayru') and capitalisation

- **Before:** Wajjahtu wajhiya lillathee fataras-samawati wal-arda haneefan wama ana minal-mushrikeen, inna salatee wanusukee wamahyaya wamamatee lillahi rabbil-‘alameen, la shareeka lahu wabithalika omirtu wa-ana minal-muslimeen. Allahumma antal-maliku la ilaha illa ant. anta rabbee wa-ana ‘abduk, thalamtu nafsee wa‘taraftu bithanbee faghfir lee thunoobee jamee‘an innahu la yaghfiruth-thunooba illa ant.wahdinee li-ahsanil-akhlaqi la yahdee li-ahsaniha illa ant, wasrif ‘annee sayyi-aha la yasrifu ‘annee sayyi-aha illa ant, labbayka wasa‘dayk,walkhayru kulluhu biyadayk, washsharru laysa ilayk, ana bika wa-ilayk, tabarakta wata‘alayt, astaghfiruka wa-atoobu ilayk
- **After:** Wajjahtu wajhiya lillathee fataras-samawati wal-arda haneefan wama ana minal-mushrikeen, inna salatee wanusukee wamahyaya wamamatee lillahi rabbil-‘alameen, la shareeka lahu wabithalika omirtu wa-ana minal-muslimeen. Allahumma antal-maliku la ilaha illa ant, anta rabbee wa-ana ‘abduk, thalamtu nafsee wa‘taraftu bithanbee faghfir lee thunoobee jamee‘an innahu la yaghfiruth-thunooba illa ant. Wahdinee li-ahsanil-akhlaqi la yahdee li-ahsaniha illa ant, wasrif ‘annee sayyi-aha la yasrifu ‘annee sayyi-aha illa ant, labbayka wasa‘dayk, walkhayru kulluhu biyadayk, washsharru laysa ilayk, ana bika wa-ilayk, tabarakta wata‘alayt, astaghfiruka wa-atoobu ilayk

**translation** — Capitalised 'You/Your' (refers to Allah); Typo

- **Before:** I have turned my face sincerely towards He who has brought forth the heavens and the Earth and I am not of those who associate (others with Allah). Indeed my prayer, my sacrifice, my life and my death are for Allah, Lord of the worlds, no partner has He, with this I am commanded and I am of the Muslims. O Allah, You are the Sovereign, none has the right to be worshipped except You. You are my Lord and I am Your servant, I have wronged my own soul and have acknowledged my sin, so forgive me all my sins for no one forgives sins except You. Guide me to the best of characters for none can guide to it other than You, and deliver me from the worst of characters for none can deliver me from it other than You. Here I am, in answer to Your call, happy to serve you. All good is within Your hands and evil does not stem from You. I exist by your will and will return to you. Blessed and High are You, I seek Your forgiveness and repent unto You. (Allah does not create pure evil which does not have any good or contain any benefit, wisdom or mercy at all, nor does He punish anyone without having commited a sin. Something can be good in terms of its creation when viewed in a particular perspective and at the same time be evil when viewed in another way. Allah created the devil and by him, He tests His servants, so there are those who hate the devil, fight him and his way and they stand at enmity towards him and his followers and there are others who are at allegiance with the devil and follow his steps. So evil exists in His creatures by His will and wisdom, not in His actions or act of creating.)
- **After:** I have turned my face sincerely towards He who has brought forth the heavens and the Earth and I am not of those who associate (others with Allah). Indeed my prayer, my sacrifice, my life and my death are for Allah, Lord of the worlds, no partner has He, with this I am commanded and I am of the Muslims. O Allah, You are the Sovereign, none has the right to be worshipped except You. You are my Lord and I am Your servant, I have wronged my own soul and have acknowledged my sin, so forgive me all my sins for no one forgives sins except You. Guide me to the best of characters for none can guide to it other than You, and deliver me from the worst of characters for none can deliver me from it other than You. Here I am, in answer to Your call, happy to serve You. All good is within Your hands and evil does not stem from You. I exist by Your will and will return to You. Blessed and High are You, I seek Your forgiveness and repent unto You. (Allah does not create pure evil which does not have any good or contain any benefit, wisdom or mercy at all, nor does He punish anyone without having committed a sin. Something can be good in terms of its creation when viewed in a particular perspective and at the same time be evil when viewed in another way. Allah created the devil and by him, He tests His servants, so there are those who hate the devil, fight him and his way and they stand at enmity towards him and his followers and there are others who are at allegiance with the devil and follow his steps. So evil exists in His creatures by His will and wisdom, not in His actions or act of creating.)

### #98 — Invocations for the beginning of the prayer

**transliteration** — Capitalised after full stop

- **Before:** Allahumma rabba jibra-eel, wameeka-eel, wa-israfeel fatiras-samawati walard, ‘alimal-ghaybi washshahadah, anta tahkumu bayna ‘ibadika feema kanoo feehi yakhtalifoon. ihdinee limakh-tulifa feehi minal-haqqi bi-ithnik, innaka tahdee man tasha-o ila siratin mustaqeem
- **After:** Allahumma rabba jibra-eel, wameeka-eel, wa-israfeel fatiras-samawati walard, ‘alimal-ghaybi washshahadah, anta tahkumu bayna ‘ibadika feema kanoo feehi yakhtalifoon. Ihdinee limakh-tulifa feehi minal-haqqi bi-ithnik, innaka tahdee man tasha-o ila siratin mustaqeem

**translation** — Typo 'angles' -> 'angels'

- **Before:** O Allah, Lord of Jibra-eel, Meeka-eel and Israfeel (great angles), Creator of the heavens and the Earth, Knower of the seen and the unseen. You are the arbitrator between Your servants in that which they have disputed. Guide me to the truth by Your leave, in that which they have differed, for verily You guide whom You will to a straight path.
- **After:** O Allah, Lord of Jibra-eel, Meeka-eel and Israfeel (great angels), Creator of the heavens and the Earth, Knower of the seen and the unseen. You are the arbitrator between Your servants in that which they have disputed. Guide me to the truth by Your leave, in that which they have differed, for verily You guide whom You will to a straight path.

### #99 — Invocations for the beginning of the prayer

**transliteration** — Removed stray ').(' between the two parts

- **Before:** Allahu akbaru kabeera, Allahu akbaru kabeera, Allahu akbaru kabeera, walhamdu lillahi katheera, walhamdu lillahi katheera, walhamdu lillahi katheera, wasubhanal-lahi bukratan wa-aseela.)(a‘oothu billahi minash-shaytani min nafkhihi wanafthihi wahamzih
- **After:** Allahu akbaru kabeera, Allahu akbaru kabeera, Allahu akbaru kabeera, walhamdu lillahi katheera, walhamdu lillahi katheera, walhamdu lillahi katheera, wasubhanal-lahi bukratan wa-aseela. A‘oothu billahi minash-shaytani min nafkhihi wanafthihi wahamzih

**translation** — Unwrapped the isti‘athah from parentheses (it is part of the dhikr) and added the '(three times)' marker that the Arabic has (ثلاثاً)

- **Before:** Allah is Most Great, Allah is Most Great, Allah is Most Great, much praise is for Allah, much praise is for Allah, much praise is for Allah, and I declare the perfection of Allah in the early morning and in the late afternoon. (I take refuge with Allah from the devil, from his pride, his poetry and his madness.)
- **After:** Allah is Most Great, Allah is Most Great, Allah is Most Great, much praise is for Allah, much praise is for Allah, much praise is for Allah, and I declare the perfection of Allah in the early morning and in the late afternoon. (three times) I take refuge with Allah from the devil, from his pride, his poetry and his madness.

### #100 — Invocations for the beginning of the prayer

**translation** — Capitalised 'Your' (refers to Allah)

- **Before:** O Allah, to You belongs all praise, You are the Light of the heavens and the Earth and all that is within them. To You belongs all praise, You are the Sustainer of the heavens and the Earth and all that is within them. To You belongs all praise. You are Lord of the heavens and the Earth and all that is within them. To You belongs all praise and the kingdom of the heavens and the Earth and all that is within them. To You belongs all praise, You are the King of the heavens and the Earth and to You belongs all praise. You are The Truth, Your promise is true, your Word is true, and the Day in which we will encounter You is true, the Garden of Paradise is true and the Fire is true, and the Prophets are true, Muhammad is true and the Final Hour is true. O Allah, unto You I have submitted, and upon You I have relied, and in You I have believed, and to You I have turned in repentance, and over You I have disputed, and to You I have turned for judgment. So forgive me for what has come to pass of my sins and what will come to pass, and what I have hidden and what I have made public. You are Al-Muqaddim and Al-Mu-akhkhir. None has the right to be worshipped except You, You are my Deity, none has the right to be worshipped except You. (Meaning of Al-Muqaddim and Al-Mu-akhkhir: Allah puts forward and favours whom He wills from amongst His creation just as He defers and holds back whom He wills in accordance to His wisdom. E.g. Favouring man over the rest of creation, favouring the Prophets over the rest of mankind, favouring Muhammad over all the Prophets and Messengers…etc.)
- **After:** O Allah, to You belongs all praise, You are the Light of the heavens and the Earth and all that is within them. To You belongs all praise, You are the Sustainer of the heavens and the Earth and all that is within them. To You belongs all praise. You are Lord of the heavens and the Earth and all that is within them. To You belongs all praise and the kingdom of the heavens and the Earth and all that is within them. To You belongs all praise, You are the King of the heavens and the Earth and to You belongs all praise. You are The Truth, Your promise is true, Your Word is true, and the Day in which we will encounter You is true, the Garden of Paradise is true and the Fire is true, and the Prophets are true, Muhammad is true and the Final Hour is true. O Allah, unto You I have submitted, and upon You I have relied, and in You I have believed, and to You I have turned in repentance, and over You I have disputed, and to You I have turned for judgment. So forgive me for what has come to pass of my sins and what will come to pass, and what I have hidden and what I have made public. You are Al-Muqaddim and Al-Mu-akhkhir. None has the right to be worshipped except You, You are my Deity, none has the right to be worshipped except You. (Meaning of Al-Muqaddim and Al-Mu-akhkhir: Allah puts forward and favours whom He wills from amongst His creation just as He defers and holds back whom He wills in accordance to His wisdom. E.g. Favouring man over the rest of creation, favouring the Prophets over the rest of mankind, favouring Muhammad over all the Prophets and Messengers…etc.)

### #101 — Invocations during Ruki' (bowing in prayer)

**translation** — Removed stray closing quote, added space

- **Before:** How perfect my Lord is, The Supreme.’(three times)
- **After:** How perfect my Lord is, The Supreme. (three times)

### #103 — Invocations during Ruki' (bowing in prayer)

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Subboohun quddoos, rabbul-mala-ikati warrooh.
- **After:** Perfect and Holy (He is), Lord of the angels...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held the proper form)

- **Before:** Subbuwhun, qudduwsun, rabbu almalaiikahi waalrruwhi
- **After:** Subboohun quddoos, rabbul-mala-ikati warrooh

**translation** — Typo 'angles' -> 'angels'

- **Before:** Perfect and Holy (He is), Lord of the angles and the Rooh (i.e. Jibra-eel).
- **After:** Perfect and Holy (He is), Lord of the angels and the Rooh (i.e. Jibra-eel).

### #105 — Invocations during Ruki' (bowing in prayer)

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Subhana thil-jabaroot, walmalakoot, walkibriya/, wal‘athamah
- **After:** Subhana thil-jabaroot, walmalakoot, walkibriya-i, wal‘athamah

### #108 — Invocations for rising from the Ruki'

**transliteration** — '/' hamza markers -> hyphen

- **Before:** Mil-as-samawati wamil-al-ard, wama baynahuma, wamil/a ma shi/ta min shay-in ba‘d, ahlath-thana-i walmajd, ahaqqu ma qalal-‘abd, wakulluna laka ‘abd. Allahumma la mani‘a lima a‘tayt, wala mu‘tiya lima mana‘t, wala yanfa‘u thal-jaddi minkal-jad
- **After:** Mil-as-samawati wamil-al-ard, wama baynahuma, wamil-a ma shi-ta min shay-in ba‘d, ahlath-thana-i walmajd, ahaqqu ma qalal-‘abd, wakulluna laka ‘abd. Allahumma la mani‘a lima a‘tayt, wala mu‘tiya lima mana‘t, wala yanfa‘u thal-jaddi minkal-jad

### #109 — Invocations during Sujood

**translation** — Removed stray closing quote, added space

- **Before:** How perfect my Lord is, The Most High.’(three times)
- **After:** How perfect my Lord is, The Most High. (three times)

### #110 — Invocations during Sujood

**transliteration** — Removed stray space

- **Before:** Subhanakal-lahumma rabbana wabihamdik, allahummagh- fir lee
- **After:** Subhanakal-lahumma rabbana wabihamdik, allahummagh-fir lee

### #111 — Invocations during Sujood

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Subbohoon quddos, rabbul-mala-ikati warrooh.
- **After:** Perfect and Holy (He is), Lord of the angels...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held the proper form)

- **Before:** Subbuwhun, qudduwsun, rabbu almalaiikahi waalrruwhi
- **After:** Subboohun quddoos, rabbul-mala-ikati warrooh

**translation** — Typo 'angles' -> 'angels'

- **Before:** Perfect and Holy (He is), Lord of the angles and the Rooh (i.e. Jibra-eel).
- **After:** Perfect and Holy (He is), Lord of the angels and the Rooh (i.e. Jibra-eel).

### #113 — Invocations during Sujood

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Subhana thil-jabaroot, walmalakoot, walkibriya/, wal‘athamah
- **After:** Subhana thil-jabaroot, walmalakoot, walkibriya-i, wal‘athamah

### #114 — Invocations during Sujood

**transliteration** — Removed stray space/hyphens (style 'wa‘ala…')

- **Before:** Allahummagh-fir lee thanbee kullah, diqqahu wajillah, wa-awwalahu wa-akhirah, wa- ‘alaniyyatahu wa-sirrah
- **After:** Allahummagh-fir lee thanbee kullah, diqqahu wajillah, wa-awwalahu wa-akhirah, wa‘alaniyyatahu wasirrah

### #118 — Supplications for prostrating due to recitation of the Qur'an

**transliteration** — Removed stray { } braces; romanised the Quranic phrase in the dataset style and restored its 'fa-' (Arabic: فتبارك)

- **Before:** Sajada wajhee lillathee khalaqahu washaqqa sam‘ahu wabasarahu bihawlihi waquwwatih { tabaraka Allahu ahsanu alkhaliqeen}
- **After:** Sajada wajhee lillathee khalaqahu washaqqa sam‘ahu wabasarahu bihawlihi waquwwatih, fatabarakal-lahu ahsanul-khaliqeen

**translation** — Removed stray '<<'

- **Before:** My face fell prostrate before He who created it and brought forth its faculties of hearing and seeing by His might and power.<< So Blessed is Allah, the best of creators.
- **After:** My face fell prostrate before He who created it and brought forth its faculties of hearing and seeing by His might and power. So blessed is Allah, the best of creators.

### #121 — How to recite blessings on the Prophet after the Tashahhud

**translation** — Fixed broken note '((al. has been…' (unbalanced parentheses); 'it’s' -> 'its'; 'Mohammad' -> 'Muhammad'

- **Before:** O Allah, send prayers upon Muhammad and the followers of Muhammad, just as You sent prayers upon Ibraheem and upon the followers of Ibraheem. Verily, You are full of praise and majesty. O Allah, send blessings upon Mohammad and upon the family of Muhammad, just as You sent blessings upon Ibraheem and upon the family of Ibraheem. Verily, You are full of praise and majesty. (send prayers: praise and exalt him in the highest and superior of gatherings: that of the closest angels to Allah)((al. has been translated in it’s broadest sense: some scholars are of the view that the meaning here is more specific and that it means: his followers from among his family.)
- **After:** O Allah, send prayers upon Muhammad and the followers of Muhammad, just as You sent prayers upon Ibraheem and upon the followers of Ibraheem. Verily, You are full of praise and majesty. O Allah, send blessings upon Muhammad and upon the family of Muhammad, just as You sent blessings upon Ibraheem and upon the family of Ibraheem. Verily, You are full of praise and majesty. (send prayers: praise and exalt him in the highest and superior of gatherings: that of the closest angels to Allah.) (The word ‘al’ has been translated in its broadest sense: some scholars are of the view that the meaning here is more specific and that it means: his followers from among his family.)

### #122 — How to recite blessings on the Prophet after the Tashahhud

**transliteration** — Capitalised after full stop

- **Before:** Allahumma salli ‘ala Muhammad wa-‘ala azwajihi wathurriyyatihi kama sallayta ‘ala ali Ibraheem, wabarik ‘ala Muhammad, wa-‘ala azwajihi wathurriyyatih, kama barakta ‘ala ali Ibraheem. innaka Hameedun Majeed
- **After:** Allahumma salli ‘ala Muhammad wa-‘ala azwajihi wathurriyyatihi kama sallayta ‘ala ali Ibraheem, wabarik ‘ala Muhammad, wa-‘ala azwajihi wathurriyyatih, kama barakta ‘ala ali Ibraheem. Innaka Hameedun Majeed

### #123 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — Typo 'shari' -> 'sharri' (شرّ)

- **Before:** Allahumma innee a‘oothu bika min ‘athabil-qabr, wamin ‘athabi jahannam, wamin fitnatil-mahya walmamat, wamin shari fitnatil-maseehid-dajjal
- **After:** Allahumma innee a‘oothu bika min ‘athabil-qabr, wamin ‘athabi jahannam, wamin fitnatil-mahya walmamat, wamin sharri fitnatil-maseehid-dajjal

### #124 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Allahumma innee a‘oothu bika min ‘athabil-qabr, wa-a‘oothu bika min fitnatil-maseehid-dajjal, wa-a‘oothu bika min fitnatil-mahya walmamat. Allahumma innee a‘oothu bika minal-ma/thami walmaghram
- **After:** Allahumma innee a‘oothu bika min ‘athabil-qabr, wa-a‘oothu bika min fitnatil-maseehid-dajjal, wa-a‘oothu bika min fitnatil-mahya walmamat. Allahumma innee a‘oothu bika minal-ma-thami walmaghram

### #125 — Invocations after the final Tash-ahhud and before ending the prayer

**translation** — Capitalised 'Your' (refers to Allah)

- **Before:** O Allah, I have indeed oppressed my soul excessively and none can forgive sin except You, so forgive me a forgiveness from Yourself and have mercy upon me. Surely, You are The Most-Forgiving, The Most-Merciful. (From Yourself: i.e. from Your innermost grace without deserving it and a forgiveness which is befitting to your tremendous generosity.)
- **After:** O Allah, I have indeed oppressed my soul excessively and none can forgive sin except You, so forgive me a forgiveness from Yourself and have mercy upon me. Surely, You are The Most-Forgiving, The Most-Merciful. (From Yourself: i.e. from Your innermost grace without deserving it and a forgiveness which is befitting to Your tremendous generosity.)

### #126 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — Typo 'asraftt'

- **Before:** Allahummagh-fir lee ma qaddamtu, wama akhkhart, wama asrartu wama a‘lant, wama asraftt, wama anta a‘lamu bihi minnee, antal-muqaddimu wa-antal-mu-akhkhiru la ilaha illa ant
- **After:** Allahummagh-fir lee ma qaddamtu, wama akhkhart, wama asrartu wama a‘lant, wama asraft, wama anta a‘lamu bihi minnee, antal-muqaddimu wa-antal-mu-akhkhiru la ilaha illa ant

### #128 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — Removed stray space

- **Before:** Allahumma innee a‘oothu bika minal-bukhl, wa-a‘oothu bika minal-jubn, wa-a‘oothu bika min an oradda ila arthalil- ‘umur, wa-a‘oothu bika min fitnatid-dunya wa‘athabil-qabr
- **After:** Allahumma innee a‘oothu bika minal-bukhl, wa-a‘oothu bika minal-jubn, wa-a‘oothu bika min an oradda ila arthalil-‘umur, wa-a‘oothu bika min fitnatid-dunya wa‘athabil-qabr

**translation** — Explanatory gloss was in double quotes; put in ( ) like the other glosses

- **Before:** O Allah, I take refuge in You from miserliness and cowardice, I take refuge in You lest I be returned to the worst of lives “i.e. old age, being weak, incapable and in a state of fear”, and I take refuge in You from the trials and tribulations of this life and the punishment of the grave.
- **After:** O Allah, I take refuge in You from miserliness and cowardice, I take refuge in You lest I be returned to the worst of lives (i.e. old age, being weak, incapable and in a state of fear), and I take refuge in You from the trials and tribulations of this life and the punishment of the grave.

### #130 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — '/' hamza marker -> hyphen; Hamza marked with hyphen

- **Before:** Allahumma bi‘ilmikal-ghayb, waqudratika ‘alal-khalq, ahyinee ma ‘alimtal-hayata khayran lee watawaffanee itha ‘alimtal-wafata khayran lee, allahumma innee as-aluka khashyataka fil-ghaybi washshahadah, wa-as-aluka kalimatal-haqqi fir-rida walghadab, wa-as-alukal-qasda fil-ghina walfaqr, wa-as-aluka na‘eeman la yanfad, wa-as-aluka qurrata ‘aynin la tanqati‘, wa-as-alukar-rida ba‘dal-qada/, wa-as-aluka bardal-‘ayshi ba‘dal-mawt, wa-as-aluka laththatan-nathari ila wajhik, washshawqa ila liqa-ik fee ghayri darraa mudirrah, wala fitnatin mudillah, allahumma zayyinna bizeenatil-eeman waj‘alna hudatan muhtadeen
- **After:** Allahumma bi‘ilmikal-ghayb, waqudratika ‘alal-khalq, ahyinee ma ‘alimtal-hayata khayran lee watawaffanee itha ‘alimtal-wafata khayran lee, allahumma innee as-aluka khashyataka fil-ghaybi washshahadah, wa-as-aluka kalimatal-haqqi fir-rida walghadab, wa-as-alukal-qasda fil-ghina walfaqr, wa-as-aluka na‘eeman la yanfad, wa-as-aluka qurrata ‘aynin la tanqati‘, wa-as-alukar-rida ba‘dal-qada-i, wa-as-aluka bardal-‘ayshi ba‘dal-mawt, wa-as-aluka laththatan-nathari ila wajhik, washshawqa ila liqa-ik fee ghayri darra-a mudirrah, wala fitnatin mudillah, allahumma zayyinna bizeenatil-eeman waj‘alna hudatan muhtadeen

**translation** — Capitalised 'You' (refers to Allah)

- **Before:** O Allah, by Your knowledge of the unseen and Your power over creation, keep me alive so long as You know such life to be good for me and take me if You know death to be better for me. O Allah, make me fearful of You whether in secret or in public and I ask You to make me true in speech, in times of pleasure and anger. I ask you to make me moderate in times of wealth and poverty and I ask You for everlasting bliss and joy which will never cease. I ask You to make me pleased with what You have decreed and for an easy life after death. I ask You for the sweetness of looking upon Your Face and a longing to encounter You in a manner which does not entail a calamity which will bring about harm nor a trial which will cause deviation. O Allah, beautify us with the adornment of faith and make us of those who guide and are rightly guided.
- **After:** O Allah, by Your knowledge of the unseen and Your power over creation, keep me alive so long as You know such life to be good for me and take me if You know death to be better for me. O Allah, make me fearful of You whether in secret or in public and I ask You to make me true in speech, in times of pleasure and anger. I ask You to make me moderate in times of wealth and poverty and I ask You for everlasting bliss and joy which will never cease. I ask You to make me pleased with what You have decreed and for an easy life after death. I ask You for the sweetness of looking upon Your Face and a longing to encounter You in a manner which does not entail a calamity which will bring about harm nor a trial which will cause deviation. O Allah, beautify us with the adornment of faith and make us of those who guide and are rightly guided.

### #131 — Invocations after the final Tash-ahhud and before ending the prayer

**translation** — Typo 'AS-Samad' -> 'As-Samad' (x2)

- **Before:** O Allah, I ask You O Allah, as You are The One, The Only, AS-Samad, The One who begets not, nor was He begotten and there is none like unto Him that You forgive me my sins for verily You are The Oft-Forgiving, Most-Merciful. (AS-Samad: The Self-Sufficient Master, Possessor of perfect attributes whom all of creation turn to in all their needs.)
- **After:** O Allah, I ask You O Allah, as You are The One, The Only, As-Samad, The One who begets not, nor was He begotten and there is none like unto Him that You forgive me my sins for verily You are The Oft-Forgiving, Most-Merciful. (As-Samad: The Self-Sufficient Master, Possessor of perfect attributes whom all of creation turn to in all their needs.)

### #132 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — Hyphen convention (bi-annaka, as in #131)

- **Before:** Allahumma innee as-aluka bianna lakal-hamd, la ilaha illa ant wahdaka la shareeka lak, almannan, ya badee‘as-samawati wal-ard, ya thal-jalali wal-ikram, ya hayyu ya qayyoom, innee as-alukal-jannah, wa-a‘oothu bika minan-nar
- **After:** Allahumma innee as-aluka bi-anna lakal-hamd, la ilaha illa ant wahdaka la shareeka lak, almannan, ya badee‘as-samawati wal-ard, ya thal-jalali wal-ikram, ya hayyu ya qayyoom, innee as-alukal-jannah, wa-a‘oothu bika minan-nar

### #133 — Invocations after the final Tash-ahhud and before ending the prayer

**transliteration** — Typo 'inne' -> 'innee'; hyphen convention

- **Before:** Allahumma inne as-aluka biannee ashhadu annaka antal-lah, la ilaha illa ant, al-ahadus-samad, allathee lam yalid walam yoolad walam yakun lahu kufuwan ahad
- **After:** Allahumma innee as-aluka bi-annee ashhadu annaka antal-lah, la ilaha illa ant, al-ahadus-samad, allathee lam yalid walam yoolad walam yakun lahu kufuwan ahad

**translation** — Typo 'AS-Samad' -> 'As-Samad' (x2)

- **Before:** O Allah, I ask You, as I bear witness that You are Allah, none has the right to be worshipped except You, The One, AS-Samad Who begets not nor was He begotten and there is none like unto Him. (AS-Samad: The Self-Sufficient Master, Possessor of perfect attributes whom all of creation turn to in all their needs.)
- **After:** O Allah, I ask You, as I bear witness that You are Allah, none has the right to be worshipped except You, The One, As-Samad Who begets not nor was He begotten and there is none like unto Him. (As-Samad: The Self-Sufficient Master, Possessor of perfect attributes whom all of creation turn to in all their needs.)

### #134 — Istikharah (seeking Allah's Counsel)

**transliteration** — Field mixed English narration with a partial transliteration. The Arabic is the full narration (قال جابر…), so the whole Arabic is now romanised; the supplication itself reuses the existing transliteration, and the parts it skipped (ويسمي حاجته / أو قال عاجله وآجله) are now included

- **Before:** On the authority of Jabir Ibn ‘Abdullah , he said: ’The Prophet would instruct us to pray for guidance in all of our concerns, just as he would teach us a chapter from the Quran. He would say ’ If any of you intends to undertake a matter then let him pray two supererogatory units (two rak‘ah nafilah) of prayer and after which he should supplicate: Allahumma innee astakheeruka bi‘ilmik, wa-astaqdiruka biqudratik, wa-as-aluka min fadlikal-‘atheem, fa-innaka taqdiru wala aqdir, wata‘lamu wala a‘lam ,wa-anta ‘allamul ghuyoob, allahumma in kunta ta‘lamu anna hathal-amr (say your need) khayrun lee fee deenee wama‘ashee wa‘aqibati amree faqdurhu lee, wayassirhu lee, thumma barik lee feeh, wa-in kunta ta‘lamu anna hathal-amr sharrun lee fee deenee wama‘ashee wa‘aqibati amree fasrifhu ‘annee wasrifnee ‘anh, waqdur liyal-khayra haythu kan, thumma ardinee bih.)(One who seeks guidance from his Creator and consults his fellow believers and then remains firm in his resolve does not regret, for Allah has said:washawirhum fee al-amri fa-itha ‘azamta fatawakkal ‘ala Allah)(chapter 3 verse 159
- **After:** Qala Jabiru bnu ‘Abdil-lahi radiyal-lahu ‘anhuma: kana rasoolul-lahi sallal-lahu ‘alayhi wasallam yu‘allimunal-istikharata fil-umoori kulliha kama yu‘allimunas-soorata minal-Qur-an, yaqool: (Itha hamma ahadukum bil-amri falyarka‘ rak‘atayni min ghayril-fareedah, thumma liyaqul: Allahumma innee astakheeruka bi‘ilmik, wa-astaqdiruka biqudratik, wa-as-aluka min fadlikal-‘atheem, fa-innaka taqdiru wala aqdir, wata‘lamu wala a‘lam, wa-anta ‘allamul-ghuyoob, allahumma in kunta ta‘lamu anna hathal-amra (wayusammee hajatah) khayrun lee fee deenee wama‘ashee wa‘aqibati amree (aw qal: ‘ajilihi wa-ajilih) faqdurhu lee wayassirhu lee thumma barik lee feeh, wa-in kunta ta‘lamu anna hathal-amra sharrun lee fee deenee wama‘ashee wa‘aqibati amree (aw qal: ‘ajilihi wa-ajilih) fasrifhu ‘annee wasrifnee ‘anh, waqdur liyal-khayra haythu kan, thumma ardinee bih). Wama nadima manis-takharal-khaliq, washawaral-makhlooqeenal-mu-mineen, watathabbata fee amrih, faqad qalal-lahu ta‘ala: (Washawirhum fil-amri fa-itha ‘azamta fatawakkal ‘alal-lah)

**translation** — Removed an unclosed ' quote

- **Before:** On the authority of Jabir Ibn ‘Abdullah, he said: 'The Prophet would instruct us to pray for guidance in all of our concerns, just as he would teach us a chapter from the Quran. He would say: If any of you intends to undertake a matter then let him pray two supererogatory units (two rak‘ah nafilah) of prayer and after which he should supplicate: O Allah, I seek Your counsel by Your knowledge and by Your power I seek strength and I ask You from Your immense favour, for verily You are able while I am not and verily You know while I do not and You are the Knower of the unseen. O Allah, if You know this affair - and here he mentions his need - to be good for me in relation to my religion, my life, and end, then decree and facilitate it for me, and bless me with it, and if You know this affair to be ill for me towards my religion, my life, and end, then remove it from me and remove me from it, and decree for me what is good wherever it be and make me satisfied with such. (One who seeks guidance from his Creator and consults his fellow believers and then remains firm in his resolve does not regret, for Allah has said: ...and consult them in the affair. Then when you have taken a decision, put your trust in Allah...)
- **After:** On the authority of Jabir Ibn ‘Abdullah, he said: The Prophet would instruct us to pray for guidance in all of our concerns, just as he would teach us a chapter from the Quran. He would say: If any of you intends to undertake a matter then let him pray two supererogatory units (two rak‘ah nafilah) of prayer and after which he should supplicate: O Allah, I seek Your counsel by Your knowledge and by Your power I seek strength and I ask You from Your immense favour, for verily You are able while I am not and verily You know while I do not and You are the Knower of the unseen. O Allah, if You know this affair - and here he mentions his need - to be good for me in relation to my religion, my life, and end, then decree and facilitate it for me, and bless me with it, and if You know this affair to be ill for me towards my religion, my life, and end, then remove it from me and remove me from it, and decree for me what is good wherever it be and make me satisfied with such. (One who seeks guidance from his Creator and consults his fellow believers and then remains firm in his resolve does not regret, for Allah has said: ...and consult them in the affair. Then when you have taken a decision, put your trust in Allah...)

### #135 — Invocation to say if you stir in the night

**transliteration** — Added the missing 'wal-ardi' (Arabic: والأرض)

- **Before:** La ilaha illal-lahul-wahidul-qahhar, rabbus-samawati wama baynahuma, al‘azeezul-ghaffar
- **After:** La ilaha illal-lahul-wahidul-qahhar, rabbus-samawati wal-ardi wama baynahuma, al-‘azeezul-ghaffar

**translation** — Typo 'AL-Qahhar' -> 'Al-Qahhar' (x2)

- **Before:** None has the right to be worshipped except Allah, The One, AL-Qahhar. Lord of the heavens and the Earth and all between them, The Exalted in Might, The Oft-Forgiving. (AL-Qahhar: The One Who has subdued all of creation and Whom all of creation are subservient to. All movements occur by His will.)
- **After:** None has the right to be worshipped except Allah, The One, Al-Qahhar. Lord of the heavens and the Earth and all between them, The Exalted in Might, The Oft-Forgiving. (Al-Qahhar: The One Who has subdued all of creation and Whom all of creation are subservient to. All movements occur by His will.)

### #136 — What to say if you are afraid to go to sleep or feel lonely and depressed

**transliteration** — Capitalised first letter; added missing space after comma

- **Before:** a‘oothu bikalimatil-lahit-tammat min ghadabih,wa‘iqabih, washarri ‘ibadih, wamin hamazatish-shayateen, wa-an yahduroon
- **After:** A‘oothu bikalimatil-lahit-tammat min ghadabih, wa‘iqabih, washarri ‘ibadih, wamin hamazatish-shayateen, wa-an yahduroon

### #137 — What to do if you have a bad dream or nightmare

**title** — Title was a broken fragment ('…three times)(Spit: A form...')

- **Before:** Spit on your left three times)(Spit: A form...
- **After:** Spit on your left three times...

**translation** — Untangled nested/unbalanced brackets '[((…)(…)) - (…) ]'. Dropped the final item '(Get up and pray if you so desire.)': it is not in this entry's Arabic and is entry #138 itself

- **Before:** [((Spit on your left three times)(Spit: A form of spitting comprising mainly of air with little spittle)) - (Seek refuge in Allah from shaytan and the evil of what you saw (Three Times)) - (Do not relate it to anyone) - (Turn and sleep on the opposite side to which you were sleeping on previously.) - (Get up and pray if you so desire.) ]
- **After:** Spit on your left three times (spit: a form of spitting comprising mainly of air with little spittle). Seek refuge in Allah from shaytan and the evil of what you saw (three times). Do not relate it to anyone. Turn and sleep on the opposite side to which you were sleeping on previously.

### #138 — What to do if you have a bad dream or nightmare

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** wyaquwmu yusalliy iin araada dhalika
- **After:** Wayaqoomu yusallee in arada thalik

### #141 — Invocations for Qunut in the Witr prayer

**transliteration** — Removed stray space; '/' hamza marker -> hyphen

- **Before:** Allahumma iyyaka na‘bud, walaka nusallee wanasjud, wa-ilayka nas‘a wanahfid, narjoo rahmatak, wanakhsha ‘athabak, inna ‘athabaka bilkafireena mulhaq. Allahumma inna nasta‘eenuk, wanastaghfiruk, wanuthnee ‘alaykal- khayr, wala nakfuruk, wanu/minu bik, wanakhda‘u lak wanakhla‘u man yakfuruk
- **After:** Allahumma iyyaka na‘bud, walaka nusallee wanasjud, wa-ilayka nas‘a wanahfid, narjoo rahmatak, wanakhsha ‘athabak, inna ‘athabaka bilkafireena mulhaq. Allahumma inna nasta‘eenuk, wanastaghfiruk, wanuthnee ‘alaykal-khayr, wala nakfuruk, wanu-minu bik, wanakhda‘u lak wanakhla‘u man yakfuruk

### #142 — What to say immediately following the Witr prayer

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('..on the third time he would raise his voice, elongate it and add: (')

- **Before:** Subhanal-malikil-quddoos..on the third time he would raise his voice, elongate it and add: (Rabbil-mala-ikati warrooh
- **After:** Subhanal-malikil-quddoos. Rabbil-mala-ikati warrooh

**translation** — '.' used where ';' was meant inside the note (left the note looking unclosed); typo 'angles' -> 'angels'

- **Before:** How perfect The King, The Holy One is. (three times. on the third time he would raise his voice, elongate it and add: Lord of the angles and the Rooh (i.e. Jibra-eel).)
- **After:** How perfect The King, The Holy One is. (three times; on the third time he would raise his voice, elongate it and add: Lord of the angels and the Rooh (i.e. Jibra-eel).)

### #143 — Invocations in times of worry and grief

**transliteration** — '/' hamza marker -> hyphen; Hamza marked with hyphen

- **Before:** Allahumma innee ‘abduk, ibnu ‘abdik, ibnu amatik, nasiyatee biyadik, madin fiyya hukmuk, ‘adlun fiyya qada-ok, as-aluka bikulli ismin huwa lak, sammayta bihi nafsak, aw anzaltahu fee kitabik, aw ‘allamtahu ahadan min khalqik awis-ta/tharta bihi fee ‘ilmil-ghaybi ‘indak, an taj‘alal-Qurana rabee‘a qalbee, wanoora sadree, wajalaa huznee wathahaba hammee
- **After:** Allahumma innee ‘abduk, ibnu ‘abdik, ibnu amatik, nasiyatee biyadik, madin fiyya hukmuk, ‘adlun fiyya qada-ok, as-aluka bikulli ismin huwa lak, sammayta bihi nafsak, aw anzaltahu fee kitabik, aw ‘allamtahu ahadan min khalqik awis-ta-tharta bihi fee ‘ilmil-ghaybi ‘indak, an taj‘alal-Qurana rabee‘a qalbee, wanoora sadree, wajala-a huznee wathahaba hammee

### #145 — Invocations for anguish

**translation** — 'The Supreme' (العظيم, rendered as in #88/#101/#171/#279) had been dropped, leaving 'Allah Forbearing'

- **Before:** None has the right to be worshipped except Allah Forbearing. None has the right to be worshipped except Allah, Lord of the magnificent throne. None has the right to be worshipped except Allah, Lord of the heavens, Lord of the Earth and Lord of the noble throne.
- **After:** None has the right to be worshipped except Allah, The Supreme, The Forbearing. None has the right to be worshipped except Allah, Lord of the magnificent throne. None has the right to be worshipped except Allah, Lord of the heavens, Lord of the Earth and Lord of the noble throne.

### #146 — Invocations for anguish

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Allahumma rahmataka arjoo fala takilnee ila nafsee tarfata ‘ayn, wa-aslih lee sha/nee kullah, la ilaha illa ant
- **After:** Allahumma rahmataka arjoo fala takilnee ila nafsee tarfata ‘ayn, wa-aslih lee sha-nee kullah, la ilaha illa ant

### #148 — Invocations for anguish

**title** — Title was copied from the previous entry (#147)

- **Before:** None has the right to be worshipped except You. How perfect You are, verily I was among the wrong-doers.
- **After:** Allah, Allah is my Lord, I do not associate...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Allah Allah rabbiy laa aushriku bihi shayiaan
- **After:** Allahu Allahu rabbee la oshriku bihi shay-an

### #150 — Invocations for when you meet an adversary or a powerful ruler.

**transliteration** — Transliteration had 'ajoolu' (أجول, a known variant reading) but this entry's Arabic is أحولُ (ahoolu); aligned with the Arabic

- **Before:** Allahumma anta ‘adudee, wa-anta naseeree, bika ajoolu wabika asoolu wabika oqatil
- **After:** Allahumma anta ‘adudee, wa-anta naseeree, bika ahoolu wabika asoolu wabika oqatil

### #152 — Invocations against the oppression of rulers

**transliteration** — Normalised to the dataset style (used ' for ʿayn and hamza); English '(here you mention the person's name)' replaced by the Arabic's own placeholder فلان بن فلان (fulanibni fulan)

- **Before:** Allaahumma rabbas-samaawaatis-sab'i, wa Rabbal-'Arshil-'Adheem, Kun lee jaaran min (here you mention the person's name) wa 'ahzabihi min khalaa'iqika, 'an yafruta 'alayya 'ahadun minhum 'aw yatghaa,'Azza jaaruka, wa jalla thanaa'uka, wa laa 'ilaaha 'illaa 'Anta
- **After:** Allahumma rabbas-samawatis-sab‘, warabbal-‘arshil-‘atheem, kun lee jaran min fulanibni fulan, wa-ahzabihi min khala-iqik, an yafruta ‘alayya ahadun minhum aw yatgha, ‘azza jaruk, wajalla thana-uk, wala ilaha illa ant

**translation** — Capitalised 'Your/You' (refers to Allah)

- **Before:** O Allah, Lord of the seven heavens, Lord of the Magnificent Throne, be for me a support against [such and such a person] and his helpers from among your creatures, lest any of them abuse me or do me wrong. Mighty is your patronage and glorious are your praises. There is none worthy of worship but you.
- **After:** O Allah, Lord of the seven heavens, Lord of the Magnificent Throne, be for me a support against [such and such a person] and his helpers from among Your creatures, lest any of them abuse me or do me wrong. Mighty is Your patronage and glorious are Your praises. There is none worthy of worship but You.

### #153 — Invocations against the oppression of rulers

**transliteration** — Normalised to the dataset style (used ' for ʿayn and hamza); typo 'aaruka' -> 'jaruk'; English '(name of the person)' replaced by the Arabic's own placeholder فلان (fulan)

- **Before:** Allaahu Akbar, Allaahu 'a'azzu min khalqihi jamee'an, Allaahu 'a'azzu mimmaa 'akhaafu wa 'ahdharu, 'a'oothu billaahil-lathee laa ilaaha illaa huwa, almumsikis-samaawaatis-sab'i 'an yaqa'na 'alaal-'ardhi 'illaa bi'ithnihi, min sharri 'abdika (name of the person) wa junoodihi wa 'atbaa'ihi wa ashyaa'ihi minal-jinni wal'insi, Allaahumma kun lee jaaran min sharrihim, Jalla thanaa'uka wa 'azza aaruka, wa tabaarakasmuka, wa laa ilaaha ghayruka
- **After:** Allahu akbar, Allahu a‘azzu min khalqihi jamee‘a, Allahu a‘azzu mimma akhafu wa-ahthar, a‘oothu billahil-lathee la ilaha illa huwa, al-mumsikis-samawatis-sab‘i an yaqa‘na ‘alal-ardi illa bi-ithnih, min sharri ‘abdika fulan, wajunoodihi wa-atba‘ihi wa-ashya‘ihi minal-jinni wal-ins, allahumma kun lee jaran min sharrihim, jalla thana-uk, wa‘azza jaruk, watabarakas-muk, wala ilaha ghayruk

**translation** — Missing word 'I'; Missing word 'are'

- **Before:** Allah is the Most Great, Mightier than all His creation. He is Mightier than what fear and dread. I seek refuge in Allah, Who there is none worthy of worship but Him. He is the One Who holds the seven heavens from falling upon the earth except by His command. I seek refuge in You Allah from the evil of Your slave [name of the person], and his helpers, his followers and his supporters from among the jinn and mankind. O Allah, be my support against their evil. Glorious Your praises and mighty is Your patronage. Blessed is Your Name, there is no true God but You. (Recite three times in Arabic)
- **After:** Allah is the Most Great, Mightier than all His creation. He is Mightier than what I fear and dread. I seek refuge in Allah, Who there is none worthy of worship but Him. He is the One Who holds the seven heavens from falling upon the earth except by His command. I seek refuge in You Allah from the evil of Your slave [name of the person], and his helpers, his followers and his supporters from among the jinn and mankind. O Allah, be my support against their evil. Glorious are Your praises and mighty is Your patronage. Blessed is Your Name, there is no true God but You. (Recite three times in Arabic)

### #155 — What to say if you fear people may harm you

**transliteration** — '/' hamza marker -> hyphen (شئت)

- **Before:** Allahummak-fineehim bima shi/
- **After:** Allahummak-fineehim bima shi-t

### #156 — Invocations for if you are stricken by in your faith

**title** — Title was the whole translation; shortened to an excerpt like other titles

- **Before:** Say: I seek refuge in Allah. (Then you should desist from doing what you are in doubt about.)
- **After:** Say: I seek refuge in Allah...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** yasta'iydhu bialllahi w yantahiy 'ammaa shk fiyhi
- **After:** Yasta‘eethu billahi wayantahee ‘amma shakka feeh

### #157 — Invocations for if you are stricken by in your faith

**title** — Title held a broken transliteration '( Amantu billahi warusulih.)'; replaced with translation excerpt

- **Before:** He should say: ( Amantu billahi warusulih.)
- **After:** He should say: I have believed in Allah...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (also stray '((')

- **Before:** yaquwlu: ((amantu bialllahi warusulihi
- **After:** Yaqool: amantu billahi warusulih

**translation** — Removed stray ')'; رسله is plural ('His messengers'), not 'His Messenger'

- **Before:** He should say: I have believed in Allah and His Messenger.)
- **After:** He should say: I have believed in Allah and His messengers.

### #158 — Invocations for if you are stricken by in your faith

**title** — Removed unmatched '(' from title

- **Before:** He should also recite the following verse: (He...
- **After:** He should also recite the following verse: He...

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic ('He should also recite the following verse: (' - the Arabic's own يقرأ قوله تعالى is transliterated instead)

- **Before:** He should also recite the following verse: (Huwa al-awwalu, waal-akhiru, waalththahiru waalbatinu wahuwa bikulli shayin ‘aleem
- **After:** Yaqra-u qawlahu ta‘ala: Huwal-awwalu wal-akhiru wath-thahiru wal-batinu wahuwa bikulli shay-in ‘aleem

**translation** — Removed stray ')' after the verse; 'ththahir' -> 'Aththahir'; spaces between notes

- **Before:** He should also recite the following verse: He is The First and The Last, Aththahir and Al-Batin and He knows well all things.)(ththahir: Indicates the greatness of His attributes and the insignificance of every single creation in respect to His greatness and Highness, for He is above all of His creation as regards His essence and attributes.)(Al-Batin: Indicates His awareness and knowledge of all secrets, of that which is in the hearts and the most intimate of things just as it indicates His closeness and nearness to all in a manner which befits His majesty.)
- **After:** He should also recite the following verse: He is The First and The Last, Aththahir and Al-Batin and He knows well all things. (Aththahir: Indicates the greatness of His attributes and the insignificance of every single creation in respect to His greatness and Highness, for He is above all of His creation as regards His essence and attributes.) (Al-Batin: Indicates His awareness and knowledge of all secrets, of that which is in the hearts and the most intimate of things just as it indicates His closeness and nearness to all in a manner which befits His majesty.)

### #161 — Invocation against the distractions of Satan during the prayer and recitation of the Quran

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** A'uwdhu biallhi mina alshhaytaani alrrajiymi, watful 'alaa yasarika
- **After:** A‘oothu billahi minash-shaytanir-rajeem, watful ‘ala yasarik

**translation** — '.' used where ')' was meant; closed the unclosed quotations

- **Before:** ‘Uthman Ibn Al-‘Aas narrated: I said ‘O Messenger of Allah, verily the devil comes between me and my prayer and recitation making me confused’ The Messenger of Allah replied ‘That is a devil called Khanzab, so if you sense his presence then seek refuge in Allah from him and spit (A form of spitting comprising mainly of air with little spittle. on your left side three times.
- **After:** ‘Uthman Ibn Al-‘Aas narrated: I said, ‘O Messenger of Allah, verily the devil comes between me and my prayer and recitation making me confused.’ The Messenger of Allah replied, ‘That is a devil called Khanzab, so if you sense his presence then seek refuge in Allah from him and spit (a form of spitting comprising mainly of air with little spittle) on your left side three times.’

### #162 — Invocation for when you find something becoming difficult for you

**transliteration** — Removed stray space; 'in' -> 'itha' (Arabic: إذا شئت); ' hamza -> hyphen

- **Before:** Allahumma la sahla illa ma ja‘altahu sahla, wa-anta taj‘alul- hazana in shi'ta sahla
- **After:** Allahumma la sahla illa ma ja‘altahu sahla, wa-anta taj‘alul-hazana itha shi-ta sahla

### #163 — What to say and do if you commit a sin

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Maa min 'abdin yudhnibu dhanbaan fayuhsinu alttuhuwra, thumma yaquwmu fayusalliy rak'atayni, thumma yastaghfiruallha illaa ghafara Allah lahu
- **After:** Ma min ‘abdin yuthnibu thanban fayuhsinut-tuhoor, thumma yaqoomu fayusallee rak‘atayn, thumma yastaghfirul-laha illa ghafaral-lahu lah

### #164 — Invocations against the Devil and his promptings

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Alasti'aadhahu biallhi minhu
- **After:** Al-isti‘athatu billahi minh

### #165 — Invocations against the Devil and his promptings

**title** — Closed the bracket

- **Before:** The Adhaan [call to prayer
- **After:** The Adhaan [call to prayer]

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Aladhaanu
- **After:** Al-athan

### #166 — Invocations against the Devil and his promptings

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Aladhkaaru wa qira'ahu alqurani
- **After:** Al-athkaru waqira-atul-Qur-an

### #167 — Invocation for when something you dislike happens, or for when you fail to achieve what you attempt to do

**transliteration** — Hamza marked with hyphen

- **Before:** Qaddaral-lah, wama shaa fa‘al
- **After:** Qaddaral-lah, wama sha-a fa‘al

### #168 — Congratulations for new parents and how they should respond

**transliteration** — Normalised to the dataset style (used ' for ʿayn/hamza); typo 'ruzigta' -> 'ruziqta'; the English 'The reply of the person being congratulated is to say:' replaced by the transliteration of the Arabic's own words (ويرد عليه المهنأ فيقول)

- **Before:** Baarakallaahu laka fil-mawhoobi laka, wa shakartal-waahiba, wa balagha 'ashuddahu, wa ruzigta birrahu. The reply of the person being congratulated is to say: Baarakallahu laka wa baaraka 'alayka, wa jazaakallaahu khayran, wa razaqakallaahu mithlahu, wa 'ajzala thawaabaka
- **After:** Barakal-lahu laka fil-mawhoobi lak, washakartal-wahib, wabalagha ashuddah, waruziqta birrah. Wayaruddu ‘alayhil-muhanna-u fayaqool: Barakal-lahu laka wabaraka ‘alayk, wajazakal-lahu khayran, warazaqakal-lahu mithlah, wa-ajzala thawabak

**translation** — '.' used where ')' was meant; Added closing full stop

- **Before:** May Allah bless you with His gift to you and may you (the new parent. give thanks, may the child reach the maturity of years, and may you be granted its righteousness. The reply of the person being congratulated is to say: May Allah bless you, and shower His blessings upon you, and may Allah reward you well and bestow upon you its like and reward you abundantly
- **After:** May Allah bless you with His gift to you and may you (the new parent) give thanks, may the child reach the maturity of years, and may you be granted its righteousness. The reply of the person being congratulated is to say: May Allah bless you, and shower His blessings upon you, and may Allah reward you well and bestow upon you its like and reward you abundantly.

### #169 — How to seek Allah's protection for children

**transliteration** — English narration replaced with the transliteration of the Arabic's own narration (كان رسول الله ﷺ يعوذ الحسن والحسين…); the supplication reuses the existing transliteration

- **Before:** Ibn ‘Abbas related that the Messenger of Allah used to commend Al-Hasan and Al-Husayn to Allah’s protection, saying: (O‘eethukuma bikalimatil-lahit-tammah, min kulli shaytanin wahammah, wamin kulli ‘aynin lammah
- **After:** Kana rasoolul-lahi sallal-lahu ‘alayhi wasallam yu‘awwithul-Hasana wal-Husayna radiyal-lahu ‘anhuma: (O‘eethukuma bikalimatil-lahit-tammah, min kulli shaytanin wahammah, wamin kulli ‘aynin lammah)

**translation** — Removed stray ')'

- **Before:** Ibn ‘Abbas related that the Messenger of Allah used to commend Al-Hasan and Al-Husayn to Allah’s protection, saying: I commend you two to the protection of Allah’s perfect words from every devil, vermin, and every evil eye.)
- **After:** Ibn ‘Abbas related that the Messenger of Allah used to commend Al-Hasan and Al-Husayn to Allah’s protection, saying: I commend you two to the protection of Allah’s perfect words from every devil, vermin, and every evil eye.

### #170 — Invocations for visiting the sick

**transliteration** — ' hamza marker -> hyphen (avoids confusion with ‘ for ʿayn)

- **Before:** La ba'sa tahoorun in shaal-lah
- **After:** La ba-sa tahoorun in shaal-lah

**translation** — '.' used where ')' was meant

- **Before:** Never mind, may it (the sickness. be a purification, if Allah wills.
- **After:** Never mind, may it (the sickness) be a purification, if Allah wills.

### #171 — Invocations for visiting the sick

**transliteration** — Removed '(7times' (count belongs in translation/repeatCount); hamza hyphen 'As-alu' as in 'as-aluka'

- **Before:** Asalul-lahal-‘atheem rabbal-‘arshil-‘atheem an yashfeek (7times
- **After:** As-alul-lahal-‘atheem rabbal-‘arshil-‘atheem an yashfeek

**translation** — Stray quote, '.' used where ')' was meant, '7times' spacing

- **Before:** I ask Allah The Supreme, Lord of the magnificent throne to cure you’.(7times) (he (the sick person. will be cured.)
- **After:** I ask Allah The Supreme, Lord of the magnificent throne to cure you. (seven times) (he (the sick person) will be cured.)

### #172 — The reward for visiting the sick

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Qaala alnnabiyyu sla Allah 'lyh wslm…')

- **Before:** Qaala alnnabiyyu sla Allah 'lyh wslm: ((iidhaa 'aada alrrajulu akhaahu almuslima mashaa fi khiraafahi aljannahi hattaa yajlisa, faiidhaa jalasa ghamarathu alrrahmahu, faiin kaana ghudwahan sallaa 'alayhi sab'uwna alfa malakin hattaa yumsiya, waiin kaana masaa'an sallaa 'alayhi sab'uwna alfa malakin hattaa yusbiha
- **After:** Qalan-nabiyyu sallal-lahu ‘alayhi wasallam: (Itha ‘adar-rajulu akhahul-muslima masha fee khirafatil-jannati hatta yajlis, fa-itha jalasa ghamarat-hur-rahmah, fa-in kana ghudwatan salla ‘alayhi sab‘oona alfa malakin hatta yumsee, wa-in kana masa-an salla ‘alayhi sab‘oona alfa malakin hatta yusbih)

**translation** — Typo 'angles' -> 'angels' (x2); closed the unclosed quotation

- **Before:** Ali Ibn Abee Talib related that he heard the Messenger of Allah say: ‘If a man calls on his sick Muslim brother, it is as if he walks reaping the fruits of Paradise until he sits, and when he sits he is showered in mercy, and if this was in the morning, seventy thousand angles send prayers upon him until the evening, and if this was in the evening, seventy thousand angles send prayers upon him until the morning.
- **After:** Ali Ibn Abee Talib related that he heard the Messenger of Allah say: ‘If a man calls on his sick Muslim brother, it is as if he walks reaping the fruits of Paradise until he sits, and when he sits he is showered in mercy, and if this was in the morning, seventy thousand angels send prayers upon him until the evening, and if this was in the evening, seventy thousand angels send prayers upon him until the morning.’

### #173 — Invocations of the terminal ill

**translation** — Removed unclosed opening quote; added full stop

- **Before:** ‘O Allaah, forgive me, have mercy upon me and unite me with the highest companions
- **After:** O Allaah, forgive me, have mercy upon me and unite me with the highest companions.

### #174 — Invocations of the terminal ill

**transliteration** — English narration replaced with the transliteration of the Arabic's own narration; 'lasakarat' -> 'sakarat' to match the Arabic (إن للموت سكرات, no لـ)

- **Before:** 'Aa'ishah (radhi-yAllaahu 'anhaa) related that The Prophet (sal-Allaahu 'alayhe wa sallam) during his illness in which he passed away would dip his hands in water and then he would wipe his face and say: La ilaha illal-lah, inna lilmawti lasakarat
- **After:** Ja‘alan-nabiyyu sallal-lahu ‘alayhi wasallam ‘inda mawtihi yudkhilu yadayhi fil-ma-i fayamsahu bihima wajhah, wayaqool: La ilaha illal-lah, inna lilmawti sakarat

**translation** — Leftover ' for ʿayn -> ‘ ('Aa'ishah, 'anhaa, 'alayhe); 'The Prophet' -> 'the Prophet' mid-sentence

- **Before:** 'Aa'ishah (radhi-yAllaahu 'anhaa) related that The Prophet (sal-Allaahu 'alayhe wa sallam) [during his illness in which he passed away] would dip his hands in water and then he would wipe his face and say: ‘None has the right to be worshipped except Allaah, death does indeed contain agony.’
- **After:** ‘Aa'ishah (radhi-yAllaahu ‘anhaa) related that the Prophet (sal-Allaahu ‘alayhe wa sallam) [during his illness in which he passed away] would dip his hands in water and then he would wipe his face and say: ‘None has the right to be worshipped except Allaah, death does indeed contain agony.’

### #175 — Invocations of the terminal ill

**transliteration** — A whole phrase was missing: the Arabic has both لا إله إلا الله وحده and لا إله إلا الله وحده لا شريك له (the translation already had both)

- **Before:** La ilaha illal-lah, wallahu akbar, la ilaha illal-lahu wahdah, la shareeka lah, la ilaha illal-lahu lahul-mulku walahul-hamd, la ilaha illal-lah, wala hawla wala quwwata illa billah
- **After:** La ilaha illal-lah, wallahu akbar, la ilaha illal-lahu wahdah, la ilaha illal-lahu wahdahu la shareeka lah, la ilaha illal-lahu lahul-mulku walahul-hamd, la ilaha illal-lah, wala hawla wala quwwata illa billah

### #176 — What to encourage the dying person to say

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (English 'i.e. those around the sick should…'); the Arabic is the hadith من كان آخر كلامه…

- **Before:** i.e. those around the sick should instruct and encourage him to say the shahadah. (He whose last words are: (La ilaha illal-lah.) will enter Paradise
- **After:** Man kana akhiru kalamihi la ilaha illal-lah dakhalal-jannah

**translation** — '.' in mid-sentence made the quote read as two broken sentences

- **Before:** i.e. those around the sick should instruct and encourage him to say the shahadah. (He whose last words are: None has the right to be worshipped except Allah. will enter Paradise.)
- **After:** i.e. those around the sick should instruct and encourage him to say the shahadah. (He whose last words are: None has the right to be worshipped except Allah, will enter Paradise.)

### #177 — Invocation for when tragedy strikes

**transliteration** — Broken '/- ' hamza marker

- **Before:** Inna lillahi wa-inna ilayhi raji‘oon, allahumma/- jurnee fee museebatee wakhluf lee khayran minha
- **After:** Inna lillahi wa-inna ilayhi raji‘oon, allahumma-jurnee fee museebatee wakhluf lee khayran minha

### #178 — Invocation for closing the eyes of the dead

**transliteration** — English '-name the dead-' replaced by the Arabic's own placeholder لفلان (lifulan)

- **Before:** Allahummagh-fir li-name the dead- warfa‘ darajatahu fil-mahdiyyeen, wakhlufhu fee ‘aqibihi fil-ghabireen, waghfir lana walahu ya rabbal-‘alameen wafsah lahu fee qabrih, wanawwir lahu feeh
- **After:** Allahummagh-fir lifulan, warfa‘ darajatahu fil-mahdiyyeen, wakhlufhu fee ‘aqibihi fil-ghabireen, waghfir lana walahu ya rabbal-‘alameen, wafsah lahu fee qabrih, wanawwir lahu feeh

**translation** — '.' used where ')' was meant

- **Before:** O Allah, forgive -here the name of the deceased is mentioned- and raise his rank among the rightly guided, and be a successor to whom he has left behind, and forgive us and him O Lord of the worlds. Make spacious his grave and illuminate it for him. (A successor: one who succeeds another due to the latter’s absence or death. This is the correct meaning of the word khaleefah; thus, it is incorrect to believe that Adam is the khaleefah (vicegerent, as is commonly translated. of Allah on earth because Allah is never absent, and will never die. This supplication proves the correct understanding of this term and shows that Allah succeeds us and guards whom we leave behind when we die or are absent (also refer to supplication #198).)
- **After:** O Allah, forgive -here the name of the deceased is mentioned- and raise his rank among the rightly guided, and be a successor to whom he has left behind, and forgive us and him O Lord of the worlds. Make spacious his grave and illuminate it for him. (A successor: one who succeeds another due to the latter’s absence or death. This is the correct meaning of the word khaleefah; thus, it is incorrect to believe that Adam is the khaleefah (vicegerent, as is commonly translated) of Allah on earth because Allah is never absent, and will never die. This supplication proves the correct understanding of this term and shows that Allah succeeds us and guards whom we leave behind when we die or are absent (also refer to supplication #198).)

### #181 — Invocations for the dead in the Funeral prayer

**transliteration** — English '-name the dead-' replaced by the Arabic's own placeholder فلان بن فلان; '/' hamza marker -> hyphen

- **Before:** Allahumma inna -name the dead- fee thimmatik, wahabli jiwarik, faqihi min fitnatil-qabr wa‘athabin-nar, wa-anta ahlul-wafa/, walhaq, faghfir lahu warhamh, innaka antal-ghafoorur-raheem
- **After:** Allahumma inna fulanabna fulanin fee thimmatik, wahabli jiwarik, faqihi min fitnatil-qabr wa‘athabin-nar, wa-anta ahlul-wafa-i walhaq, faghfir lahu warhamh, innaka antal-ghafoorur-raheem

### #182 — Invocations for the dead in the Funeral prayer

**transliteration** — Hamza marked with hyphen

- **Before:** Allahumma ‘abduka wabnu amatik, ihtaja ila rahmatik, wa-anta ghaniyyun ‘an ‘athabih, in kana muhsinan fazid fee hasanatih, wa-in kana museean fatajawaz ‘anh
- **After:** Allahumma ‘abduka wabnu amatik, ihtaja ila rahmatik, wa-anta ghaniyyun ‘an ‘athabih, in kana muhsinan fazid fee hasanatih, wa-in kana musee-an fatajawaz ‘anh

### #183 — Invocations for a child in the Funeral prayer

**transliteration** — Removed English '.) or say: (' and stray parentheses; normalised the half that used ' for ʿayn/hamza ('Allaahumma 'a'ith-hu…', 'wa 'abdilhu daaran…') to the dataset style

- **Before:** Allaahumma 'a'ith-hu min 'athaabil-qabri.) or say: (Allahummaj-‘alhu faratan, wathukhran liwalidayh, washafee‘an mujaban. Allahumma thaqqil bihi mawazeenahuma wa-a‘thim bihi ojoorahuma, wa-alhiqhu bisalihil-mu'mineen, waj‘alhu fee kafalati Ibraheem, waqihi birahmatika ‘athabal-jaheem, wa 'abdilhu daaran khayran min daarihi, wa 'ahlan khayran min 'ahlihi, Allaahum-maghfir li'aslaafinaa, wa afraatinaa wa man sabaqanaa bil'eemaan
- **After:** Allahumma a‘ith-hu min ‘athabil-qabr. Allahummaj-‘alhu faratan wathukhran liwalidayh, washafee‘an mujaban. Allahumma thaqqil bihi mawazeenahuma wa-a‘thim bihi ojoorahuma, wa-alhiqhu bisalihil-mu-mineen, waj‘alhu fee kafalati Ibraheem, waqihi birahmatika ‘athabal-jaheem, wa-abdilhu daran khayran min darih, wa-ahlan khayran min ahlih, allahummagh-fir li-aslafina wa-afratina waman sabaqana bil-eeman

### #184 — Invocations for a child in the Funeral prayer

**title** — Missing space after comma

- **Before:** O Allah, make him for us a precursor,a...
- **After:** O Allah, make him for us a precursor, a...

**translation** — Missing space after comma; added full stop

- **Before:** O Allah, make him for us a precursor,a forerunner and a cause of reward
- **After:** O Allah, make him for us a precursor, a forerunner and a cause of reward.

### #185 — Invocation for the bereaved

**transliteration** — Added 'faltasbir waltahtasib', which is in the Arabic and which the translation's note refers to (second supplication left - see Needs your decision)

- **Before:** Inna lillahi ma akhath, walahu ma a‘ta, wakullu shayin ‘indahu bi-ajalin musamma
- **After:** Inna lillahi ma akhath, walahu ma a‘ta, wakullu shay-in ‘indahu bi-ajalin musamma… faltasbir waltahtasib

**translation** — Broken nested parenthesis ('.' where ')' was meant)

- **Before:** Verily to Allah, belongs what He took and to Him belongs what He gave, and everything with Him has an appointed time…and then he ordered for her to be patient and hope for Allah’s reward. (The words (faltasbir waltahtasib. are commands in the feminine 3rd person form, so they will need to be changed in respect to whom is being addressed.)
- **After:** Verily to Allah, belongs what He took and to Him belongs what He gave, and everything with Him has an appointed time…and then he ordered for her to be patient and hope for Allah’s reward. (The words faltasbir waltahtasib are commands in the feminine 3rd person form, so they will need to be changed in respect to whom is being addressed.)

### #187 — Invocation to be recited after burying the dead

**transliteration** — Normalised spelling; typo 'thabbithu' -> 'thabbit-hu' (ثبِّتْهُ)

- **Before:** Allaahum-maghfir lahu Allaahumma thabbithu
- **After:** Allahummagh-fir lahu, allahumma thabbit-hu

**translation** — Added full stop

- **Before:** O Allah, forgive him. O Allah, strengthen him
- **After:** O Allah, forgive him. O Allah, strengthen him.

### #188 — Invocation for visiting the graves

**transliteration** — '/' hamza marker -> hyphen; Arabic is أسألُ (as-alu, 'I ask'), not نسأل ('we ask') - translation left, see Needs your decision

- **Before:** Assalamu ‘alaykum ahlad-diyari minal-mu/mineena walmuslimeen, wa-inna in shaal-lahu bikum lahiqoon, nas-alul-laha lana walakumul-‘afiyah
- **After:** Assalamu ‘alaykum ahlad-diyari minal-mu-mineena walmuslimeen, wa-inna in shaal-lahu bikum lahiqoon, as-alul-laha lana walakumul-‘afiyah

### #189 — Invocations for when the wind blows

**title** — 'it’s' -> 'its' to match the fixed translation

- **Before:** O Allah, I ask You for it’s goodness...
- **After:** O Allah, I ask You for its goodness...

**translation** — 'it’s' -> 'its'

- **Before:** O Allah, I ask You for it’s goodness and I take refuge with You from it’s evil.
- **After:** O Allah, I ask You for its goodness and I take refuge with You from its evil.

### #190 — Invocations for when the wind blows

**title** — 'it’s' -> 'its' to match the fixed translation

- **Before:** O Allah, I ask You for it’s goodness...
- **After:** O Allah, I ask You for its goodness...

**translation** — 'it’s' -> 'its'

- **Before:** O Allah, I ask You for it’s goodness, the good within it, and the good it was sent with, and I take refuge with You from it’s evil, the evil within it, and from the evil it was sent with.
- **After:** O Allah, I ask You for its goodness, the good within it, and the good it was sent with, and I take refuge with You from its evil, the evil within it, and from the evil it was sent with.

### #191 — Invocation for when it thunder

**translation** — '.' used where ')' was meant; typo 'angles' -> 'angels'

- **Before:** How perfect He is, (The One. Whom the thunder declares His perfection with His praise, as do the angles out of fear of Him.
- **After:** How perfect He is, (The One) Whom the thunder declares His perfection with His praise, as do the angels out of fear of Him.

### #192 — Some invocations for rain

**transliteration** — Doubled consonant (ضارٍّ)

- **Before:** Allahummas-qina ghaythan mugheethan maree-an muree‘an, nafi‘an, ghayra dar, ‘ajilan ghayra ajil
- **After:** Allahummas-qina ghaythan mugheethan maree-an muree‘an, nafi‘an, ghayra darr, ‘ajilan ghayra ajil

### #196 — Supplication after it rains

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Mutirna bifadlil-lahi warahmatih.
- **After:** We have been given rain by the grace...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Mutirnaa bifadli allhi…'); the old title held this form

- **Before:** Mutirnaa bifadli allhi warahmatihi
- **After:** Mutirna bifadlil-lahi warahmatih

### #197 — Invocation for the withholding of the rain

**translation** — '.' used where ')' was meant

- **Before:** O Allah, let the rain fall around us and not upon us, O Allah, (let it fall. on the pastures, hills, valleys and the roots of trees.
- **After:** O Allah, let the rain fall around us and not upon us, O Allah, (let it fall) on the pastures, hills, valleys and the roots of trees.

### #198 — Invocation for sighting the new moon

**transliteration** — Typo 'tawfeeiqi'; added the missing 'rabbana' (Arabic: لما تحب ربنا وترضى)

- **Before:** Allahu akbar, allahumma ahillahu ‘alayna bil-amni wal-eeman, wassalamati wal-islam, wattawfeeiqi lima tuhibbu watarda, rabbuna warabbukal-lah
- **After:** Allahu akbar, allahumma ahillahu ‘alayna bil-amni wal-eeman, wassalamati wal-islam, wattawfeeqi lima tuhibbu rabbana watarda, rabbuna warabbukal-lah

### #200 — Invocations for breaking the fast

**transliteration** — Typo 'inne' -> 'innee'; Hamza/case ending (شيءٍ) as written elsewhere ('shay-in')

- **Before:** Allahumma inne as-aluka birahmatikal-latee wasi‘at kulla shay, an taghfira lee
- **After:** Allahumma innee as-aluka birahmatikal-latee wasi‘at kulla shay-in, an taghfira lee

### #201 — Invocations before eating

**title** — Title was the whole (old) translation including transliteration; shortened to an excerpt

- **Before:** When you are about to eat, you should say: (Bismil-lah.)and if you forget to say it before starting, then you should say (when you remember): Bismil-lahi fee awwalihi wa-akhirih.
- **After:** When you are about to eat, you should say: Bismil-lah...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** iidhaa akala ahadukum ta'aamaan falyaqul bismi alllahi, faiin nasiya fi awwalihi falyaqul bsmi alllahi fi awwalihi waakhirihi
- **After:** Itha akala ahadukum ta‘aman falyaqul: bismil-lah, fa-in nasiya fee awwalihi falyaqul: bismil-lahi fee awwalihi wa-akhirih

### #202 — Invocations before eating

**title** — Removed unmatched '(' and stray comma

- **Before:** Whomever Allah feeds, should say: (O Allah, bless it...
- **After:** Whomever Allah feeds should say: O Allah, bless it...

**transliteration** — English narration ('Whomever Allah feeds, should say: (…') replaced by the transliteration of the Arabic's own words (من أطعمه الله الطعام فليقل…); supplications reuse the existing transliteration

- **Before:** Whomever Allah feeds, should say: (Allahumma barik lana feehi wa-at‘imna khayran minh.) and whomever Allah gives milk to drink should say: (Allahumma barik lana feehi wazidna minh
- **After:** Man at‘amahul-lahut-ta‘ama falyaqul: Allahumma barik lana feehi wa-at‘imna khayran minh, waman saqahul-lahu labanan falyaqul: Allahumma barik lana feehi wazidna minh

### #207 — Invocation for a family who invites you to break your fast with them

**translation** — Typo 'angles' -> 'angels'

- **Before:** May the fasting break their fast in your home, and may the dutiful and pious eat your food, and may the angles send prayers upon you.
- **After:** May the fasting break their fast in your home, and may the dutiful and pious eat your food, and may the angels send prayers upon you.

### #208 — Invocation for someone who offers you food when you are fasting, which you decline

**title** — Title was the whole translation and repeated the 'not invited' error; shortened to an excerpt of the fixed translation

- **Before:** If you are not invited (to a meal) then answer. If you happen to be fasting, then supplicate (for those present) and if you are not fasting, then eat.
- **After:** If you are invited (to a meal), then answer...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** iidhaa du'iya ahadukum falyujib, faiin kaana saaiimaan falyusalli, waiin kaana muftiraan falyat'am)) , wama'naa falyusalli ay falyad'u
- **After:** Itha du‘iya ahadukum falyujib, fa-in kana sa-iman falyusalli, wa-in kana muftiran falyat‘am. Wama‘na falyusalli ay falyad‘u

**translation** — Mistranslation: 'If you are not invited' -> 'If you are invited' (Arabic: إذا دُعِيَ أحدكم فليجب, 'if one of you is invited, let him accept')

- **Before:** If you are not invited (to a meal), then answer. If you happen to be fasting, then supplicate (for those present), and if you are not fasting, then eat.
- **After:** If you are invited (to a meal), then answer. If you happen to be fasting, then supplicate (for those present), and if you are not fasting, then eat.

### #209 — What to say when you are fasting and someone is rude to you

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Innee sa-im, innee sa-im.
- **After:** I am fasting, I am fasting

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held this form)

- **Before:** Iinniy saaiimun, iinniy saaiimun
- **After:** Innee sa-im, innee sa-im

### #211 — Invocation for sneezing

**title** — Removed unmatched '(' from title

- **Before:** When one of you sneezes he should say: (All...
- **After:** When one of you sneezes he should say: All...

**transliteration** — English narration replaced by the transliteration of the Arabic's own wording (إذا عطس أحدكم فليقل…); the formulas reuse the existing transliteration

- **Before:** When one of you sneezes he should say: (Alhamdu lillah.) and his brother or companion should say to him: (Yarhamukal-lah.) and he (i.e. the one who sneezed) replies back to him: (Yahdeekumul-lahu wayuslihu balakum
- **After:** Itha ‘atasa ahadukum falyaqulil-hamdu lillah, walyaqul lahu akhoohu aw sahibuh: yarhamukal-lah, fa-itha qala lahu: yarhamukal-lah, falyaqul: yahdeekumul-lahu wayuslihu balakum

### #212 — What to say to the disbeliever if he sneezes and praises Allah

**title** — Title held a transliteration (missing the word Allah); replaced with the translation like other entries

- **Before:** Yahdeekum wayuslihu balakum.
- **After:** May Allah guide you and rectify your condition

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** yahdiykumu alllahu wayuslihu baalakum
- **After:** Yahdeekumul-lahu wayuslihu balakum

### #214 — The groom’s supplication on the wedding night or when buying an animal

**transliteration** — English narration replaced by the transliteration of the Arabic's own wording (إذا تزوج أحدكم امرأة…); the supplication reuses the existing transliteration; the camel clause was cut off mid-sentence

- **Before:** when you marry a woman or buy a maidservant, you should say: (Allahumma innee as-aluka khayraha wakhayra ma jabaltaha ‘alayh, wa-a‘oothu bika min sharriha washarri ma jabaltaha ‘alayh.)(and if you buy a camel, then you should take hold of it’s hump and say
- **After:** Itha tazawwaja ahadukumum-ra-atan, aw itha-shtara khadiman falyaqul: Allahumma innee as-aluka khayraha wakhayra ma jabaltaha ‘alayh, wa-a‘oothu bika min sharriha washarri ma jabaltaha ‘alayh. Wa-itha-shtara ba‘eeran falya-khuth bithirwati sanamihi walyaqul mithla thalik

**translation** — Removed stray ')'; capitalised 'You' (refers to Allah); 'it’s' -> 'its'

- **Before:** When you marry a woman or buy a maidservant, you should say: O Allah, I ask You for the goodness within her and the goodness that you have made her inclined towards, and I take refuge with You from the evil within her and the evil that you have made her inclined towards.) (and if you buy a camel, then you should take hold of it’s hump and say likewise.)
- **After:** When you marry a woman or buy a maidservant, you should say: O Allah, I ask You for the goodness within her and the goodness that You have made her inclined towards, and I take refuge with You from the evil within her and the evil that You have made her inclined towards. (And if you buy a camel, then you should take hold of its hump and say likewise.)

### #215 — Invocation to be recited before intercourse

**translation** — Capitalised 'You' (refers to Allah)

- **Before:** In the name of Allah. O Allah, keep the devil away from us and keep the devil away from what you have blessed us with.
- **After:** In the name of Allah. O Allah, keep the devil away from us and keep the devil away from what You have blessed us with.

### #216 — Invocation for anger

**transliteration** — Capitalised first letter

- **Before:** a‘oothu billahi minash-shaytanir-rajeem
- **After:** A‘oothu billahi minash-shaytanir-rajeem

### #218 — What to say while sitting in an assembly

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration (عن ابن عمر…); the supplication reuses the existing transliteration

- **Before:** Ibn ‘Umar said: It would be counted that the Messenger of Allah would say at any one sitting before getting up: (Rabbigh-fir lee watub ‘alay, innaka antat-tawwabul-ghafoor
- **After:** ‘An Ibni ‘Umara radiyal-lahu ‘anhu qal: kana yu‘addu lirasoolil-lahi sallal-lahu ‘alayhi wasallam fil-majlisil-wahidi mi-atu marratin min qabli an yaqoom: (Rabbigh-fir lee watub ‘alayy, innaka antat-tawwabul-ghafoor)

**translation** — Removed stray ')'; '.' between the two Names -> ','

- **Before:** Ibn ‘Umar said: It would be counted that the Messenger of Allah would say one hundred times at any one sitting before getting up: O my Lord, forgive me and turn towards me (to accept my repentance). Verily You are The Oft-Returning. The Oft-Forgiving.)
- **After:** Ibn ‘Umar said: It would be counted that the Messenger of Allah would say one hundred times at any one sitting before getting up: O my Lord, forgive me and turn towards me (to accept my repentance). Verily You are The Oft-Returning, The Oft-Forgiving.

### #219 — The Expiation of Assembly - Kaffaratul-Majlis

**translation** — Lowercase mid-sentence

- **Before:** How perfect You are O Allah, and I praise You. I bear witness that None has the right to be worshipped except You. I seek Your forgiveness and turn to You in repentance.
- **After:** How perfect You are O Allah, and I praise You. I bear witness that none has the right to be worshipped except You. I seek Your forgiveness and turn to You in repentance.

### #220 — Invocation for someone who says: May Allah forgive you

**title** — Title was copied from #221; matched to the fixed translation

- **Before:** If someone does you a favour and you say: (Jazakal-lahu khayran.) then you have indeed excelled in praising him.
- **After:** And you

**transliteration** — Transliteration ('Jazaaka Allah khayraan') was copied from #221 and does not match this entry's Arabic ولك ('And you')

- **Before:** Jazaaka Allah khayraan
- **After:** Walak

**translation** — Translation was a copy of #221 (about 'Jazakal-lahu khayran') and does not translate this entry's Arabic ولك, the reply to 'May Allah forgive you' (category title)

- **Before:** If someone does you a favour and you say: May Allah reward you with goodness. then you have indeed excelled in praising him.
- **After:** And you.

### #221 — Invocation for someone who does good to you

**title** — Title was the whole sentence with an embedded transliteration; shortened to an excerpt

- **Before:** If someone does you a favour and you say: (Jazakal-lahu khayran.) then you have indeed excelled in praising him.
- **After:** If someone does you a favour and you say...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Jazaaka Allah khayraan'; the old title held the proper form)

- **Before:** Jazaaka Allah khayraan
- **After:** Jazakal-lahu khayran

**translation** — '.' in mid-sentence -> ','

- **Before:** If someone does you a favour and you say: May Allah reward you with goodness. then you have indeed excelled in praising him.
- **After:** If someone does you a favour and you say: May Allah reward you with goodness, then you have indeed excelled in praising him.

### #222 — Invocation for Allah's protection from the False Messiah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** man hafiza 'ashra ayaatin min awwali suwrahi alkahfi 'usima mina alddajjaali)) , waalasti'aadhahu bialllahi min fitnatihi 'aqiba alttashahhudi alakhiyri min kulli salahin
- **After:** Man hafitha ‘ashra ayatin min awwali sooratil-kahfi ‘usima minad-dajjal, wal-isti‘athatu billahi min fitnatihi ‘aqibat-tashahhudil-akheeri min kulli salah

**translation** — Typo 'folow'; flattened nested parentheses at the end and added space between notes

- **Before:** Dajjal: among the great signs of the last hour and the greatest trials to befall mankind, which every Prophet has warned about. Most of mankind will folow him. He will appear from Asbahan, Iran at the time when Muslims will conquer Constantinople. He will be given special powers and will make the truth seem false and vice versa. He will claim to be righteous and then he will claim prophet-hood and finally, divinity. From his features is that he will be blind in his right eye which is a definite proof that contradicts his claim to be Allah as it is a sign of imperfection. The word Kafir will be written between his eyes which every believer, literate or illiterate will recognise. (Whoever memorises the first ten verses of soorat Al-Kahf will be protected from Dajjal.)(One should also seek refuge with Allah from the tribulations of the Dajjal after the last tashahhud in prayer. (Refer to supplications #55 & #56))
- **After:** Dajjal: among the great signs of the last hour and the greatest trials to befall mankind, which every Prophet has warned about. Most of mankind will follow him. He will appear from Asbahan, Iran at the time when Muslims will conquer Constantinople. He will be given special powers and will make the truth seem false and vice versa. He will claim to be righteous and then he will claim prophet-hood and finally, divinity. From his features is that he will be blind in his right eye which is a definite proof that contradicts his claim to be Allah as it is a sign of imperfection. The word Kafir will be written between his eyes which every believer, literate or illiterate will recognise. (Whoever memorises the first ten verses of soorat Al-Kahf will be protected from Dajjal.) (One should also seek refuge with Allah from the tribulations of the Dajjal after the last tashahhud in prayer. Refer to supplications #55 & #56.)

### #223 — Invocation for someone who tells you I love you for the sake of Allah

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Ahabbakal-lathee ahbabtanee lah.
- **After:** May He, for whom you have loved me, love you

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held this form)

- **Before:** Ahabbaka alladhiy ahbabtaniy lahu
- **After:** Ahabbakal-lathee ahbabtanee lah

### #224 — Invocation for someone who offers you a share of his wealth

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Barakal-lahu laka fee ahlika wamalik.
- **After:** May Allah bless for you, your family and wealth

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held this form)

- **Before:** Baaraka Allah laka fy ahlika wamalika
- **After:** Barakal-lahu laka fee ahlika wamalik

### #225 — Invocation (upon receipt of the loan) for someone who lends you money

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Barakal-lahu laka fee ahlika wamalik, innama jaza-os-salafil-hamdu wal-ada'.
- **After:** May Allah bless for you, your family and wealth...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Baaraka Allah laka fy ahlika wamalik, iinnamaa jazaa'u alssalafi alhamdu waladaa'u
- **After:** Barakal-lahu laka fee ahlika wamalik, innama jaza-us-salafil-hamdu wal-ada-u

### #226 — Invocation for fear of Shirk

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (the shirk definition belongs to the translation only)

- **Before:** shirk: to associate others with Allah in those things which are specific to Him. This can occur in belief, e.g. to believe that other than Allah has the power to benefit or harm, speech, e.g. to swear by other than Allah and action, e.g. to bow or prostrate to other than Allah.)(Allahumma innee a‘oothu bika an oshrika bika wa-ana a‘lam, wa-astaghfiruka lima la a‘lam
- **After:** Allahumma innee a‘oothu bika an oshrika bika wa-ana a‘lam, wa-astaghfiruka lima la a‘lam

### #227 — Invocation for someone who tells you: May Allah bless you

**title** — Added missing ‘ (ʿayn) to 'Aaishah'

- **Before:** Aaishah reported that the Messenger of Allah was...
- **After:** ‘Aaishah reported that the Messenger of Allah was...

**transliteration** — Field held English narration only; the Arabic is just وفيك بارك الله

- **Before:** Aaishah reported that the Messenger of Allah was given a sheep and he ordered for it’s distribution. When the servant would come back (from distributing it), ‘Aishah would ask:
- **After:** Wafeeka barakal-lah

**translation** — Added missing ‘ to 'Aaishah' and unified the spelling (was 'Aaishah'/'‘Aishah'); 'it’s' -> 'its'; removed stray ')'

- **Before:** Aaishah reported that the Messenger of Allah was given a sheep and he ordered for it’s distribution. When the servant would come back (from distributing it), ‘Aishah would ask: ‘What did they say?’, he replied: They would supplicate: May Allah bless you all. ‘Aishah would then say: and may Allah bless them.) (we return their supplication in a similar way and our reward remains with us.)
- **After:** ‘Aaishah reported that the Messenger of Allah was given a sheep and he ordered for its distribution. When the servant would come back (from distributing it), ‘Aaishah would ask: ‘What did they say?’, he replied: They would supplicate: May Allah bless you all. ‘Aaishah would then say: And may Allah bless them. (We return their supplication in a similar way and our reward remains with us.)

### #228 — Invocation against evil portent

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (the explanation belongs to the translation only)

- **Before:** This supplication is used whenever one initially thinks a casual event or occurrence to foretell good or evil, using it as a basis to determine which action he should undertake, but he then denounces such a link, relies on Allah and then says this supplication as an expiation for this act, since it falls under the category of shirk.)(Allahumma la tayra illa tayruk, wala khayra illa khayruk, wala ilaha ghayruk
- **After:** Allahumma la tayra illa tayruk, wala khayra illa khayruk, wala ilaha ghayruk

### #229 — Invocation for riding in a vehicle or on an animal

**transliteration** — Hyphen convention 'wainna' -> 'wa-inna', 'fainnahu' -> 'fa-innahu'

- **Before:** Bismil-lah, walhamdu lillah, subhanal-lathee sakhkhara lana hatha wama kunna lahu muqrineen, wainna ila rabbina lamunqaliboon, alhamdu lillah, alhamdu lillah, alhamdu lillah, Allahu akbar, Allahu akbar, Allahu akbar, subhanakal-lahumma innee thalamtu nafsee faghfir lee fainnahu la yaghfiruth-thunooba illa ant
- **After:** Bismil-lah, walhamdu lillah, subhanal-lathee sakhkhara lana hatha wama kunna lahu muqrineen, wa-inna ila rabbina lamunqaliboon, alhamdu lillah, alhamdu lillah, alhamdu lillah, Allahu akbar, Allahu akbar, Allahu akbar, subhanakal-lahumma innee thalamtu nafsee faghfir lee fa-innahu la yaghfiruth-thunooba illa ant

**translation** — '.' used where ')' was meant

- **Before:** In the name of Allah and all praise is for Allah. How perfect He is, the One Who has placed this (transport. at our service and we ourselves would not have been capable of that, and to our Lord is our final destiny. All praise is for Allah, All praise is for Allah, All praise is for Allah, Allah is the greatest, Allah is the greatest, Allah is the greatest. How perfect You are, O Allah, verily I have wronged my soul, so forgive me, for surely none can forgive sins except You.
- **After:** In the name of Allah and all praise is for Allah. How perfect He is, the One Who has placed this (transport) at our service and we ourselves would not have been capable of that, and to our Lord is our final destiny. All praise is for Allah, All praise is for Allah, All praise is for Allah, Allah is the greatest, Allah is the greatest, Allah is the greatest. How perfect You are, O Allah, verily I have wronged my soul, so forgive me, for surely none can forgive sins except You.

### #230 — Invocation for traveling

**transliteration** — English '(upon returning the same supplication is recited with the following addition: (' replaced by the transliteration of the Arabic's own words (وإذا رجع قالهن وزاد فيهن)

- **Before:** Allahu akbar, Allahu akbar, Allahu akbar, subhanal-lathee sakhkhara lana hatha wama kunna lahu muqrineen, wa-inna ila rabbina lamunqaliboon, allahumma inna nas-aluka fee safarina hatha albirra wattaqwa, waminal-‘amali ma tarda, allahumma hawwin ‘alayna safarana hatha, watwi ‘anna bu‘dah, allahumma antas-sahibu fis-safar, walkhaleefatu fil-ahl, allahumma innee a‘oothu bika min wa‘tha-is-safar, waka-abatil-manthar, wasoo-il-munqalabi fil-mali wal-ahl.)(upon returning the same supplication is recited with the following addition: (Ayiboona, ta-iboona, ‘abidoona, lirabbina hamidoon
- **After:** Allahu akbar, Allahu akbar, Allahu akbar, subhanal-lathee sakhkhara lana hatha wama kunna lahu muqrineen, wa-inna ila rabbina lamunqaliboon, allahumma inna nas-aluka fee safarina hatha albirra wattaqwa, waminal-‘amali ma tarda, allahumma hawwin ‘alayna safarana hatha, watwi ‘anna bu‘dah, allahumma antas-sahibu fis-safar, walkhaleefatu fil-ahl, allahumma innee a‘oothu bika min wa‘tha-is-safar, waka-abatil-manthar, wasoo-il-munqalabi fil-mali wal-ahl. Wa-itha raja‘a qalahunna wazada feehinn: Ayiboona, ta-iboona, ‘abidoona, lirabbina hamidoon

**translation** — '.' used where ')' was meant (x2); 'it’s' -> 'its'; removed doubled closing parenthesis; spaces between notes

- **Before:** Allah is the greatest, Allah is the greatest, Allah is the greatest, How perfect He is, The One Who has placed this (transport. at our service, and we ourselves would not have been capable of that, and to our Lord is our final destiny. O Allah, we ask You for birr and taqwa in this journey of ours, and we ask You for deeds which please You. O Allah, facilitate our journey and let us cover it’s distance quickly. O Allah, You are The Companion on the journey and The Successor over the family, O Allah, I take refuge with You from the difficulties of travel, from having a change of hearts and being in a bad predicament, and I take refuge in You from an ill fated outcome with wealth and family. (birr and taqwa: two comprehensive terms which individually, refer to all good actions and obedience i.e. performing the commanded actions and avoiding the prohibited actions. When combined together, birr refers to doing those actions which have been commanded and taqwa refers to avoiding those actions which have been prohibited.)(A successor: one who succeeds another due to the latter’s absence or death. This is the correct meaning of the word khaleefah; thus, it is incorrect to believe that Adam is the khaleefah (vicegerent, as is commonly translated. of Allah on earth because Allah is never absent, and will never die. This supplication proves the correct understanding of this term and shows that Allah succeeds us and guards whom we leave behind when we die or are absent.)(upon returning the same supplication is recited with the following addition: We return, repent, worship and praise our Lord.))
- **After:** Allah is the greatest, Allah is the greatest, Allah is the greatest, How perfect He is, The One Who has placed this (transport) at our service, and we ourselves would not have been capable of that, and to our Lord is our final destiny. O Allah, we ask You for birr and taqwa in this journey of ours, and we ask You for deeds which please You. O Allah, facilitate our journey and let us cover its distance quickly. O Allah, You are The Companion on the journey and The Successor over the family, O Allah, I take refuge with You from the difficulties of travel, from having a change of hearts and being in a bad predicament, and I take refuge in You from an ill fated outcome with wealth and family. (birr and taqwa: two comprehensive terms which individually, refer to all good actions and obedience i.e. performing the commanded actions and avoiding the prohibited actions. When combined together, birr refers to doing those actions which have been commanded and taqwa refers to avoiding those actions which have been prohibited.) (A successor: one who succeeds another due to the latter’s absence or death. This is the correct meaning of the word khaleefah; thus, it is incorrect to believe that Adam is the khaleefah (vicegerent, as is commonly translated) of Allah on earth because Allah is never absent, and will never die. This supplication proves the correct understanding of this term and shows that Allah succeeds us and guards whom we leave behind when we die or are absent.) (Upon returning the same supplication is recited with the following addition: We return, repent, worship and praise our Lord.)

### #231 — Invocation for entering a town or city

**transliteration** — Typo 'ahlilha'

- **Before:** Allahumma rabbas-samawatis-sab‘i wama athlaln, warabbal-aradeenas-sab‘i wama aqlaln, warabbash-shayateeni wama adlaln, warabbar-riyahi wama tharayn, as-aluka khayra hathihil-qaryah, wakhayra ahlilha wakhayra ma feeha, wa-a‘oothu bika min sharriha washarri ahliha, washarri ma feeha
- **After:** Allahumma rabbas-samawatis-sab‘i wama athlaln, warabbal-aradeenas-sab‘i wama aqlaln, warabbash-shayateeni wama adlaln, warabbar-riyahi wama tharayn, as-aluka khayra hathihil-qaryah, wakhayra ahliha wakhayra ma feeha, wa-a‘oothu bika min sharriha washarri ahliha, washarri ma feeha

### #233 — Invocation for when your vehicle or mount begins to fail

**title** — Title held the transliteration ('Bismil-lah.'); replaced with the translation like other entries

- **Before:** Bismil-lah.
- **After:** In the name of Allah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Bismi allhi')

- **Before:** Bismi allhi
- **After:** Bismil-lah

### #236 — The resident's invocations for the traveler

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Zawwadakal-lahut-taqwa, waghafara thanbak, wayassara lakal-khayra haythuma kunt.
- **After:** May Allah endow you with taqwa, forgive your...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (the old title held this form)

- **Before:** Zawwadaka alllahu alttaqwaa, waghafaradhanbaka, wayassara laka alkhayra haythumaa kunta
- **After:** Zawwadakal-lahut-taqwa, waghafara thanbak, wayassara lakal-khayra haythuma kunt

### #237 — Glorifying and magnifying Allah on the journey

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Qaala jaabirun rdy Allah 'nh: ((kunnaa…')

- **Before:** Qaala jaabirun rdy Allah 'nh: ((kunnaa iidhaa sa'adnaa kabbarnaa, waiidhaa nazalnaa sabbahnaa
- **After:** Qala Jabirun radiyal-lahu ‘anh: (Kunna itha sa‘adna kabbarna, wa-itha nazalna sabbahna)

**translation** — Typo / stray apostrophe

- **Before:** Jabir said: Whenever we went up a hill we would say Allaahu 'Akber (Allah is the Most Great), and when we descended we would say Subhaanallaah (Glory is to Allah).
- **After:** Jabir said: Whenever we went up a hill we would say Allaahu Akbar (Allah is the Most Great), and when we descended we would say Subhaanallaah (Glory is to Allah).

### #239 — Invocation for a layover (stopping along the way) on the journey

**transliteration** — Capitalised first letter

- **Before:** a‘oothu bikalimatil-lahit-tammati min sharri ma khalaq
- **After:** A‘oothu bikalimatil-lahit-tammati min sharri ma khalaq

### #240 — What to say upon returning from a Journey

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration (يكبر على كل شرف ثلاث تكبيرات ثم يقول); the dhikr reuses the existing transliteration

- **Before:** Ibn ‘Umar reported that the Messenger of Allah on return from a battle or from performing the pilgrimage would say at every high point: (Allahu akbar, Allahu akbar, Allahu akbar.) and then he would say: (La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shay-in qadeer, ayiboona ta-iboon, ‘abidoon, lirabbina hamidoon, sadaqal-lahu wa‘dah, wanasara ‘abdah, wahazamal-ahzaba wahdah
- **After:** Yukabbiru ‘ala kulli sharafin thalatha takbeerat, thumma yaqool: La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shay-in qadeer, ayiboona, ta-iboona, ‘abidoona, lirabbina hamidoon, sadaqal-lahu wa‘dah, wanasara ‘abdah, wahazamal-ahzaba wahdah

### #241 — What to say if something happens to please you or to displease you

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration; normalised the two embedded formulas to the dataset style

- **Before:** When something happened that pleased him, the Prophet used to say: (Alhamdu lillaahil-lathee bini'matihi tatimmuus-saalihaat). And if something happened that displeased him, he used to say: (Alhamdulillaahi 'alaa kulli haal
- **After:** Kanan-nabiyyu sallal-lahu ‘alayhi wasallam itha atahul-amru yasurruhu qal: (Alhamdu lillahil-lathee bini‘matihi tatimmus-salihat), wa-itha atahul-amru yakrahuhu qal: (Alhamdu lillahi ‘ala kulli hal)

**translation** — Doubled '))' (unbalanced); ' -> ‘ for ʿayn; typo 'tatimmuus'; English meaning put in ( ) after each formula

- **Before:** When something happened that pleased him, the Prophet used to say: (Alhamdu lillaahil-lathee bini'matihi tatimmuus-saalihaat)). Praise is to Allah Who by His blessings all good things are perfected. And if something happened that displeased him, he used to say: (Alhamdulillaahi 'alaa kulli haal)). Praise is to Allah in all circumstances.
- **After:** When something happened that pleased him, the Prophet used to say: Alhamdu lillaahil-lathee bini‘matihi tatimmus-saalihaat (Praise is to Allah Who by His blessings all good things are perfected). And if something happened that displeased him, he used to say: Alhamdu lillaahi ‘alaa kulli haal (Praise is to Allah in all circumstances).

### #242 — The excellence of asking for Allah's blessings upon the Prophet pbuh

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Qaala alnnabiyyu sla Allah 'lyh wslm: ((…')

- **Before:** Qaala alnnabiyyu sla Allah 'lyh wslm: ((man sallaa 'alayya salahan sallaa alllahu 'alayhi bihaa 'ashraan
- **After:** Qalan-nabiyyu sallal-lahu ‘alayhi wasallam: (Man salla ‘alayya salatan sallal-lahu ‘alayhi biha ‘ashra)

**translation** — PBUH put in parentheses consistently, '.' used where ')' was meant; closed the quotation

- **Before:** The Prophet (PBUH. said: ‘Whoever sends a prayer upon me, Allah sends ten upon him.
- **After:** The Prophet (PBUH) said: ‘Whoever sends a prayer upon me, Allah sends ten upon him.’

### #243 — The excellence of asking for Allah's blessings upon the Prophet pbuh

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((la taj'aluwa qabriy 'iydaan wasalluwa 'alayya; faiinna salatakum tablughuniy haythu kuntum
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (La taj‘aloo qabree ‘eedan wasalloo ‘alayy, fa-inna salatakum tablughunee haythu kuntum)

**translation** — PBUH put in parentheses consistently, '.' used where ')' was meant; closed the quotation

- **Before:** He (PBUH. also said: ‘Do not take my grave as a place of habitual ceremony. Send prayers upon me, for verily your prayers reach me wherever you are.
- **After:** He (PBUH) also said: ‘Do not take my grave as a place of habitual ceremony. Send prayers upon me, for verily your prayers reach me wherever you are.’

### #244 — The excellence of asking for Allah's blessings upon the Prophet pbuh

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((albakhiylu man dhukirtu 'indahu falam yusalli 'alayya
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Al-bakheelu man thukirtu ‘indahu falam yusalli ‘alayy)

**translation** — PBUH put in parentheses consistently, '.' used where ')' was meant; closed the quotation

- **Before:** He (PBUH. also said: ‘A miser is one whom when I am mentioned to him, fails to send prayers upon me.
- **After:** He (PBUH) also said: ‘A miser is one whom when I am mentioned to him, fails to send prayers upon me.’

### #245 — The excellence of asking for Allah's blessings upon the Prophet pbuh

**title** — Missing space after colon; PBUH in parentheses like the neighbouring titles

- **Before:** The Prophet PBUH said:'Indeed Allah has angels who...
- **After:** The Prophet (PBUH) said: ‘Indeed Allah has angels who...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((iinna lillahi malaiikahan sayyaahiyna fi alardi yuballighuwniy min aummatiy alssalama
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Inna lillahi mala-ikatan sayyaheena fil-ardi yuballighoonee min ummatis-salam)

**translation** — PBUH put in parentheses consistently, '.' used where ')' was meant; straight ' quotes -> ‘ ’ and closed; stray ' in 'Ummah

- **Before:** The Prophet PBUH said:'Indeed Allah has angels who roam the earth and they convey to me the greetings (or prayers of peace. of my 'Ummah (nation).
- **After:** The Prophet (PBUH) said: ‘Indeed Allah has angels who roam the earth and they convey to me the greetings (or prayers of peace) of my Ummah (nation).’

### #246 — The excellence of asking for Allah's blessings upon the Prophet pbuh

**title** — PBUH in parentheses like the neighbouring titles

- **Before:** The Prophet PBUH said: 'No one sends greetings...
- **After:** The Prophet (PBUH) said: ‘No one sends greetings...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((maa min ahadin yusallimu 'alayya iila radda alllahu 'alayya ruwhiya hattaa arudda 'alayhi alssalama
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Ma min ahadin yusallimu ‘alayya illa raddal-lahu ‘alayya roohee hatta arudda ‘alayhis-salam)

**translation** — PBUH put in parentheses consistently, '.' used where ')' was meant; closed the quotation

- **Before:** The Prophet PBUH said: 'No one sends greetings (or prayers of peace. upon me but Allah returns my soul to me so that I may return his greetings
- **After:** The Prophet (PBUH) said: ‘No one sends greetings (or prayers of peace) upon me but Allah returns my soul to me so that I may return his greetings.’

### #247 — Spreading the greetings of Salam (Peace)

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Qaala rasuwlu alllahi sla Allah 'lyh wslm: ((la tadkhuluwa aljannaha hattaa tuuminuwa, wala tuuminuwa hattaa tahaabbuwa, awala adullukum 'alaa shay'in iidhaa fa'altumuwhu tahaababtum, afshuwa alssalama baynakum
- **After:** Qala rasoolul-lahi sallal-lahu ‘alayhi wasallam: (La tadkhulul-jannata hatta tu-minoo, wala tu-minoo hatta tahabboo, awala adullukum ‘ala shay-in itha fa‘altumoohu tahababtum? Afshus-salama baynakum)

**translation** — Closed the quotation

- **Before:** The Messenger of Allah said: ‘You shall not enter paradise until you believe, and you shall not believe until you love one another. Shall I not inform you of something, if you were to act upon it, you will indeed achieve mutual love for one another? Spread the greeting amongst yourselves.
- **After:** The Messenger of Allah said: ‘You shall not enter paradise until you believe, and you shall not believe until you love one another. Shall I not inform you of something, if you were to act upon it, you will indeed achieve mutual love for one another? Spread the greeting amongst yourselves.’

### #248 — Spreading the greetings of Salam (Peace)

**title** — 'Aammar' -> '‘Ammar' (leftover ʿayn encoding)

- **Before:** Aammar said: ‘Three characteristics, whoever combines them, has...
- **After:** ‘Ammar said: ‘Three characteristics, whoever combines them, has...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** thalathun man jama'ahunna faqad jama'a aliiymaana: aliinsaafu min nafsika, wabadhlu alssalami lil'aalami, waaliinfaaqu mina aliiqtaari
- **After:** Thalathun man jama‘ahunna faqad jama‘al-eeman: al-insafu min nafsik, wabathlus-salami lil-‘alam, wal-infaqu minal-iqtar

**translation** — 'Aammar' -> '‘Ammar' (leftover ʿayn encoding); '.' used where ')' was meant; closed the quotation

- **Before:** Aammar said: ‘Three characteristics, whoever combines them, has completed his faith: to be just, to spread greetings to all people and to spend (charitably. out of the little you have.
- **After:** ‘Ammar said: ‘Three characteristics, whoever combines them, has completed his faith: to be just, to spread greetings to all people and to spend (charitably) out of the little you have.’

### #249 — Spreading the greetings of Salam (Peace)

**title** — 'Aabdullah Ibn Aamr' -> '‘Abdullah Ibn ‘Amr' (leftover ʿayn encoding)

- **Before:** Aabdullah Ibn Aamr reported that a man asked...
- **After:** ‘Abdullah Ibn ‘Amr reported that a man asked...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (name follows the Arabic as written, عمر - see Needs your decision)

- **Before:** Wa'an 'abdi alllahi bni 'umara radiya alllahu 'anhumaa: anna rajulaan saala alnnabiyya sla Allah 'lyh wslm ayyu aliislami khayrun qaala: ((tut'imu altta'aama, wataqrau alssalama 'alaa man 'arafta waman lam ta'rif
- **After:** Wa‘an ‘Abdil-lahi bni ‘Umara radiyal-lahu ‘anhuma: anna rajulan sa-alan-nabiyya sallal-lahu ‘alayhi wasallam: ayyul-islami khayr? Qal: (Tut‘imut-ta‘am, wataqra-us-salama ‘ala man ‘arafta waman lam ta‘rif)

**translation** — 'Aabdullah Ibn Aamr' -> '‘Abdullah Ibn ‘Amr' (leftover ʿayn encoding); stray space before colon and '.' after '?’'

- **Before:** Aabdullah Ibn Aamr reported that a man asked the Prophet : ‘Which Islam is the best?’. He replied: Feed (the poor), and greet those whom you know as well as those whom you do not.
- **After:** ‘Abdullah Ibn ‘Amr reported that a man asked the Prophet: ‘Which Islam is the best?’ He replied: Feed (the poor), and greet those whom you know as well as those whom you do not.

### #250 — How to reply to a disbeliever if he says Salam to you

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** idhaa sallama 'alaykum ahlu alkitaabi faquwluwa: wa'alaykum
- **After:** Itha sallama ‘alaykum ahlul-kitabi faqooloo: wa‘alaykum

**translation** — Removed stray ')'

- **Before:** When the people of the Book greet you, reply by saying: And upon you.)
- **After:** When the people of the Book greet you, reply by saying: And upon you.

### #251 — Invocation upon hearing the cock's crow or the bray of a donkey

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** iidhaa sami'tum siyaaha alddiyakahi faasaluwa alllaha min fadlihi; faiinnahaa raat malakaan waiidhaa sami'tum nahiyqa alhimaari fata'awwadhuwa bialllahi mina alshhaytaani; faiinnahu raaa shaytaanaan
- **After:** Itha sami‘tum siyahad-diyakati fas-alul-laha min fadlih, fa-innaha ra-at malakan, wa-itha sami‘tum naheeqal-himari fata‘awwathoo billahi minash-shaytan, fa-innahu ra-a shaytanan

**translation** — Capitalised 'His' (refers to Allah)

- **Before:** If you hear the crow of a rooster, ask Allah for his bounty for it has seen an angel and if you hear the braying of an ass, seek refuge in Allah for it has seen a devil.
- **After:** If you hear the crow of a rooster, ask Allah for His bounty for it has seen an angel and if you hear the braying of an ass, seek refuge in Allah for it has seen a devil.

### #252 — Invocation upon hearing a dog barking in the night

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** iidhaa sami'tum nubaaha alkilabi wanahiyqa alhamiyri bialllayli fata'awwadhuwa bialllahi minhunna; faiinnahunna yarayna maa la tarawna
- **After:** Itha sami‘tum nubahal-kilabi wanaheeqal-hameeri billayli fata‘awwathoo billahi minhunn, fa-innahunna yarayna ma la tarawn

### #253 — Invocation for someone you have spoken ill to

**transliteration** — '/' hamza marker -> hyphen

- **Before:** Allahumma fa-ayyuma mu/minin sababtuhu faj‘al thalika lahu qurbatan ilayka yawmal-qiyamah
- **After:** Allahumma fa-ayyuma mu-minin sababtuhu faj‘al thalika lahu qurbatan ilayka yawmal-qiyamah

### #254 — How a Muslim should praise another Muslim

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Qaala alnnabiyyu sla Allah 'lyh wslm: ((iidhaa kaana ahadukum maadihaan saahibahu la mahaalaha falyaqul: ahsibu fulanaan waalllahu hasiybuhu, wala auzakkiy 'alaa alllahi ahadaan, ahsibuhu – iin kaana ya'lamu dhaaka – kadhaa wakadhaa
- **After:** Qalan-nabiyyu sallal-lahu ‘alayhi wasallam: (Itha kana ahadukum madihan sahibahu la mahalah, falyaqul: ahsibu fulanan wallahu haseebuh, wala ozakkee ‘alal-lahi ahada, ahsibuhu – in kana ya‘lamu thaka – katha wakatha)

**translation** — '.' used where ')' was meant; untangled nested/unclosed quotes

- **Before:** He said: ‘If anyone of you is impelled to praise his brother, then he should say: ‘I deem so-and-so to be…and Allah is his reckoner…and I don’t praise anyone, putting it (i.e. my praising. forward, in front of Allah’s commendation, however I assume him so and so’…if he knows that of him.
- **After:** He said: ‘If anyone of you is impelled to praise his brother, then he should say: I deem so-and-so to be…and Allah is his reckoner…and I don’t praise anyone, putting it (i.e. my praising) forward, in front of Allah’s commendation, however I assume him so and so…if he knows that of him.’

### #255 — What a Muslim should say when he is praised

**transliteration** — Normalised to the dataset style (used ' for ʿayn/hamza, 'dh' for ظ)

- **Before:** Allaahumma laa tu'aakhithnee bimaa yaqooloona, waghfir lee maa laa ya'lamoona waj'alnee khayram-mimmaa yadhunnoon
- **After:** Allahumma la tu-akhithnee bima yaqooloon, waghfir lee ma la ya‘lamoon, waj‘alnee khayran mimma yathunnoon

### #256 — The pilgrim's announcement of his arrival for Hajj or Umrah

**title** — Title cut off inside an open parenthesis

- **Before:** Here I am O Allah, (in response to...
- **After:** Here I am O Allah, (in response to Your call), here I am...

### #257 — Saying Allahu Akbar when passing the Black Stone

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration

- **Before:** The Prophet circled the Ka‘bah on a camel, every time he reached the black stone he would point to it with his staff and say: (Allahu akbar
- **After:** Tafan-nabiyyu sallal-lahu ‘alayhi wasallam bil-bayti ‘ala ba‘eer, kullama atar-rukna ashara ilayhi bishay-in ‘indahu wakabbar

**translation** — Removed stray ')'

- **Before:** The Prophet circled the Ka‘bah on a camel, every time he reached the black stone he would point to it with his staff and say: Allah is the greatest)
- **After:** The Prophet circled the Ka‘bah on a camel, every time he reached the black stone he would point to it with his staff and say: Allah is the greatest.

### #258 — Invocation to be recited between the Yemenite Corner and the Black Stone

**title** — PBUH in parentheses like the neighbouring titles

- **Before:** The Prophet PBUH used to say between the...
- **After:** The Prophet (PBUH) used to say between the...

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (the Arabic is only the verse); also romanised 'fee alddunya…alnnar' in the dataset style and dropped the trailing 'Al-Baqarah: 201' (already in sourceReference)

- **Before:** The Prophet PBUH used to say between the Yemeni corner and the black stone: (Rabbana atina fee alddunya hasanatan wafee al-akhirati hasanatan waqina ‘athaba alnnar)Al-Baqarah: 201
- **After:** Rabbana atina fid-dunya hasanatan wafil-akhirati hasanatan waqina ‘athaban-nar

**translation** — Removed stray ')'; PBUH in parentheses

- **Before:** The Prophet PBUH used to say between the Yemeni corner and the black stone: O our Lord, grant us the best in this life and the best in the next life, and protect us from the punishment of the Fire.)
- **After:** The Prophet (PBUH) used to say between the Yemeni corner and the black stone: O our Lord, grant us the best in this life and the best in the next life, and protect us from the punishment of the Fire.

### #259 — Invocation to be recited while standing at Safa and Marwah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Lammaa danaa alnnabiyyu sla Allah 'lyh wslm mina alssafaa qaraa: iinna alssafaa waalmarwaha min sha'aaiiri alllahi abdaau bimaa badaa alllahu bihi)) fabadaa bialssafaa faraqiya 'alayhi hattaa raaa albayta, faastaqbala alqiblaha, fawahhada alllaha wakbbarahu waqaala: ((la iilaha iila alllahu wahdahu la shariyka lahu, lahu almulku walahu alhamdu wahuwa 'alaa kulli shay'in qadirun, la iilaha iila alllahu wahdahu, anjaza wa'dahu, wanasara 'abdahu, wahazama alahzaaba wahdahu, thumma da'aa bayna dhlka. qaala mithla hadhaa thalatha marraatin)) alhadiythu. wafiyhi: ((fafa'ala 'alaa almarwahi kamaa fa'ala 'alaa alssafaa
- **After:** Lamma danan-nabiyyu sallal-lahu ‘alayhi wasallam minas-safa qara-a: (Innas-safa wal-marwata min sha‘a-iril-lah), abda-u bima bada-al-lahu bih. Fabada-a bis-safa faraqiya ‘alayhi hatta ra-al-bayt, fastaqbalal-qiblah, fawahhadal-laha wakabbarahu waqal: (La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamdu wahuwa ‘ala kulli shay-in qadeer, la ilaha illal-lahu wahdah, anjaza wa‘dah, wanasara ‘abdah, wahazamal-ahzaba wahdah, thumma da‘a bayna thalik. Qala mithla hatha thalatha marrat) al-hadeeth. Wafeeh: (Fafa‘ala ‘alal-marwati kama fa‘ala ‘alas-safa)

### #260 — Invocation to be recited on the Day of Arafat

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration; the dhikr reuses the existing transliteration

- **Before:** The best of supplications is the supplication on the day of ‘Arafah and the best which I and the Prophets before me have said (is): (La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamd, wahuwa ‘ala kulli shayin qadeer
- **After:** Qalan-nabiyyu sallal-lahu ‘alayhi wasallam: (Khayrud-du‘a-i du‘a-u yawmi ‘arafah, wakhayru ma qultu ana wan-nabiyyoona min qablee: La ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamdu wahuwa ‘ala kulli shay-in qadeer)

**translation** — Removed stray ')'

- **Before:** The best of supplications is the supplication on the day of ‘Arafah and the best which I and the Prophets before me have said (is): None has the right to be worshipped except Allah, alone, without partner. To Him belongs all praise and sovereignty and He is over all things omnipotent.)
- **After:** The best of supplications is the supplication on the day of ‘Arafah and the best which I and the Prophets before me have said (is): None has the right to be worshipped except Allah, alone, without partner. To Him belongs all praise and sovereignty and He is over all things omnipotent.

### #261 — Supplication to be recited at the sacred area of Muzdalifah

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Rakiba alnnabiyyu sla Allah 'lyh wslm alqaswaa'a hattaa ataa almash'ara alharaama faastaqbala alqiblaha (fada'aahu, wakabbarahu, wahalllahu, wawahhadahu) falam yazal waaqifaan hattaa asfara jiddaaan fadafa'a qabla an tatlu'a alshhamsu
- **After:** Rakiban-nabiyyu sallal-lahu ‘alayhi wasallam al-qaswa-a hatta atal-mash‘aral-harama fastaqbalal-qiblah (fada‘ahu, wakabbarahu, wahallalahu, wawahhadahu) falam yazal waqifan hatta asfara jiddan, fadafa‘a qabla an tatlu‘ash-shams

**translation** — Restored missing ‘ (ʿayn) and hyphen

- **Before:** The Prophet rode his camel, Al-Qaswa, until he reached the sacred area (Al-Mash aril Haraam). Then he faced the Qiblah and invoked Allah, and repeatedly said the words: Allaahu Akbar (Allah is the Most Great), Allaahu Ahad (Allah is One), and Laa ilaaha illallaah (There is none worthy of worship but Allah). He remained stationary until the sky became yellow with the dawn, and then pressed on before sunrise.
- **After:** The Prophet rode his camel, Al-Qaswa, until he reached the sacred area (Al-Mash‘aril-Haraam). Then he faced the Qiblah and invoked Allah, and repeatedly said the words: Allaahu Akbar (Allah is the Most Great), Allaahu Ahad (Allah is One), and Laa ilaaha illallaah (There is none worthy of worship but Allah). He remained stationary until the sky became yellow with the dawn, and then pressed on before sunrise.

### #262 — Saying Allahu Akbar while stoning the three pillars at Mina

**title** — Stray apostrophe in 'Akbar; PBUH in parentheses; Title cut off inside an open parenthesis; stray apostrophe in 'Akbar; PBUH in parentheses

- **Before:** The Prophet PBUH said Allaahu 'Akbar (Allah is...
- **After:** The Prophet (PBUH) said Allaahu Akbar (Allah is the Most Great)...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** yukabbiru kullamaa ramaa bihasaahin 'inda aljimaari althhalathi, thumma yataqaddamu, wyaqifu yad'uw mustaqbila alqiblahi, raafi'aan yadayhi ba'da aljamrahi alauwlaa waalthhaaniyahi. ammaa jamrahu al'aqabahi fayarmiyhaa wayukabbiru 'inda kulli hasaahin wayansarifu wala yaqifu 'indahaa
- **After:** Yukabbiru kullama rama bihasatin ‘indal-jimarith-thalath, thumma yataqaddamu, wayaqifu yad‘oo mustaqbilal-qiblah, rafi‘an yadayhi ba‘dal-jamratil-oola wath-thaniyah. Amma jamratul-‘aqabati fayarmeeha wayukabbiru ‘inda kulli hasatin wayansarifu wala yaqifu ‘indaha

**translation** — '.' used where ')' was meant (x2); stray apostrophe in 'Akbar; missing full stop before 'As for the third'

- **Before:** The Prophet PBUH said Allaahu 'Akbar (Allah is the Most Great. with each pebble he threw at the three pillars. Then he went forward, stood facing the Qiblah and raised his hands and called upon Allah. That was after (stoning. the first and second pillar As for the third, he stoned it and called out Allahu Akbar with every pebble he threw but when he was finished he left without standing at it (for supplications).
- **After:** The Prophet (PBUH) said Allaahu Akbar (Allah is the Most Great) with each pebble he threw at the three pillars. Then he went forward, stood facing the Qiblah and raised his hands and called upon Allah. That was after (stoning) the first and second pillar. As for the third, he stoned it and called out Allahu Akbar with every pebble he threw but when he was finished he left without standing at it (for supplications).

### #264 — What to say when surprised or startled

**title** — Title held the transliteration; replaced with the translation like other entries

- **Before:** Allahu akbar.
- **After:** Allah is the greatest

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic (was 'Allah akbaru')

- **Before:** Allah akbaru
- **After:** Allahu akbar

### #265 — What to say when something that pleases you happens

**title** — PBUH in parentheses like the neighbouring titles

- **Before:** The Prophet PBUH would prostrate in gratitude to...
- **After:** The Prophet (PBUH) would prostrate in gratitude to...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** kaana alnnabyyu sla Allah 'lyh wslm iidhaa ataahu amrun yasurruhu aw yusarru bihi kharra saajidaan shukraan lillahi tabaaraka wata'aalaa
- **After:** Kanan-nabiyyu sallal-lahu ‘alayhi wasallam itha atahu amrun yasurruhu aw yusarru bihi kharra sajidan shukran lillahi tabaraka wata‘ala

**translation** — PBUH in parentheses consistently

- **Before:** The Prophet PBUH would prostrate in gratitude to Allah upon receiving news which pleased him or which caused pleasure.
- **After:** The Prophet (PBUH) would prostrate in gratitude to Allah upon receiving news which pleased him or which caused pleasure.

### #266 — What to say when you feel a pain in your body

**transliteration** — Field held English plus a truncated fragment; the Arabic (ضع يدك… وقل…) is now transliterated in full, including the seven-times supplication that was missing

- **Before:** Place your hand at the site of the pain and say: (Bismil-lah) the supplicate
- **After:** Da‘ yadaka ‘alal-lathee ta-allama min jasadika waqul: Bismil-lah, thalathan, waqul sab‘a marrat: A‘oothu billahi waqudratihi min sharri ma ajidu wa-ohathir

**translation** — Typo 'the supplicate' -> 'then supplicate'; missing space before '(three times)'; removed stray ')'

- **Before:** Place your hand at the site of the pain and say: In the name of Allah(three times). the supplicate seven times: I take refuge in Allah and within His omnipotence from the evil that I feel and am wary of.)
- **After:** Place your hand at the site of the pain and say: In the name of Allah (three times), then supplicate seven times: I take refuge in Allah and within His omnipotence from the evil that I feel and am wary of.

### #267 — What to say when you fear you may afflict something with the evil eye

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic; added the bracketed phrase that is in the Arabic and the translation

- **Before:** iidhaa raaa ahadukum min akhiyhi, aw min nafsihi, aw min maalihi maa yu'jibuhu faiinna al'ayna haqqun
- **After:** Itha ra-a ahadukum min akheehi, aw min nafsihi, aw min malihi ma yu‘jibuhu [falyad‘u lahu bil-barakah] fa-innal-‘ayna haqq

### #268 — What to say when you feel frightened

**translation** — Translation was empty; filled with the dataset's own standard rendering of لا إله إلا الله (used verbatim in dozens of entries)

- **Before:** _(empty)_
- **After:** None has the right to be worshipped except Allah.

### #269 — What to say when slaughtering or sacrificing an animal

**translation** — '.' used where ')' was meant

- **Before:** In the name of Allah, and Allah is the greatest. O Allah, (it is. from You and belongs to You, O Allah, accept this from me.
- **After:** In the name of Allah, and Allah is the greatest. O Allah, (it is) from You and belongs to You, O Allah, accept this from me.

### #270 — What to say to foil the devil's plots

**transliteration** — Capitalised; hamza markers ('baraa', 'sama/') -> hyphens; typo 'fitnanil' -> 'fitanil' (فِتَن)

- **Before:** a‘oothu bikalimatil-lahit-tammat, allatee la yujawizuhunna barrun wala fajir min sharri ma khalaq, wabaraa watharaa, wamin sharri ma yanzilu minas-sama/, wamin sharri ma ya‘ruju feeha, wamin sharri ma tharaa fil-ard, wamin sharri ma yakhruju minha, wamin sharri fitnanil-layli wannahar, wamin sharri kulli tariqin illa tariqan yatruqu bikhayrin ya Rahman
- **After:** A‘oothu bikalimatil-lahit-tammat, allatee la yujawizuhunna barrun wala fajir, min sharri ma khalaq, wabara-a wathara-a, wamin sharri ma yanzilu minas-sama-i, wamin sharri ma ya‘ruju feeha, wamin sharri ma thara-a fil-ard, wamin sharri ma yakhruju minha, wamin sharri fitanil-layli wannahar, wamin sharri kulli tariqin illa tariqan yatruqu bikhayrin ya Rahman

**translation** — '.' used where ')' was meant (x2)

- **Before:** I take refuge within Allah’s perfect words which no righteous or unrighteous person can transgress, from all the evil that He has created, made and originated. (I take refuge. from the evil that descends from the sky and the evil that rises up to it. (I take refuge. from the evil that is spread on Earth and the evil that springs from her, and I take refuge from the evil of the tribulations of night and day, and the evil of one who visits at night except the one who brings good, O Merciful One.
- **After:** I take refuge within Allah’s perfect words which no righteous or unrighteous person can transgress, from all the evil that He has created, made and originated. (I take refuge) from the evil that descends from the sky and the evil that rises up to it. (I take refuge) from the evil that is spread on Earth and the evil that springs from her, and I take refuge from the evil of the tribulations of night and day, and the evil of one who visits at night except the one who brings good, O Merciful One.

### #271 — Repentance and seeking forgiveness

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Qaala rasuwlu alllahi sla Allah 'lyh wslm: ((waalllahi iinniy lastaghfiru alllaha waatuwbu iilayhi fi alyawmi akthara min sab'iyna marrahin
- **After:** Qala rasoolul-lahi sallal-lahu ‘alayhi wasallam: (Wallahi innee la-astaghfirul-laha wa-atoobu ilayhi fil-yawmi akthara min sab‘eena marrah)

**translation** — Closed the quotation

- **Before:** The Messenger of Allah said: ‘By Allah, I seek forgiveness and repent to Allah, more than seventy times a day.
- **After:** The Messenger of Allah said: ‘By Allah, I seek forgiveness and repent to Allah, more than seventy times a day.’

### #272 — Repentance and seeking forgiveness

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((yaa ayyuhaa alnnaasu tuwbuwa iilaa alllahi faiinniy atuwbu fi alyawmi iilayhi miaiaha marrahin
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Ya ayyuhan-nasu toobu ilal-lahi fa-innee atoobu fil-yawmi ilayhi mi-ata marrah)

**translation** — Closed the quotation

- **Before:** He also said: ‘O People, Repent! Verily I repent to Allah, a hundred times a day.
- **After:** He also said: ‘O People, Repent! Verily I repent to Allah, a hundred times a day.’

### #273 — Repentance and seeking forgiveness

**title** — Removed unmatched '(' (matches the translation)

- **Before:** He also said: ‘Whoever says: (I seek Allah’s forgiveness...
- **After:** He also said: ‘Whoever says: I seek Allah’s forgiveness...

**transliteration** — Field held only 'He also said:'; the Arabic is now transliterated

- **Before:** He also said:
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Man qala: astaghfirul-lahal-‘atheemal-lathee la ilaha illa huwal-hayyul-qayyoomu wa-atoobu ilayh, ghafaral-lahu lahu wa-in kana farra minaz-zahf)

**translation** — Closed the quotation

- **Before:** He also said: ‘Whoever says: I seek Allah’s forgiveness, besides whom, none has the right to be worshipped except He, The Ever Living, The Self-Subsisting and Supporter of all, and I turn to Him in repentance. Allah would forgive him even if he was one who fled during the advance of an army.
- **After:** He also said: ‘Whoever says: I seek Allah’s forgiveness, besides whom, none has the right to be worshipped except He, The Ever Living, The Self-Subsisting and Supporter of all, and I turn to Him in repentance. Allah would forgive him even if he was one who fled during the advance of an army.’

### #274 — Repentance and seeking forgiveness

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((aqrabu maa yakuwnu alrrabbu mina al'abdi fi jawfi alllayli alakhiri faiini astata'ta an takuwna mimman yadhkuru alllaha fi tilka alssaa'ahi fakun
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Aqrabu ma yakoonur-rabbu minal-‘abdi fee jawfil-laylil-akhir, fa-inis-tata‘ta an takoona mimman yathkurul-laha fee tilkas-sa‘ati fakun)

**translation** — Closed the quotation

- **Before:** He said: ‘The nearest the Lord comes to His servant is in the middle of the night, so if you are able to be of those who remember Allah at that time, then be so.
- **After:** He said: ‘The nearest the Lord comes to His servant is in the middle of the night, so if you are able to be of those who remember Allah at that time, then be so.’

### #275 — Repentance and seeking forgiveness

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((aqrabu maa yakuwnu al'abdu min rabbihi wahuwa saajidun faakthiruwa alddu'aa'a
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Aqrabu ma yakoonul-‘abdu min rabbihi wahuwa sajid, fa-akthirud-du‘a-a)

**translation** — Closed the quotation

- **Before:** He also said: ‘The nearest a servant is to his Lord is when he is prostrating, so supplicate much therein.
- **After:** He also said: ‘The nearest a servant is to his Lord is when he is prostrating, so supplicate much therein.’

### #276 — Repentance and seeking forgiveness

**title** — Capitalised start of quotation

- **Before:** He also said: ‘verily my heart becomes preoccupied...
- **After:** He also said: ‘Verily my heart becomes preoccupied...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Waqaala sla Allah 'lyh wslm: ((iinnahu layughaanu 'alaa qalbiy waiinniy lastaghfiru alllaha fi alyawmi miaiaha marrahin
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Innahu layughanu ‘ala qalbee, wa-innee la-astaghfirul-laha fil-yawmi mi-ata marrah)

**translation** — Capitalised start of quotation; closed the quotation

- **Before:** He also said: ‘verily my heart becomes preoccupied, and verily I seek Allah’s forgiveness a hundred times a day. (preoccupied: i.e. in a state of ‘forgetfulness’. The Prophet always used to increase in his remembrance of his Lord, in attaining a nearness to Allah and having consciousness of Allah to the extent that if this intensity lessened in anyway, he would regard it as a sin and would then race to seek forgiveness from Allah.)
- **After:** He also said: ‘Verily my heart becomes preoccupied, and verily I seek Allah’s forgiveness a hundred times a day.’ (preoccupied: i.e. in a state of ‘forgetfulness’. The Prophet always used to increase in his remembrance of his Lord, in attaining a nearness to Allah and having consciousness of Allah to the extent that if this intensity lessened in anyway, he would regard it as a sin and would then race to seek forgiveness from Allah.)

### #277 — The excellence of remembering Allah

**title** — Removed unmatched '(' from title

- **Before:** Whoever says: (How perfect Allah is and I praise...
- **After:** Whoever says: How perfect Allah is and I praise...

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration (the English text 'Whoever says: (…) a hundred times…' was in this field)

- **Before:** Whoever says: (Subhanal-lahi wabihamdih.) a hundred times during the day, his sins are wiped away, even if they are like the foam of the sea
- **After:** Qala sallal-lahu ‘alayhi wasallam: man qala: subhanal-lahi wabihamdih, fee yawmin mi-ata marrah, huttat khatayahu walaw kanat mithla zabadil-bahr

**translation** — Stray '.' in mid-sentence made the sentence unreadable; quoted the dhikr instead

- **Before:** Whoever says: How perfect Allah is and I praise Him. a hundred times during the day, his sins are wiped away, even if they are like the foam of the sea.
- **After:** Whoever says: ‘How perfect Allah is and I praise Him’ a hundred times during the day, his sins are wiped away, even if they are like the foam of the sea.

### #278 — The excellence of remembering Allah

**transliteration** — Field held only English ('Abu Hurayrah reported that the Messenger of Allah said:'); the Arabic is now transliterated (translation mismatch - see Needs your decision)

- **Before:** Abu Hurayrah reported that the Messenger of Allah said:
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Man qala: la ilaha illal-lahu wahdahu la shareeka lah, lahul-mulku walahul-hamdu wahuwa ‘ala kulli shay-in qadeer, ‘ashra mirar, kana kaman a‘taqa arba‘ata anfusin min waladi Isma‘eel)

**translation** — Stray '.' in mid-sentence (punctuation only - content mismatch flagged); Closed the quotation

- **Before:** Abu Hurayrah reported that the Messenger of Allah said: ‘Whoever says: None has the right to be worshipped except Allah, alone, without partner. To Him belongs all sovereignty and praise and He is over all things omnipotent. a hundred times during the day, has the reward of freeing ten slaves, a hundred good deeds are recorded for him and a hundred bad deeds are wiped away and he has gained refuge from the devil that day until evening and none shall come with anything better except someone who has done more.
- **After:** Abu Hurayrah reported that the Messenger of Allah said: ‘Whoever says: None has the right to be worshipped except Allah, alone, without partner. To Him belongs all sovereignty and praise and He is over all things omnipotent, a hundred times during the day, has the reward of freeing ten slaves, a hundred good deeds are recorded for him and a hundred bad deeds are wiped away and he has gained refuge from the devil that day until evening and none shall come with anything better except someone who has done more.’

### #279 — The excellence of remembering Allah

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration; the formulas reuse the existing transliteration

- **Before:** Aboo Hurayrah reported that the Messenger of Allah said:’(There are) Two words, (which are) light on the tongue, heavy on the Scale and beloved to The Most Gracious: (Subhanal-lahi wabihamdih, wasubhanal-lahil-‘atheem
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Kalimatani khafeefatani ‘alal-lisan, thaqeelatani fil-meezan, habeebatani ilar-rahman: Subhanal-lahi wabihamdih, subhanal-lahil-‘atheem)

**translation** — '.' used where ')' was meant (x2); wrong quote mark '’(' and missing space; closing ')' -> ’

- **Before:** Aboo Hurayrah reported that the Messenger of Allah said:’(There are. Two words, (which are. light on the tongue, heavy on the Scale and beloved to The Most Gracious: How perfect Allah is and I praise Him. How perfect Allah is, The Supreme.)
- **After:** Aboo Hurayrah reported that the Messenger of Allah said: ‘(There are) two words, (which are) light on the tongue, heavy on the Scale and beloved to The Most Gracious: How perfect Allah is and I praise Him. How perfect Allah is, The Supreme.’

### #280 — The excellence of remembering Allah

**transliteration** — Field held only English ('Aboo Hurayrah reported that the Messenger of Allah said:'); the Arabic is now transliterated

- **Before:** Aboo Hurayrah reported that the Messenger of Allah said:
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (La-an aqoola subhanal-lah, walhamdu lillah, wala ilaha illal-lah, wallahu akbar, ahabbu ilayya mimma tala‘at ‘alayhish-shams)

**translation** — Stray full stops inside the quoted dhikr broke the sentence; closed the quotation

- **Before:** Aboo Hurayrah reported that the Messenger of Allah said: ‘Saying: How perfect Allah is, and all praise is for Allah. None has the right to be worshipped except Allah, and Allah is the greatest. is more beloved to me than everything the sun has risen over.
- **After:** Aboo Hurayrah reported that the Messenger of Allah said: ‘Saying: How perfect Allah is, and all praise is for Allah, none has the right to be worshipped except Allah, and Allah is the greatest, is more beloved to me than everything the sun has risen over.’

### #281 — The excellence of remembering Allah

**title** — ’ -> ‘ for ʿayn in Sa‘d; dropped quote that no longer opens in the translation

- **Before:** Sa’d said: ‘We were sitting with the Messenger...
- **After:** Sa‘d said: We were sitting with the Messenger...

**transliteration** — Field held only English ('Sa’d said:'); the Arabic is now transliterated

- **Before:** Sa’d said:
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (A-ya‘jizu ahadukum an yaksiba kulla yawmin alfa hasanah?) Fasa-alahu sa-ilun min julasa-ih: kayfa yaksibu ahaduna alfa hasanah? Qal: (Yusabbihu mi-ata tasbeehah, fayuktabu lahu alfu hasanatin aw yuhattu ‘anhu alfu khatee-ah)

**translation** — ’ -> ‘ for ʿayn in Sa‘d; stray spaces before ',' and ':'; '.' in mid-sentence; balanced the quotation marks

- **Before:** Sa’d said: ‘We were sitting with the Messenger of Allah , and he said: ‘Are any of you unable to gain a thousand good deeds each day?’ Somebody then asked him : How does one achieve a thousand good deeds? He replied: ‘He should say: How perfect Allah is. one hundred times, for a thousand good deeds are recorded for him or a thousand bad deeds are wiped away.
- **After:** Sa‘d said: We were sitting with the Messenger of Allah, and he said: ‘Are any of you unable to gain a thousand good deeds each day?’ Somebody then asked him: How does one achieve a thousand good deeds? He replied: ‘He should say: How perfect Allah is, one hundred times, for a thousand good deeds are recorded for him or a thousand bad deeds are wiped away.’

### #282 — The excellence of remembering Allah

**title** — Typo 'Jabbir' -> 'Jabir'

- **Before:** Jabbir related that the Prophet said: ‘Whoever says...
- **After:** Jabir related that the Prophet said: ‘Whoever says...

**transliteration** — Field held only English ('Jabbir related that the Prophet said:'); the Arabic is now transliterated

- **Before:** Jabbir related that the Prophet said:
- **After:** (Man qala: subhanal-lahil-‘atheemi wabihamdih, ghurisat lahu nakhlatun fil-jannah)

**translation** — Typo 'Jabbir' -> 'Jabir'; stray full stops in mid-sentence; closed the quotation

- **Before:** Jabbir related that the Prophet said: ‘Whoever says: How perfect Allah is. The Supreme, and I praise Him. a palm tree is planted for him in paradise.
- **After:** Jabir related that the Prophet said: ‘Whoever says: How perfect Allah is, The Supreme, and I praise Him, a palm tree is planted for him in paradise.’

### #283 — The excellence of remembering Allah

**transliteration** — Field held only English; the Arabic is now transliterated

- **Before:** ‘Abdullah Ibn Qays related that the Prophet said to him:
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Ya ‘Abdal-lahi bna Qays, ala adulluka ‘ala kanzin min kunoozil-jannah?) Faqultu: bala ya rasoolal-lah, qal: (Qul: la hawla wala quwwata illa billah)

**translation** — Stray space in '‘ O'; closing ')' -> ’

- **Before:** ‘Abdullah Ibn Qays related that the Prophet said to him: ‘ O ‘Abdullah Ibn Qays, shall I not inform you of a treasure from the treasures of paradise?’ He then said: ‘Say: There is no might nor power except with Allah.)
- **After:** ‘Abdullah Ibn Qays related that the Prophet said to him: ‘O ‘Abdullah Ibn Qays, shall I not inform you of a treasure from the treasures of paradise?’ He then said: ‘Say: There is no might nor power except with Allah.’

### #284 — The excellence of remembering Allah

**transliteration** — English narration replaced by the transliteration of the Arabic's own narration (lowercase English 'the most beloved words to Allah are four:' and '(it does not matter…' were in this field)

- **Before:** the most beloved words to Allah are four: (Subhanal-lah, walhamdu lillah, wala ilaha illal-lah, wallahu akbar.)(it does not matter which of them you start with
- **After:** Waqala sallal-lahu ‘alayhi wasallam: (Ahabbul-kalami ilal-lahi arba‘: subhanal-lah, walhamdu lillah, wala ilaha illal-lah, wallahu akbar, la yadurruka bi-ayyihinna bada-t)

**translation** — Removed stray ')'

- **Before:** The most beloved words to Allah are four: How perfect Allah is, all praise is for Allah. None has the right to be worshipped except Allah and Allah is the greatest.) (it does not matter which of them you start with.)
- **After:** The most beloved words to Allah are four: How perfect Allah is, all praise is for Allah. None has the right to be worshipped except Allah and Allah is the greatest. (It does not matter which of them you start with.)

### #285 — The excellence of remembering Allah

**transliteration** — Field held only English; the Arabic is now transliterated

- **Before:** Sa‘d Ibn Abee Waqqas narrated that a man came to the Messenger of Allah and said to him:
- **After:** Ja-a a‘rabiyyun ila rasoolil-lahi sallal-lahu ‘alayhi wasallam faqal: ‘allimnee kalaman aqooluh. Qal: (Qul: la ilaha illal-lahu wahdahu la shareeka lah, Allahu akbaru kabeera, walhamdu lillahi katheera, subhanal-lahi rabbil-‘alameen, la hawla wala quwwata illa billahil-‘azeezil-hakeem). Qal: fa-ha-ula-i lirabbee, fama lee? Qal: (Qul: Allahummagh-fir lee, warhamnee, wahdinee, warzuqnee)

**translation** — Typo 'partener'; closed quotations; closing ')' -> ’

- **Before:** Sa‘d Ibn Abee Waqqas narrated that a man came to the Messenger of Allah and said to him: ‘Teach me something which I should say?’ He said: ‘Say: None has the right to be worshipped except Allah, alone without partener. Allah is most great and much praise is for Allah. How perfect Allah is, Lord of the worlds. There is no might nor power except with Allah, The Exalted in might, The Wise. the man then said: ‘These are for my Lord, and what is for me?’ He replied: ‘Say: O Allah, forgive me, have mercy upon me, guide me and grant me sustenance.)
- **After:** Sa‘d Ibn Abee Waqqas narrated that a man came to the Messenger of Allah and said to him: ‘Teach me something which I should say?’ He said: ‘Say: None has the right to be worshipped except Allah, alone without partner. Allah is most great and much praise is for Allah. How perfect Allah is, Lord of the worlds. There is no might nor power except with Allah, The Exalted in might, The Wise.’ The man then said: ‘These are for my Lord, and what is for me?’ He replied: ‘Say: O Allah, forgive me, have mercy upon me, guide me and grant me sustenance.’

### #286 — The excellence of remembering Allah

**transliteration** — Field held only English ('Tariq Al-Ashja‘ee said:'); the Arabic is now transliterated

- **Before:** Tariq Al-Ashja‘ee said:
- **After:** Kanar-rajulu itha aslama ‘allamahun-nabiyyu sallal-lahu ‘alayhi wasallam as-salah, thumma amarahu an yad‘uwa biha-ula-il-kalimat: (Allahummagh-fir lee, warhamnee, wahdinee, wa‘afinee warzuqnee)

**translation** — Closing ')' -> ’ (closes the opening quote)

- **Before:** Tariq Al-Ashja‘ee said: ‘When someone would embrace Islam, the Prophet would teach him how to perform prayer and then order him to supplicate with the following words: O Allah, forgive me, have mercy upon me, guide me, give me health and grant me sustenance.)
- **After:** Tariq Al-Ashja‘ee said: ‘When someone would embrace Islam, the Prophet would teach him how to perform prayer and then order him to supplicate with the following words: O Allah, forgive me, have mercy upon me, guide me, give me health and grant me sustenance.’

### #287 — The excellence of remembering Allah

**transliteration** — Field held only the English fragment 'Jabir Ibn'; the Arabic is now transliterated

- **Before:** Jabir Ibn
- **After:** (Inna afdalad-du‘a-il-hamdu lillah, wa-afdalath-thikri la ilaha illal-lah)

### #288 — The excellence of remembering Allah

**transliteration** — Removed English narration / stray fragments so the field holds only the romanised Arabic (also typo 'guwawala')

- **Before:** The good deeds which endure are 'Subhaanallaah.', and 'Walhamdulillaah.', and 'Wa laa ilaaha illallaah'., and 'Wallaahu Akbar',and 'Wa laa hawla wa laa guwawala illaa billaah'
- **After:** Al-baqiyatus-salihat: subhanal-lah, walhamdu lillah, wala ilaha illal-lah, wallahu akbar, wala hawla wala quwwata illa billah

**translation** — Garbled word order 'but There is none worthy of worship Allah' -> 'There is none worthy of worship but Allah'; punctuation

- **Before:** The good deeds which endure are 'Glorified is Allah', and 'The praise is for Allah', and 'but There is none worthy of worship Allah', and 'Allah is the Most Great', and 'There is no power and no might except by Allah'
- **After:** The good deeds which endure are: 'Glorified is Allah', and 'The praise is for Allah', and 'There is none worthy of worship but Allah', and 'Allah is the Most Great', and 'There is no power and no might except by Allah'.

### #289 — How the Prophet glorified Allah

**title** — Removed unmatched '(' from title

- **Before:** Tasbeeh, it means here, to say: (Subhanal-lah, alhamdu...
- **After:** Tasbeeh, it means here, to say: Subhanal-lah, alhamdu...

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** 'an 'abdi alllahi bni 'amrinw rdy Allah 'nh qaala: ((raaytu alnnabyya sla Allah 'lyh wslm ya'qidu alttasbiyha)) wfy zyadhin: ((biyamiynihi
- **After:** ‘An ‘Abdil-lahi bni ‘Amrin radiyal-lahu ‘anhu qal: (Ra-aytun-nabiyya sallal-lahu ‘alayhi wasallam ya‘qidut-tasbeeh) wafee ziyadah: (biyameenih)

**translation** — Unbalanced parentheses and a reversed quote mark; capitalised 'Prophet'

- **Before:** Tasbeeh, it means here, to say: Subhanal-lah, alhamdu lillah, Allahu akbar.) (‘Abdullah Ibn ‘Amr said: ’I saw the prophet make tasbeeh with his right hand.)
- **After:** Tasbeeh, it means here, to say: Subhanal-lah, alhamdu lillah, Allahu akbar. ‘Abdullah Ibn ‘Amr said: ‘I saw the Prophet make tasbeeh with his right hand.’

### #290 — Types of goodness and good etiquette for community life

**transliteration** — Machine-generated romanisation replaced with readable transliteration of the entry's Arabic

- **Before:** Qaala alnnabiyyu sla Allah 'lyh wslm ((iidhaa kaana junhu alllayli – aw amsaytum – faـkuffuwa sibyanaـkum, faiinna alshhayaatiyna tantashiru hiynaiidhin, faiidhaa dhahaba saa'ahun mina alllayli fakhalluwhum, waaghliquwa alabwaaba waadhkuruwa asma alllahi; faiinna alshhaytaana la yaftahu baabaan mughlaqaan, waawkuwa qirabakum, waadhkuruwa asma alllahi, wakhammiruwa aniyatakum, waadhkuruwa asma alllahi, walaw an ta'ruduwa 'alayhaa shayiaan, waatfiiuwa masaabiyhakum
- **After:** Qalan-nabiyyu sallal-lahu ‘alayhi wasallam: (Itha kana junhul-layli – aw amsaytum – fakuffoo sibyanakum, fa-innash-shayateena tantashiru heena-ith, fa-itha thahaba sa‘atun minal-layli fakhalloohum, wa-aghliqul-abwaba wathkurus-mal-lah, fa-innash-shaytana la yaftahu baban mughlaqa, wa-awkoo qirabakum wathkurus-mal-lah, wakhammiroo aniyatakum wathkurus-mal-lah, walaw an ta‘rudoo ‘alayha shay-an, wa-atfi-oo masabeehakum)

**translation** — '.' used where ')' was meant (x3)

- **Before:** When evening descends, bring your children indoors for the devils scatter out at this hour. Then after the passing of an hour (i.e. the first hour. of the night, (you may. let them (the children. go. Close your doors while mentioning the Name of Allah, for the devil may not open a closed door. Fasten your waterskins mentioning the Name of Allah. Cover your eating vessels mentioning the Name of Allah even if you just put something over it, and extinguish your lamps. Peace and blessing be upon our Prophet, Muhammad, and upon his family and his Companions, all of them.
- **After:** When evening descends, bring your children indoors for the devils scatter out at this hour. Then after the passing of an hour (i.e. the first hour) of the night, (you may) let them (the children) go. Close your doors while mentioning the Name of Allah, for the devil may not open a closed door. Fasten your waterskins mentioning the Name of Allah. Cover your eating vessels mentioning the Name of Allah even if you just put something over it, and extinguish your lamps. Peace and blessing be upon our Prophet, Muhammad, and upon his family and his Companions, all of them.

## Tashkeel and Arabic sources (seed v11)

> **Needs review by a qualified reader before release.** The vowelling was added by hand from knowledge of the standard text. It was not copied from a scanned printed edition. The Arabic source lines are translations of the English `sourceReference` field, not the book's own footnotes. Treat both as a draft for a scholar or a fluent Arabic proof-reader to check.

### What was done

- `seedVersion` 10 → 11.
- **`arabicText` fully vowelled:** all 290 entries. 288 entries changed; #79 and #155 were already fully vowelled. There are 263 distinct texts. Duplicate texts got identical vowelling (#1/26/53/57, #2/27, #3/28, #4/29, #7/32, #10/35, #11/36, #12/37, #13/38/66, #14/39, #15/40, #16/41, #19/44, #21/45, #25/47, #46/239, #77/80/233, #83/219, #102/110, #103/111, #105/113, #115/140, #144/160).
- **Tatweel removed:** 100 tatweel characters (ـ) were removed from 17 entries (#1, 5, 17, 26, 30, 42, 53, 57, 97, 104, 130, 137, 140, 143, 168, 270, 290).
- **Skeleton check (script):** for all 290 entries, the text with U+064B–U+065F, U+0670 and U+0640 removed is identical to the original. No base letter, hamza form, punctuation, bracket, verse marker or space was changed. Only marks U+064B–U+0652 and U+0670 were added.
- **Coverage:** the median share of Arabic letters that carry a diacritic went from **0.361 to 0.781**. Madd letters, hamzat al-wasl, the assimilated (sun-letter) lam and alif maqsura are left bare by convention, so 100% is not expected.
- **`sourceReferenceArabic`:** a new key, placed right after `sourceReference` in every object.
  - **104** entries have a value, translated from **90** distinct English strings. Identical English gives identical Arabic.
  - **186** entries are `null`, because they have no English source.
  - A script checked that every number in each English source appears in its Arabic rendering, and that no number was added.

### Conventions used

- **Quran:** Hafs vowels on the file's existing imla'i spelling. No Uthmani-only signs were added. Two kinds of original Uthmani-style marks were kept:
  - the idgham shadda in `بِشَيْءٍ مِّنْ عِلْمِهِ` (#1/26/53/57) and `إِن نَّسِينَا` (#58)
  - the sukun on the silent alif in `قَالُواْ` / `هَاجَرُواْ` / `كَفَرُواْ`
- The muqattaʿat `﴿الم﴾` (#67) and the verse markers like `[البقرة: ٢٥٥]` are left bare.
- **The Divine Name** is written `اللَّهُ` / `اللَّهِ` / `لِلَّهِ` (shadda plus vowel, no superscript alif).
- **Superscript alif (U+0670)** is used only in:
  - `إِلَٰه`, `الرَّحْمَٰن`, `هَٰذَا`, `هَٰذِهِ`, `ذَٰلِكَ`, `لَٰكِنِ`, `أُولَٰئِكَ`, `هَٰؤُلَاءِ`
  - `السَّمَٰوَاتِ` where the skeleton has no alif (#13/38/66, #135)
  - the existing `رَحْمَٰنُ` in #270
- **Bare letters:** no sukun on madd letters. Hamzat al-wasl and the sun-letter lam are left bare. The moon-letter lam takes a sukun. The lam of `ال` before a wasl takes a kasra (`الِاسْتِخَارَةَ`).
- **Tanween al-fath** sits on the letter before the alif (`رَبًّا`, `خَيْرًا`, `مُسَمًّى`). The original's `رباً` / `خَيْرَاً` style was moved, not removed.
- **Case endings:** full endings are written before commas and at the end of phrases, as in the printed book.

### Original harakat that were changed (not just moved)

These were in the original file and were judged to be typos. Please confirm each one.

| id | was | now | reason |
|---|---|---|---|
| 7, 32 | `رَبيِّ` / `خَلَقتنَيِ` | `رَبِّي` / `خَلَقْتَنِي` | marks on the wrong letter |
| 25, 47 | `نَبَيِّنَا` | `نَبِيِّنَا` | fatha for kasra |
| 42 | `فيهِا` | `فِيهَا` | kasra on ha before alif |
| 114 | `وعلانيَّتَهُ` | `وَعَلَانِيَتَهُ` | stray shadda on ya |
| 131 | `الرَّحِّيمُ` | `الرَّحِيمُ` | stray shadda on ha |
| 159 | `بِفَضْلِكِ` | `بِفَضْلِكَ` | feminine kasra on the kaf of address |
| 202 | `فليقُلْ اللهم` | `فَلْيَقُلِ اللَّهُمَّ` | helping kasra before wasl |
| 237 | `صَعَدنا` | `صَعِدْنَا` | the verb is *ṣaʿida* |
| 255 | `يَظُّنُّونَ` | `يَظُنُّونَ` | stray shadda on ẓa |
| 261 | `وهَللَّهُ` | `وَهَلَّلَهُ` | shadda on the wrong lam |
| 271 | `سبعين مرةٍ` | `سَبْعِينَ مَرَّةً` | tamyiz after سبعين is accusative |
| 286 | `اغْفِرِ لي` | `اغْفِرْ لِي` | kasra for sukun |

**Readings kept as the original had them** (both are reported; flagged for a decision):

- #13/#38/#66 `وَشَرَكِهِ` (see item 9 above)
- #198 and #204 `رَبَّنَا` (see item 6 above)
- #273 `الْحَيُّ الْقَيُّومُ` (damma; `الْحَيَّ الْقَيُّومَ` is also printed)
- #238 `سَمَّعَ` (`سَمِعَ` is also reported)
- #134 `فَاقْدُرْهُ` (also `فَاقْدِرْهُ`)
- #141 `مُلْحَقٌ` (also `مُلْحِقٌ`)
- #259 `الْحَدِيثُ` (often `الْحَدِيثَ`)
- #76 `اِلْبَسْ` (the kasra on the initial wasl alif was kept)

### Words left unvowelled or uncertain

- **#167 `قدر الله`:** both words were left exactly as they were, with no marks. The transliteration reads `Qaddaral-lah` (`قَدَّرَ اللَّهُ`). Many editions print `قَدَرُ اللَّهِ`. Decide which one, then vowel it.
- **#78 `الْخُبثِ`:** the ba is left bare. Both *al-khubuth* and *al-khubth* are reported, and the transliteration has `khubthi`.
- **#188 `أسالُ`:** left as it was. The skeleton has a bare alif where `أسأل` needs a hamza seat (see the base-letter list below).
- **#58 `إِن نَّسِينَا`:** the nun of `إِن` is bare on purpose, because the original's idgham shadda is on the next word.
- **#67 `الم`:** bare on purpose (muqattaʿat).

**Other choices worth a second look:**

- #162 `الْحَزْنَ` ("rugged ground"); the transliteration says `al-hazana`.
- #177 `اللَّهُمَّ أْجُرْنِي` (hamza with sukun, read *allāhumma-jurnī*).
- #1/26/53/57 `يَؤُودُهُ`: vowelled on the file's spelling `يؤوده`. The usual imla'i spelling is `يَئُودُهُ`.
- #91 `اَشْهَدُ`: a fatha was put on a bare alif because the hamza is missing (see below).

### Base-letter typos noticed (not fixable under the "skeleton must not change" rule)

- **#91:** `اشهد` is missing its hamza (`أشهد`).
- **#188:** `أسال` should be `أسأل`.
- **#194:** `وأحيي` has an extra ya (`وأحْيِ`). It is vowelled `وَأَحْيِي` for now.
- **#1/26/53/57:** `يؤوده` (usually `يئوده`).
- **#231:** `الأراضين` is usually `الأَرَضِين`; it is vowelled as the file spells it.
- **#247:** `لا تدخلوا الجنة` is `لا تدخلون الجنة` in Muslim.
- **#58 and #259:** `وملآئكته` and `شعآئر` use Uthmani-style madda spellings, which were kept.

### Arabic source renderings to check

**Style used:**

- The general pattern is `البخاري، ٧/ ١٥٠، برقم ٦٣٠٦`, with Arabic-Indic digits and no final full stop (matching the English field).
- Several numbers are joined with `و` (`برقم ٥٠٨٨ و٥٠٨٩`).
- English phrases map as follows:

| English | Arabic |
|---|---|
| "Also see" | `وانظر:` |
| "p." | `ص` |
| "the wording is his" | `واللفظ له` |
| "declared it authentic" | `صحّحه` |
| "authenticated its chain" | `صحّح إسناده` |
| "declared it ḥasan" | `حسّنه` |
| "declared it weak" | `ضعّفه` |
| "he authenticated it and al-Dhahabī agreed with him" | `وصحّحه ووافقه الذهبي` |

**Entries to check:**

- **#228:** the English is the placeholder `[TO DO]`. It was copied over verbatim as `[TO DO]`, so that the non-null counts match. It needs a real source in both languages.
- **#263:** the English has empty slots (`Muslim , , (4/1857)`). Only `ومسلم، ٤/ ١٨٥٧` was rendered.
- **#96 and #207:** the bracketed numbers were kept in brackets (`أبو داود [٧٧٥، ٧٧٦]`, `[٢٩٦-٢٩٨]`). They were not read as hadith numbers.
- **#162:**
  - "Mawārid" → `(موارد)`, i.e. *Mawārid al-Ẓamʾān* numbering.
  - "takrīj" was read as *takhrīj* → `تخريج الأذكار للإمام النووي`.
- **#89:** the embedded Arabic was kept. "duʿā #20" → `(الدعاء رقم ٢٠)`, which is a number in the printed book, not a dataset id.
- **#258:** the trailing "Sūrah al-Baqarah, 2:201" → `سورة البقرة (٢: ٢٠١)`.
- **#74:** "Mukhtaṣar Shamāʾil al-Tirmidhī by Al-Albānī" → `مختصر شمائل الترمذي للألباني`. The published title is *Mukhtaṣar al-Shamāʾil al-Muḥammadiyyah*; it was rendered literally.
- **#216:** "Muslim (… 5/2015)". Ṣaḥīḥ Muslim has 4 volumes, so this is probably 4/2015. The English value was kept.
- **#119:** "(1/219)" stays after "al-Dhahabī agreed with him", in the English order. It is al-Ḥākim's page.
- **#198 and #204:** "the wording is the latter's" → `واللفظ له`, placed right after the latter source.
- **#11/#36:** "marfūʿ / mawqūf chain" → `مرفوعًا` / `موقوفًا`.
- **#23:** "in their research of Zād al-Maʿād" → `في تحقيق زاد المعاد`.
- **#220, #221, #224:** these share a source string with a neighbouring dhikr. Some may be attached to the wrong entry, but they were translated exactly as given.
