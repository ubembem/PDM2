package com.pdm2.trabalho10app.data.local.provider;

import com.pdm2.trabalho10app.domain.model.Video;

import java.util.ArrayList;
import java.util.List;

public class VideoProvider {
    public static List<Video> obterDadosDosVideos(){
        List<Video> videoList = new ArrayList<>();
        videoList.add(new Video(
                "O padrão arquitetural MVVM, que significa Model-View-ViewModel, tem como principal objetivo separar as responsabilidades de interface de usuário da lógica de negócios e estruturação de dados dentro do ecossistema Android. A View é a camada responsável estritamente por renderizar os elementos visuais na tela, comoActivities e Fragments. Ela não deve processar dados complexos, limitando-se a observar as mudanças expostas pelo ViewModel. O ViewModel funciona como uma ponte inteligente, retendo e preparando os estados de dados necessários para a View por meio de componentes observáveis como LiveData ou Reactive Flows. Por fim, o Model representa a camada de dados brutos e regras de negócio, englobando repositórios locais ou chamadas de redes remotas. Essa divisão clara de código facilita testes automatizados e sustentabilidade a longo prazo.",
                "Resumo do Vídeo 1 - Arquitetura MVVM"
        ));

        videoList.add(new Video(
                "A Clean Architecture, idealizada por Robert C. Martin, propõe uma organização de software baseada na separação estrita de conceitos através de camadas concêntricas independentes. No centro da aplicação residem as entidades de domínio e os Casos de Uso (Use Cases), que contêm as regras de negócio puras da aplicação, totalmente agnósticas de frameworks, bancos de dados ou interfaces visuais. Conforme nos deslocamos para as camadas externas, encontramos os adaptadores de interface como repositórios e ViewModels, seguidos pelas implementações físicas de infraestrutura na camada mais externa, tais como bibliotecas de persistência Room e servidores Web. A principal regra de ouro dessa arquitetura determina que as dependências de código só podem apontar de fora para dentro, garantindo que o núcleo permaneça isolado e protegido.",
                "Resumo do Vídeo 2 - Camadas da Clean Architecture"
        ));

        videoList.add(new Video(
                "A biblioteca Room atua como uma robusta camada de abstração sobre o banco de dados nativo SQLite do ecossistema Android, simplificando radicalmente o mapeamento objeto-relacional dentro do desenvolvimento móvel moderno. Integrante do ecossistema Android Jetpack, o Room valida consultas SQL em tempo de compilação, prevenindo falhas em ambiente de execução. Ele é estruturado em três componentes essenciais: a Entidade (Entity), que define a estrutura das tabelas através de anotações Java; o Objeto de Acesso a Dados (DAO), que expõe as assinaturas de métodos para operações de inserção, leitura, atualização e deleção; e a classe Database, que gerencia as instâncias de conexões do banco. Além disso, integra-se nativamente com LiveData, notificando automaticamente a arquitetura sobre mutações em tempo real.",
                "Resumo do Vídeo 3 - Persistência Local com Room"
        ));
        return videoList;
    }
}
