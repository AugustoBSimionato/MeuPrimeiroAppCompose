package com.augusto.meuprimeiroappcompose.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.augusto.meuprimeiroappcompose.R
import com.augusto.meuprimeiroappcompose.ui.model.Hero
import com.augusto.meuprimeiroappcompose.ui.theme.MeuPrimeiroAppComposeTheme

@Composable
fun ChooseMyFavoriteHeroScreen(modifier: Modifier = Modifier) {
    val heroSelectedIndex = rememberSaveable { mutableIntStateOf(-1) }

    Column(
        modifier = modifier.padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.qual_o_seu_heroi_favorito),
            style = MaterialTheme.typography.titleLarge
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
        ChoseHeroList(
            heroSelectedIndex = heroSelectedIndex.intValue,
            heroes = createHeroList(),
            onSelectedHero = { index, selectedHero ->
                // Disparando uma ação qualquer (ViewModel, atualização de
                // estado de view, navegação ...
                heroSelectedIndex.intValue = index
            }
        )
    }
}

@Composable
private fun ChoseHeroList(
    modifier: Modifier = Modifier,
    heroSelectedIndex: Int,
    heroes: List<Hero>,
    onSelectedHero: (index: Int, selectedHero: Hero) -> Unit
) {
    // LazyRow, **LazyColumn*, LazyVerticalGrid, LazyHorizontalGrid
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(
            items = heroes,
            key = { index, hero -> hero.hashCode() }
        ) { index, hero ->
            HeroCard(
                modifier = modifier,
                hero = hero,
                isSelected = heroSelectedIndex == index,
                onClick = {
                    onSelectedHero(index, hero)
                }
            )
        }
    }
}

@Composable
fun HeroCard(
    modifier: Modifier = Modifier,
    hero: Hero,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                colors = RadioButtonDefaults.colors(selectedColor = Color.Red),
                onClick = onClick
            )
            Image(
                modifier = Modifier
                    .padding(16.dp)
                    .clip(CircleShape)
                    .size(64.dp),
                contentScale = ContentScale.Crop,
                painter = painterResource(id = hero.imageRes),
                contentDescription = null
            )
            Column {
                Text(
                    text = hero.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = hero.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun createHeroList(): List<Hero> {
    val heroNames = stringArrayResource(id = R.array.hero_names)
    val heroDescription = stringArrayResource(id = R.array.hero_descriptions)
    val heroImages = listOf(
        R.drawable.ic_captain_america,
        R.drawable.ic_hulk,
        R.drawable.ic_black_panther,
        R.drawable.ic_spider_man,
        R.drawable.ic_iron_man
    )

    val heroes: List<Hero> = heroNames.zip(heroDescription).zip(heroImages) { (name, description), imageRes ->
        Hero(name = name, description = description, imageRes = imageRes)
    }

    return heroes
}

@Preview(showBackground = true)
@Composable
private fun ChooseMyFavoriteHeroScreenPreview() {
    MeuPrimeiroAppComposeTheme {
        ChooseMyFavoriteHeroScreen(
            modifier = Modifier.fillMaxSize()
        )
    }
}