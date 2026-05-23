package com.example.data

import com.example.R

data class CategoryInfo(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconName: String,
    val description: String,
    val accentColorHex: String
)

data class OriginsArticle(
    val id: String,
    val title: String,
    val period: String,
    val description: String,
    val paragraphs: List<String>,
    val imageResId: Int?
)

data class CulturalHeritage(
    val id: String,
    val title: String,
    val traditionType: String,
    val timing: String,
    val summary: String,
    val paragraphs: List<String>,
    val customInstructions: String,
    val imageResId: Int?
)

data class Landmark(
    val id: String,
    val name: String,
    val yearEstablished: String,
    val location: String,
    val architecturalStyle: String,
    val description: String,
    val detailedHistory: List<String>,
    val imageResId: Int
)

data class FamousFigure(
    val id: String,
    val name: String,
    val lifeSpan: String,
    val role: String,
    val achievements: String,
    val biography: List<String>,
    val imageResId: Int
)

data class GalleryItem(
    val id: String,
    val title: String,
    val epoch: String,
    val photographer: String,
    val description: String,
    val imageResId: Int
)

object HistoryRepo {
    
    val categories = listOf(
        CategoryInfo(
            id = "origins",
            title = "Village Origins",
            subtitle = "Founding & early settlers",
            iconName = "History",
            description = "Explore the genesis of Eldervale in 1342, its early charter, and the brave pioneers who cleared the woods.",
            accentColorHex = "1E4D2B"
        ),
        CategoryInfo(
            id = "culture",
            title = "Cultural Heritage",
            subtitle = "Festivals, beliefs, and rituals",
            iconName = "Festival",
            description = "Discover the unique autumnal leaf-candle dances, solstice bonfire lines, and ancestral beliefs of our people.",
            accentColorHex = "D4AF37"
        ),
        CategoryInfo(
            id = "landmarks",
            title = "Historical Landmarks",
            subtitle = "Ancient architectures & ruins",
            iconName = "AccountBalance",
            description = "Detailed profiles, image registers, and geological maps of Eldervale's ancient watchtower and stone paths.",
            accentColorHex = "4F6F52"
        ),
        CategoryInfo(
            id = "figures",
            title = "Famous Figures",
            subtitle = "Biographies of great visionaries",
            iconName = "People",
            description = "Read about Silas the Stonemason, Evelyn of the Glen, and captain Thorne who shaped our village's heart.",
            accentColorHex = "D4AF37"
        ),
        CategoryInfo(
            id = "gallery",
            title = "Photo Gallery",
            subtitle = "Archive of antique & modern images",
            iconName = "PhotoLibrary",
            description = "Browse through a curated timeline of historic vintage sketches, black-and-white plates, and modern high street views.",
            accentColorHex = "4F6F52"
        )
    )

    val originsArticles = listOf(
        OriginsArticle(
            id = "founding",
            title = "The Settlement of 1342",
            period = "14th Century",
            description = "How forty pioneers carved out a home in the deep valley near the giant oak.",
            paragraphs = listOf(
                "In late October of 1342, a small band of forty travelers, led by the master mason Silas and a botanical healer named Althea, sought shelter from a severe early blizzard. They stumbled into a deep, fertile valley ringed by pine forests and protective rocky ridges. At its center stood a colossal oak tree, estimated to be over five hundred years old. Finding water in the sparkling stream below, they declared it a welcoming omen.",
                "The first winter was brutal, but the pioneers pooled their strengths, harvesting wild wheat and constructing a massive communal timber hearth. This central fire was kept burning continuously for almost three hundred years, serving as the symbolic heart of the community. In the spring of 1343, they planted their first crops, laid out the village square around the Great Oak, and officially signed the Eldervale Pioneer Charter.",
                "Eldervale thrived due to its balance. Unlike other feudal settlements of the era, the charter stipulated that land assets were held in cooperative trust, encouraging joint pasture clearing and defensive lookouts. Today, the initial layout Silas drew is still visible in the circular alignment of our modern cobbled streets."
            ),
            imageResId = R.drawable.img_village_origins_1779550014776
        ),
        OriginsArticle(
            id = "stone_reconstruction",
            title = "The Great Stone Era of 1521",
            period = "16th Century",
            description = "The tragic fire that transformed the village layout into architectural stone marvels.",
            paragraphs = listOf(
                "In June 1521, a sudden spark at the village bakery caught on dry timber roofing. Enhanced by a powerful summer wind, a massive fire ripped through Eldervale, consuming three-quarters of the traditional timber cabins. Though devastating, this calamity marked a critical turning point in the aesthetic and durability of our village architecture.",
                "Led by Silas's descendants, the village stonemasons initiated a master plan. They decreed that all new residential structures must use local grey granite from the northern cliffs rather than dry wood. Over a decade of ceaseless, cooperative labor, the entire town was rebuilt in high gothic style with exquisite hand-carved lintels, custom slate slate shingles, and fireproof chimney channels.",
                "This rebirth established the spectacular stone facades and ancient fireplaces that make Eldervale a destination of architectural wonder today."
            ),
            imageResId = null
        )
    )

