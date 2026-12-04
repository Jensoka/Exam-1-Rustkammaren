#  Rustkammaren 

Ett textbaserat konsolprogram som visar hur man bygger upp ett program i Java med arv, klasser, skyddade värden (inkapsling) och polymorfism.

---

## 1. Hur kör man programmet?

Programmet startas genom att köra `main`-metoden i **`Main.java`**.

### Utskrift i Run-fönstret:
```text
                                                |>>>
                                                |
                                            _  _|_  _
                                           |;|_|;|_|;|
       +-----------------------+           \\.      ./
       |     RATTAYS ARENA     |            \\:    ./
       | Svärd - Båge - Smedja |             ||:   |
       +-----------------------+             ||:.  |
                                             ||:  .|
                                             ||:   |       \\,/
                                             ||: , |            /`\\
                                             ||:   |
                                             ||: . |
              __                            _||_   |
     ____--`~    '--~~__            __ ----~    ~`---,              ___
-~--~                   ~---__ ,--~'                  ~~----_____-~'   `~----~~

Henry från Skalitz har anlänt till Rattay. Dagens prövningar väntar:
närstrid på övningsgården, bågskyttetävling och vård av klingorna.

--- [ RUSTKAMMAREN ] -----------------------------------------------
• Vapen: St. Georges svärd | Skada: 55 | Skick: 70 %
• Vapen: Tung Stridshammare | Skada: 50 | Skick: 80 % | Pansarbrytande bonus: +15
• Vapen: Kumansk Båge | Skada: 67 | Skick: 90 % | Pilar i kogret: 3

Antal vapen i rustkammaren: 3

+--------------------------------------------------------------+
|  --|====>     NÄRSTRIDSTRÄNING PÅ ÖVNINGSGÅRDEN     <====}-  |
+--------------------------------------------------------------+

Henry svingar St. Georges svärd i en snabb båge och avslutar med en stöt! (Skada: 55)

Henry drämmer Tung Stridshammare rakt i fiendens hjälm! Krossar plåtrustning för 65 i total skada (Skada: 50, Pansarkrossbonus +15)

+------------------------------------------------------------------+
|  >>------->       BÅGSKYTTETÄVLING I RATTAY          (( (O) ))   |
+------------------------------------------------------------------+

[ Runda 1 ]
Henry spänner Kumansk Båge och avfyrar en pil! (2 pilar kvar)

[ Runda 2 ]
Henry spänner Kumansk Båge och avfyrar en pil! (1 pilar kvar)

[ Runda 3 ]
Henry spänner Kumansk Båge och avfyrar en pil! (0 pilar kvar)

[ Runda 4 ]
Henry famlar efter en pil, men kogret till Kumansk Båge är helt tomt!


+------------------------------------------------------------------+
|  (O) ~ *         REPERATION VID SMEDJAN          * ~ (O)    |
+------------------------------------------------------------------+

Henry trampar på slipstenen... (Skick just nu: 70 %)
Henry trampar på slipstenen... (Skick just nu: 80 %)
Henry trampar på slipstenen... (Skick just nu: 90 %)
St. Georges svärd blänker nu i nyskick! (100 %)
Ogiltigt skick (200 %) för St. Georges svärd! Även en mästersmed i Böhmen kan bara hålla ett vapen mellan 0 och 100 %.
Henry spänner nitarna och oljar skaftet med ett reparationskit... (Skick just nu: 80 %)
Tung Stridshammare känns tung och redo för strid igen! (100 %)
Henry vaxar bågsträngen och oljar in trästommen... (Skick just nu: 90 %)
Henry vaxar bågsträngen och oljar in trästommen... (Skick just nu: 95 %)
Kumansk Båge är nu spänd, smidig och i nyskick! (100 %)

--- [ RUSTKAMMAREN ] -----------------------------------------------
• Vapen: St. Georges svärd | Skada: 55 | Skick: 100 %
• Vapen: Tung Stridshammare | Skada: 50 | Skick: 100 % | Pansarbrytande bonus: +15
• Vapen: Kumansk Båge | Skada: 67 | Skick: 100 % | Pilar i kogret: 0

 Antal vapen i rustkammaren: 3
```

## 2. Felsökning

Problemet: Från början låg slipstens-loopen direkt i `Main` och var hårdkodad för att slipa ett enda vapen, vilket dels gav fel temakänsla för stridshammaren och pilbågen och dels riskerade att skapa en oändlig while (getSkick() < 100)-loop om en subklass hade nekat höjningen av skick.

Lösningen: Göra reparera() till en abstract metod i `Vapen` och skriv över med @Override i varje subklass med sitt eget reparationssätt och sitt eget stoppvillkor.

Andra vanliga problem inkluderar: felstavningar, felplacerade semikolon och avsaknad av måsvingar. >:(

## 3. Hjälpmedel

Under arbetet använde jag mig mestadels av studieguiden som stöd. AI har använts som bollplank och hjälpmedel för att bryta ner och förstå kod bättre. Jag har även tagit hjälp av en klasskamrat när det behövts extra ögon och övning inför att "prata kod".

## 4. Ny sort

Eftersom alla subklasser ärver från Vapen vet `Main` redan hur en ny vapentyp ska hanteras. Man behöver varken ändra i superklassen eller i de andra subklasserna, det räcker att skapa det nya objektet i `Main` och använda det på samma sätt som de övriga.
