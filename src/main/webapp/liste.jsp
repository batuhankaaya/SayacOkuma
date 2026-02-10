
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sayaç Okuma Kayıtları</title>
    <style>
        * { box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container {
            max-width: 1000px;
            margin: 0 auto;
            background: white;
            border-radius: 12px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
            overflow: hidden;
        }
        h1 {
            margin: 0;
            padding: 24px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            font-size: 1.5rem;
        }
        .info {
            padding: 16px 24px;
            background: #f8f9fa;
            border-bottom: 1px solid #e9ecef;
            font-size: 0.9rem;
            color: #495057;
        }
        .info a {
            color: #667eea;
            text-decoration: none;
        }
        .info a:hover { text-decoration: underline; }
        table { width: 100%; border-collapse: collapse; }
        th, td {
            padding: 14px 20px;
            text-align: left;
            border-bottom: 1px solid #e9ecef;
        }
        th {
            background: #f8f9fa;
            font-weight: 600;
            color: #495057;
        }
        tr:hover { background: #f8f9fa; }
        .empty {
            padding: 48px;
            text-align: center;
            color: #6c757d;
            font-size: 1.1rem;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Sayaç Okuma Kayıtları</h1>
    <div class="info">
        REST API: <a href="<%= request.getContextPath() %>/api/okuma/kaydet" target="_blank"><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/api/okuma/kaydet</a> (POST, JSON: tckn, okuma)<br>
        SOAP WSDL: <a href="<%= request.getContextPath() %>/ws/okuma?wsdl" target="_blank"><%= request.getScheme() %>://<%= request.getServerName() %>:<%= request.getServerPort() %><%= request.getContextPath() %>/ws/okuma?wsdl</a>
    </div>
    <table>
        <thead>
        <tr>
            <th>Müşteri Kimlik Numarası</th>
            <th>Müşteri Adı Soyadı</th>
            <th>Son Okunan Değer</th>
            <th>Son Okuma Tarihi</th>
        </tr>
        </thead>
        <tbody>
        <%
            // Servlet'ten gelen kayıt listesi
            List<OkumaListeDTO> kayitlar = (List<OkumaListeDTO>) request.getAttribute("kayitlar");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
            if (kayitlar != null && !kayitlar.isEmpty()) {
                for (OkumaListeDTO k : kayitlar) {
        %>
        <tr>
            <td><%= k.getMusteriKimlikNo() %></td>
            <td><%= k.getMusteriAdSoyad() != null ? k.getMusteriAdSoyad() : "" %></td>
            <td><%= k.getSonOkunanDeger() != null ? k.getSonOkunanDeger() : "" %></td>
            <td><%= k.getSonOkumaTarihi() != null ? k.getSonOkumaTarihi().format(formatter) : "" %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="4" class="empty">Henüz kayıt bulunmuyor. REST veya SOAP servisi ile yeni kayıt ekleyebilirsiniz.</td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