    val culturalTraditions = listOf(
        CulturalHeritage(
            id = "leaf_candle",
            title = "Festival of the Whispering Leaves",
            traditionType = "Harvest Celebration",
            timing = "Mid-October annually",
            summary = "A floating candlelit ritual celebrating nature's agricultural blessings on the Willow Creek.",
            paragraphs = listOf(
                "As autumn leaves turn brilliant gold and rust, Eldervale hosts its most beloved custom: the Festival of Whispering Leaves. The tradition dates back to the early harvest of 1345, when pioneers floated pine leaves holding candle stubs on the stream to thank the river spirits for preserving their winter wheat crops.",
                "Today, the ritual is beautifully preserved. At dusk, the entire village gathers by the old stone bridge. Thousands of floating beeswax candles, rested upon fallen maple leaves, are lit and released simultaneously. The glowing stream flows gently through the dark valley while choirs sing ancient ballads accompanied by folk lutes.",
                "This visual spectacle represents the release of old grudges and a collective prayers for a fruitful spring. Visitors from around the world gather to walk the lit pathways, tasting our traditional spiced apple ciders and sweet walnut pies."
            ),
            customInstructions = "Gather at the High Street Bridge by 5 PM. Bring a handcrafted leaf basket.",
            imageResId = null
        ),
        CulturalHeritage(
            id = "solstice_flame",
            title = "The Hearth Passing Solstice",
            traditionType = "Winter Solstice Community Passing",
            timing = "December 21st",
            summary = "The oldest villager passes a central ember to the youngest family, reinforcing lineage and warmth.",
            paragraphs = listOf(
                "To stave off the freezing cold of dark December nights, Eldervale observes a deep symbolic event. A great bonfire of pine logs is sparked in the central plaza using a piece of coal saved from the previous year's solstice fire.",
                "In a quiet, reverent ceremony, the village’s oldest living elder carries a lit flame from this central pile on a heavy brass lantern. The fire is passed candle-to-candle down a chain ordered from oldest to youngest, culminating in the youngest child of Eldervale carrying it into the town library.",
                "This signifies that even during the coldest, darkest seasons of life, the collective warmth, knowledge, and wisdom of our ancestors will never go cold, assuring hope for coming springs."
            ),
            customInstructions = "Attend in warm woolen cloaks. Pine resin sticks are provided to participants.",
            imageResId = null
        )
    )

    val landmarks = listOf(
        Landmark(
            id = "watchtower",
            name = "The Eldervale Watchtower",
            yearEstablished = "1374",
            location = "Silver Knoll Ridge, North Village",
            architecturalStyle = "Fortified Early Gothic Masonry",
            description = "A spectacular 40-foot stone fortress standing tall against the horizon, originally safeguarding old trade paths.",
            detailedHistory = listOf(
                "Commanding a grand panoramic look over the entire valley, the Eldervale Watchtower was built under the guidance of Silas the Stonemason in response to unrest along the outer merchant trade routes. Constructed from massive interlocking blocks of native limestone, the circular wall stands forty feet tall, fitted with narrow arrow-slits and an exquisite stone spiral staircase inside.",
                "During the peaceful 16th century, the tower transitioned from a military guard post into the village's astrological observatory and weather station. Elders watched the skies to warn farmers of oncoming frosts. Today, visitors can ascend the 80 steps of the spiral staircase to enjoy a breathtaking 360-degree view of Eldervale's farms, high streets, and pine forests.",
                "Recent conservation works in 2021 reinforced the antique wooden roof while preserving the ancient runes carved near the arched lookout windows."
            ),
            imageResId = R.drawable.img_village_landmarks_1779550033911
        ),
        Landmark(
            id = "willow_bridge",
            name = "The Old Willow Bridge",
            yearEstablished = "1402",
            location = "Willow Creek, High Street crossing",
            architecturalStyle = "Double-Arched Stone Bridge",
            description = "An iconic hand-sculpted river crossing that has linked the east and west sectors of Eldervale for six centuries.",
            detailedHistory = listOf(
                "Completed in 1402, the Willow Bridge replaces an early timber wooden plank crossing that washed away in successive spring floods. Determined to build a permanent link, the village masonry guild spent three summers shaping and placing two massive stone arches that gracefully leap over the sparkling Willow Creek.",
                "What makes the bridge unique are the leaf and tree motifs carved deeply into the secondary keystones. Legend claims Silas's apprentices chanted protective spells as they set each stone, promising that 'no flood shall sever what is built in love.'",
                "Today, the bridge serves as the cozy epicenter of our village gatherings and provides a picture-perfect reflection in the glassy river waters below."
            ),
            imageResId = R.drawable.img_village_gallery_1779550081861 // Reuse gallery highstreet shot for beautiful bridge
        )
    )

    val famousFigures = listOf(
        FamousFigure(
            id = "silas",
            name = "Silas the Stonemason",
            lifeSpan = "1310 - 1381",
            role = "Village Founder & Civic Engineer",
            achievements = "Designed the layout of Eldervale and built its first three public stone wells.",
            biography = listOf(
                "Silas was born in the coastal city of Aethelgard, where he trained in the prestigious cathedral building guild. Fleeing severe religious taxation, he moved inland with forty families, seeking an egalitarian sanctuary in the uncharted woodlands.",
                "Silas’s genius layout was ahead of his time. He aligned Eldervale's residential paths to maximize winter sunlight exposure, drafted the communal charter, and spearheaded the granite masonry guild. He is remembered by a gold plaques in the Town Hall for his generous spirit, having crafted stone fireplaces for every family without taking any coin.",
                "His death in 1381 was marked by three days of silent vigil, and his final rest is below the root bounds of the historic Great Oak."
            ),
            imageResId = R.drawable.img_village_figures_1779550061062
        ),
        FamousFigure(
            id = "evelyn",
            name = "Evelyn of the Glen",
            lifeSpan = "1842 - 1912",
            role = "Legendary Healer & Herbal Cataloger",
            achievements = "Cataloged 200+ local healing herbs and stopped the great flue contagion of 1883.",
            biography = listOf(
                "Evelyn was born into a family of traditional herbalists on Eldervale's eastern slopes. Rather than conforming to early industrial medical standards, she blended antique folk remedies with pioneering clinical hygiene, creating a unique cottage healing practice.",
                "At a time when modern medicines were sparse on remote coordinates, Evelyn worked day and night in her home cabin lab. When a lethal throat croup sweep occurred in 1883, her formulation of local pine resin, wild cherry wood syrup, and willow bark extract cured hundreds of children.",
                "In 1901, she published 'The Herbal Hearth of Eldervale', an illustrative master study containing exact botanical watercolor plates and tea recipes that are still studied by modern pharmacists today."
            ),
            imageResId = R.drawable.img_village_origins_1779550014776 // Reuse origins painting for rustic botanical look
        )
    )

    val galleryItems = listOf(
        GalleryItem(
            id = "gallery1",
            title = "A Cozy High Street Evening",
            epoch = "Modern Vintage",
            photographer = "Thomas Thorne",
            description = "Eldervale's iconic timber storefronts and rose planters glowing warmly under sunset lanterns.",
            imageResId = R.drawable.img_village_gallery_1779550081861
        ),
        GalleryItem(
            id = "gallery2",
            title = "Watchtower Above the Mist",
            epoch = "Autumn 2024",
            photographer = "Sarah Green",
            description = "A striking drone perspective of the 14th-century sentinel floating above silver low-lying morning clouds.",
            imageResId = R.drawable.img_village_landmarks_1779550033911
        ),
        GalleryItem(
            id = "gallery3",
            title = "The Settlement's Harvest Glow",
            epoch = "Historical Representation Painting",
            photographer = "Museum Archive",
            description = "A classical portrayal of early cabins and livestock nesting safely under the protective valleys of Eldervale.",
            imageResId = R.drawable.img_village_origins_1779550014776
        ),
        GalleryItem(
            id = "gallery4",
            title = "The Portrait of Silas",
            epoch = "Civic Master Collection",
            photographer = "Old Town Archival Scan",
            description = "Oil painting highlighting Silas holding drafting scrolls of the old village square layout.",
            imageResId = R.drawable.img_village_figures_1779550061062
        )
    )

    val villageTrivia = listOf(
        "Did you know? The Great Oak in the village square is over 680 years old, preceding the village's founding itself!",
        "Silas the Founder was originally a gargoyle carver at a royal cathedral before creating Eldervale’s stone houses.",
        "The stream passing through Eldervale is called Willow Creek because pioneers processed willow bark there to create pain-relieving teas.",
        "A hidden time capsule containing the 1342 founding quill and charter is rumored to be sealed inside the base of the Watchtower."
    )
}
